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

  int theme, section = -1;
  SettingsPreview preview;
  LinearLayout body;
  ScrollView scroll;
  TextView title, sub;
  final String[] names = {
    "Куб",
    "Вращение",
    "Стойка",
    "Подсветка",
    "Приложения",
    "Жесты",
    "Интерьер",
    "Панель",
    "Системные настройки",
    "Меню приложения"
  };
  final String[] styles = {"Glass", "Graphite", "Aurora"};

  int accent() {
    return SettingsArt.accent(theme);
  }

  void create() {
    h.close();
    h.scene.finishTurn();
    overlay = h.num("pageStyle", 0) == 1;
    width = h.scene.getWidth() * (overlay ? .88f : 1);
    theme = h.num("settingsLook", 0);
    section = -1;
    page = h.panel = h.box(false);
    page.setGravity(Gravity.TOP);
    page.setClipChildren(false);
    page.setClipToPadding(false);
    page.setClickable(true);
    h.root.addView(page, new FrameLayout.LayoutParams((int) width, -1));
    build();
    slide(0);
    h.scene.invalidate();
  }

  TextView text(String s, int size) {
    TextView t = h.label(s, size);
    t.setPadding(0, 0, 0, 0);
    t.setGravity(Gravity.CENTER);
    t.setTypeface(android.graphics.Typeface.create("sans-serif-medium", 0));
    return t;
  }

  void background() {
    if (page != null)
      page.setBackground(
          SettingsArt.background(h, theme, overlay, (int) width, h.scene.getHeight()));
  }

  void build() {
    page.removeAllViews();
    int height = h.scene.getHeight();
    int inset = h.dp(12);
    page.setPadding(inset, h.dp(4), inset, h.dp(8));
    background();
    LinearLayout bar = h.box(true);
    bar.setGravity(Gravity.CENTER_VERTICAL);
    bar.addView(new SettingsArt(h, 0, theme), h.dp(38), h.dp(38));
    LinearLayout labels = h.box(false);
    labels.setPadding(h.dp(8), 0, 0, 0);
    title = text("HoloCube", 21);
    sub = text("Настройки лаунчера", 12);
    sub.setTextColor(0xffb4c9e2);
    title.setGravity(Gravity.START);
    sub.setGravity(Gravity.START);
    labels.addView(title);
    labels.addView(sub);
    bar.addView(labels, new LinearLayout.LayoutParams(0, -2, 1));
    TextView exit = text("✕", 22);
    exit.setContentDescription("Закрыть");
    exit.setOnClickListener(v -> finish(false));
    bar.addView(exit, h.dp(44), h.dp(46));
    page.addView(bar, -1, h.dp(54));
    SettingsPreview old = preview;
    preview = new SettingsPreview(this);
    if (old != null) preview.pose.copy(old.pose);
    int reserve = h.dp(theme == 1 ? 561 : theme == 2 ? 491 : 482);
    int ph = Math.max(h.dp(128), Math.min((int) (height * .40f), height - reserve));
    page.addView(preview, -1, ph);
    LinearLayout selector = h.box(true);
    selector.setBackground(h.glass(0x9d090e1d, 0x557da5cf));
    selector.setPadding(h.dp(3), h.dp(3), h.dp(3), h.dp(3));
    for (int i = 0; i < 3; i++) {
      int choice = i;
      TextView chip = text(styles[i], 13);
      if (i == theme) {
        chip.setBackground(h.glass(accent(), 0x96ffffff));
        chip.setTextColor(0xff091325);
        chip.setSelected(true);
      } else chip.setTextColor(0xffc3d2e8);
      chip.setOnClickListener(
          v -> {
            if (theme == choice) return;
            theme = choice;
            h.set("settingsLook", choice);
            build();
            page.setAlpha(.65f);
            page.animate().alpha(1).setDuration(200);
          });
      selector.addView(chip, new LinearLayout.LayoutParams(0, -1, 1));
    }
    page.addView(selector, -1, h.dp(40));
    scroll = new ScrollView(h);
    scroll.setVerticalScrollBarEnabled(false);
    body = h.box(false);
    scroll.addView(body, -1, -2);
    // Keep scrolling controls below the preview while it animates outside the page.
    FrameLayout viewport = new FrameLayout(h);
    viewport.addView(scroll, -1, -1);
    page.addView(viewport, new LinearLayout.LayoutParams(-1, 0, 1));
    refresh();
  }

  void back() {
    if (section < 0) finish(false);
    else {
      section = -1;
      refresh();
    }
  }

  void refresh() {
    if (page == null) return;
    body.removeAllViews();
    scroll.scrollTo(0, 0);
    if (section >= 0) {
      LinearLayout head = h.box(true);
      TextView back = text("‹   " + names[section], 18);
      back.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
      back.setTextColor(accent());
      back.setPadding(h.dp(10), 0, 0, 0);
      back.setOnClickListener(v -> back());
      head.addView(back, -1, h.dp(48));
      body.addView(head);
      LinearLayout controls = h.box(false);
      controls.setPadding(h.dp(7), h.dp(8), h.dp(7), h.dp(8));
      controls.setBackground(SettingsArt.card(h, theme));
      h.category(controls, section);
      body.addView(controls);
    } else if (theme == 1) {
      for (int i = 0; i < 8; i += 4) {
        LinearLayout group = h.box(false);
        group.setBackground(SettingsArt.card(h, theme));
        for (int j = i; j < i + 4; j++) {
          if (j != i) {
            View rule = new View(h);
            rule.setBackgroundColor(0x335e7589);
            group.addView(rule, -1, 1);
          }
          group.addView(button(j, false, 31), -1, h.dp(45));
        }
        add(group, -2);
      }
      add(button(9, false, 32), h.dp(53));
      add(button(8, false, 31), h.dp(51));
    } else {
      if (theme == 0) for (int i = 0; i < 8; i += 2) row(i, 2, 61, false, 37);
      else {
        row(0, 2, 96, true, 54);
        row(2, 3, 80, true, 40);
        row(5, 3, 80, true, 40);
      }
      add(button(9, false, 32), h.dp(53));
      add(button(8, false, 32), h.dp(53));
    }
    body.animate().cancel();
    body.setTranslationY(h.dp(9));
    body.setAlpha(.35f);
    body.animate().translationY(0).alpha(1).setDuration(195);
    h.scene.invalidate();
  }

  void add(View item, int height) {
    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, height);
    lp.topMargin = h.dp(8);
    body.addView(item, lp);
  }

  void row(int first, int count, int height, boolean vertical, int size) {
    LinearLayout line = h.box(true);
    for (int i = 0; i < count; i++) {
      LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -1, 1);
      if (i > 0) lp.leftMargin = h.dp(8);
      line.addView(button(first + i, vertical, size), lp);
    }
    add(line, h.dp(height));
  }

  View button(int id, boolean vertical, int size) {
    LinearLayout item = h.box(!vertical);
    item.setGravity(Gravity.CENTER);
    boolean wide = theme == 1 || id >= 8;
    if (theme != 1 || id >= 8) item.setBackground(SettingsArt.card(h, theme));
    int pad = h.dp(wide ? 14 : vertical ? 3 : 7);
    item.setPadding(pad, 0, pad, 0);
    if (width < h.dp(350) && !wide && !vertical) size = 29;
    item.addView(new SettingsArt(h, id, theme), h.dp(size), h.dp(size));
    TextView label = text(names[id], wide ? 16 : 14);
    label.setSingleLine();
    label.setAutoSizeTextTypeUniformWithConfiguration(
        9, wide ? 17 : vertical && id > 1 ? 14 : 16, 1, android.util.TypedValue.COMPLEX_UNIT_SP);
    if (vertical) item.addView(label, -1, h.dp(24));
    else {
      label.setPadding(h.dp(wide ? 14 : 5), 0, 0, 0);
      label.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
      item.addView(label, new LinearLayout.LayoutParams(0, -1, 1));
      if (wide) item.addView(text("›", 25), h.dp(18), -1);
    }
    item.setOnClickListener(
        v -> {
          section = id;
          refresh();
        });
    android.util.TypedValue ripple = new android.util.TypedValue();
    h.getTheme().resolveAttribute(android.R.attr.selectableItemBackground, ripple, true);
    item.setForeground(h.getDrawable(ripple.resourceId));
    return item;
  }

  void slide(float value) {
    progress = Math.max(0, Math.min(1, value));
    page.setTranslationX(width * (progress - 1));
    preview.invalidate();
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
    preview = null;
    body = null;
    scroll = null;
    title = sub = null;
    h.scene.invalidate();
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
    if (view instanceof SeekBar || view == preview) {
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
