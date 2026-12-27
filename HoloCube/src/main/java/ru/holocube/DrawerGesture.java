package ru.holocube;

import android.graphics.*;
import android.text.*;
import android.view.*;
import android.widget.GridView;

final class DrawerGesture {
  final Home h;
  View sheet;
  final int[] origin = new int[2];
  boolean atTop, pulling, moved;
  float x, y, x0, y0;
  Preview preview;

  DrawerGesture(Home home) {
    h = home;
  }

  void begin(String id) {
    if (sheet == null || sheet != h.panel || pulling) return;
    sheet = null;
    h.close();
    h.scene.finishTurn();
    h.scene.externalDrag = true;
    moved = false;
    preview = new Preview(id);
    h.root.addView(preview, -1, -1);
    preview.setScaleX(.88f);
    preview.setScaleY(.88f);
    preview.setPivotX(x);
    preview.setPivotY(y);
    preview.animate().scaleX(1).scaleY(1).setDuration(150);
  }

  boolean cancel() {
    if (pulling && sheet != null) sheet.setTranslationY(0);
    sheet = null;
    pulling = false;
    if (preview == null) return false;
    h.root.removeView(preview);
    preview = null;
    h.scene.tiles.cancel();
    return true;
  }

  boolean touch(MotionEvent e) {
    int a = e.getActionMasked();
    if (a == MotionEvent.ACTION_DOWN) {
      cancel();
      if (!h.paged() && (h.panel == null || !(h.panel.getTag() instanceof GridView))) return false;
      sheet = h.panel;
      atTop = h.paged() || !((GridView) sheet.getTag()).canScrollVertically(-1);
      h.scene.getLocationInWindow(origin);
      x0 = x = e.getX() - origin[0];
      y0 = y = e.getY() - origin[1];
      return false;
    }
    if (sheet == null && preview == null) return false;
    if (a == MotionEvent.ACTION_CANCEL || e.getPointerCount() > 1) {
      boolean consumed = pulling || preview != null;
      cancel();
      return consumed;
    }
    Scene s = h.scene;
    s.getLocationInWindow(origin);
    x = e.getX() - origin[0];
    y = e.getY() - origin[1];
    if (preview != null) {
      moved |= Math.hypot(x - x0, y - y0) > h.dp(7);
      if (moved) {
        if (s.tiles.idle()) s.tiles.fromDrawer(preview.id, x, y);
        s.tiles.touch(MotionEvent.ACTION_MOVE, x, y);
      }
      preview.invalidate();
      if (a == MotionEvent.ACTION_UP) {
        String id = preview.id;
        boolean inside = moved && x >= 0 && x < s.W && y >= 0 && y < s.H;
        if (inside && s.tiles.target != null) {
          s.tiles.dropDrawer(preview.centerX(), preview.centerY(), preview.tile.getWidth() * .5f);
          h.root.removeView(preview);
          preview = null;
        } else {
          cancel();
          if (inside && (h.folderTarget("", x, y) != null || !overSlots(s)))
            h.place(id, "", x, y);
        }
      }
      return true;
    }
    if (sheet != h.panel) return false;
    float dy = y - y0;
    if (!pulling && atTop && a == MotionEvent.ACTION_MOVE && Math.hypot(x - x0, dy) > h.dp(10)) {
      atTop = false;
      if (dy > Math.abs(x - x0) * 1.3f) {
        pulling = true;
        h.cancelTouch(e);
        sheet.animate().cancel();
        sheet.setAlpha(1);
        sheet.setScaleY(1);
      }
    }
    if (!pulling) {
      if (a == MotionEvent.ACTION_UP) sheet = null;
      return false;
    }
    sheet.setTranslationY(Math.max(0, dy));
    if (a == MotionEvent.ACTION_UP) {
      View old = sheet;
      pulling = false;
      sheet = null;
      if (dy > h.dp(55))
        old.animate()
            .translationY(s.H)
            .setDuration(200)
            .withEndAction(
                () -> {
                  if (h.panel == old) h.close();
                });
      else old.animate().translationY(0).setDuration(160);
    }
    return true;
  }

  // A release in an uncaptured margin must not silently replace a different tile.
  boolean overSlots(Scene s) {
    return s.quickAt(x, y) != null || s.pick(x, y) != null;
  }

  final class Preview extends View {
    final String id;
    final Bitmap tile;
    final TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    final Path outline = new Path();

    Preview(String app) {
      super(h);
      id = app;
      tile = h.scene.menuTile(id, h.dp(70));
      paint.setTextSize(h.dp(14));
      paint.setTextAlign(Paint.Align.CENTER);
      setElevation(h.dp(16));
    }

    float centerX() {
      return moved ? x : Scene.limit(x, 38 * h.d, h.scene.W - 38 * h.d);
    }

    float centerY() {
      if (moved) return y;
      return y < 150 * h.d ? y + 100 * h.d : y - 74 * h.d;
    }

    protected void onDraw(Canvas c) {
      Scene s = h.scene;
      float d = h.d;
      View folder = h.folderTarget("", x, y);
      Scene.Cell cell = s.tiles.target;
      String label = "Рабочий стол";
      outline.reset();
      if (folder != null) {
        float cx = folder.getX() + folder.getWidth() / 2f - s.getX(),
            cy = folder.getY() + folder.getHeight() / 2f - s.getY();
        outline.addCircle(cx, cy, 35 * d, Path.Direction.CW);
        label = "В папку";
      } else if (cell != null) {
        float[] q = cell.q;
        outline.moveTo(q[0], q[1]);
        for (int i = 2; i < 8; i += 2) outline.lineTo(q[i], q[i + 1]);
        outline.close();
        label = cell.key.startsWith("D") ? "Панель" : "Куб";
        String old = h.names.get(h.slot(cell.key));
        if (old != null) label += " · заменить " + old;
      } else if (overSlots(s)) {
        label = "Наведите на центр плитки";
        outline.addCircle(x, y, 9 * d, Path.Direction.CW);
      } else
        outline.addRoundRect(
            x - 26 * d, y - 26 * d, x + 26 * d, y + 26 * d, 10 * d, 10 * d, Path.Direction.CW);
      paint.setStyle(Paint.Style.FILL);
      paint.setColor(0x6638ceff);
      c.drawPath(outline, paint);
      paint.setStyle(Paint.Style.STROKE);
      paint.setStrokeWidth(3 * d);
      paint.setColor(0xff9af8ff);
      c.drawPath(outline, paint);
      float cx = centerX();
      float cy = centerY();
      c.drawLine(x, y, cx, cy, paint);
      paint.setStyle(Paint.Style.FILL);
      c.drawCircle(x, y, 5 * d, paint);
      c.drawBitmap(tile, cx - tile.getWidth() / 2f, cy - tile.getHeight() / 2f, paint);
      String title =
          TextUtils.ellipsize(
                  h.names.get(id) + "  →  " + label,
                  paint,
                  getWidth() - 40 * d,
                  TextUtils.TruncateAt.END)
              .toString();
      float half = paint.measureText(title) / 2 + 12 * d;
      cx = Scene.limit(cx, half + 5 * d, getWidth() - half - 5 * d);
      cy += cy < 74 * d ? 54 * d : -54 * d;
      paint.setColor(0xf6081933);
      c.drawRoundRect(cx - half, cy - 15 * d, cx + half, cy + 15 * d, 15 * d, 15 * d, paint);
      paint.setColor(Color.WHITE);
      c.drawText(title, cx, cy + 5 * d, paint);
      if (s.boundary.active != 0) postInvalidateOnAnimation();
    }
  }
}
