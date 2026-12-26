package ru.holocube;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.os.Build;
import android.view.*;
import android.widget.*;
import java.util.Collections;

final class SettingsPage {
  final Home h;
  boolean tracking, dragging, overlay, closing, outside;
  float startX, startY, progress, initial, width;
  LinearLayout page;
  ValueAnimator anim;

  SettingsPage(Home home) {
    h = home;
    if (Build.VERSION.SDK_INT >= 29)
      h.scene.addOnLayoutChangeListener(
          (v, l, t, r, b, ol, ot, or, ob) -> {
            int mid = (b - t) / 2;
            v.setSystemGestureExclusionRects(
                Collections.singletonList(new Rect(0, mid - h.dp(98), h.dp(24), mid + h.dp(98))));
          });
  }

  void create() {
    overlay = h.num("pageStyle", 0) == 1;
    width = h.scene.getWidth() * (overlay ? .88f : 1);
    LinearLayout l = h.sheet("Настройки HoloCube", false);
    page = h.panel;
    page.setLayoutParams(new FrameLayout.LayoutParams((int) width, -1));
    page.setBackground(
        Prism.glass(
            h,
            overlay ? 0xce142b48 : 0xff142b48,
            overlay ? 0xd5060a1d : 0xff060a1d,
            0x7066c8f5,
            24));
    h.desktopControls(l);
    slide(0);
  }

  void slide(float value) {
    progress = Math.max(0, Math.min(1, value));
    page.setTranslationX(width * (progress - 1));
    if (!overlay)
      for (int i = 0; i < h.root.getChildCount(); i++) {
        View child = h.root.getChildAt(i);
        if (child != page) child.setTranslationX(width * progress);
      }
  }

  void reset() {
    if (page == null) return;
    if (anim != null) anim.cancel();
    slide(0);
    page = null;
    tracking = dragging = false;
  }

  void finish(boolean open) {
    tracking = dragging = false;
    if (anim != null) anim.cancel();
    anim = ValueAnimator.ofFloat(progress, open ? 1 : 0);
    anim.setDuration((long) (100 + 190 * Math.abs(progress - (open ? 1 : 0))));
    anim.setInterpolator(new android.view.animation.DecelerateInterpolator());
    anim.addUpdateListener(
        a -> {
          slide((float) a.getAnimatedValue());
          if (!open && progress == 0) h.close();
        });
    anim.start();
  }

  private boolean overSlider(View view, MotionEvent e) {
    if (view instanceof SeekBar) {
      Rect bounds = new Rect();
      return view.getGlobalVisibleRect(bounds)
          && bounds.contains((int) e.getRawX(), (int) e.getRawY());
    }
    if (view instanceof ViewGroup) {
      ViewGroup group = (ViewGroup) view;
      for (int i = 0; i < group.getChildCount(); i++)
        if (overSlider(group.getChildAt(i), e)) return true;
    }
    return false;
  }

  boolean touch(MotionEvent e) {
    int a = e.getActionMasked();
    float x = e.getX() - h.scene.getLeft(), y = e.getY() - h.scene.getTop();
    if (a == MotionEvent.ACTION_DOWN) {
      closing = page != null;
      outside = closing && x >= width * progress;
      tracking =
          closing || (h.panel == null && h.moving == null && x < h.dp(32) && h.scene.tiles.idle());
      dragging = false;
      if (closing && overSlider(page, e)) tracking = false;
      startX = x;
      startY = y;
      initial = progress;
      if (closing && anim != null && anim.isRunning()) {
        tracking = false;
        return true;
      }
    }
    if (!tracking) return false;
    float dx = x - startX, dy = y - startY;
    if (a == MotionEvent.ACTION_MOVE && !dragging) {
      if (e.getPointerCount() > 1
          || Math.abs(dy) > h.dp(9) && Math.abs(dy) > Math.abs(dx)
          || !closing && (h.panel != null || !h.scene.tiles.idle())) {
        tracking = false;
        return outside;
      }
      if ((closing ? -dx : dx) > h.dp(10) && Math.abs(dx) > Math.abs(dy) * 1.3f) {
        if (!outside) h.cancelTouch(e);
        if (!closing) create();
        dragging = true;
      }
    }
    if (dragging) {
      slide(initial + dx / width);
      if (a == MotionEvent.ACTION_CANCEL) finish(closing);
      else if (a == MotionEvent.ACTION_UP) finish(closing ? progress > .72f : progress > .28f);
      return true;
    }
    if (a == MotionEvent.ACTION_UP || a == MotionEvent.ACTION_CANCEL) {
      tracking = false;
      if (outside) finish(false);
    }
    return outside;
  }
}
