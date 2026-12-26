package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.MenuLayout.*;

import android.graphics.*;
import android.os.SystemClock;
import android.util.LruCache;
import android.view.*;
import java.util.*;

final class OrbitMenu extends View {
  final Home h;
  final int shape;
  final String target;
  final List<String> ids;
  final float d;
  final Paint p = new Paint(7);
  final Path path = new Path();
  final LruCache<String, Bitmap> icons = new LruCache<>(64);
  final float[] xyz = new float[3];
  final ArrayList<Item> items = new ArrayList<>();
  int used, page;
  float cx, cy, r, scroll, limit, yaw, pitch, vx, vy, downX, downY, lastX, lastY;
  long frame;
  VelocityTracker tracker;
  String pressed;
  boolean dragged;
  final Runnable hold = () -> startDrag();

  OrbitMenu(Home home, int type, List<String> apps, String key) {
    super(home);
    h = home;
    shape = type;
    ids = apps;
    target = key;
    d = h.d;
    setClickable(true);
    setContentDescription(new String[] {"Цилиндр", "Изогнутая стена", "Стеклянная сфера"}[shape]);
  }

  void reset() {
    page = 0;
    scroll = yaw = pitch = vx = vy = 0;
    stopPress();
    invalidate();
  }

  void stopPress() {
    removeCallbacks(hold);
    pressed = null;
  }

  void startDrag() {
    if (pressed != null && isAttachedToWindow() && target == null) h.drawerGesture.begin(pressed);
  }

  protected void onDetachedFromWindow() {
    stopPress();
    if (tracker != null) {
      tracker.recycle();
      tracker = null;
    }
    super.onDetachedFromWindow();
  }

  static final class Item {
    String id;
    float z, slope;
    final RectF box = new RectF();
  }

  void item(int i, float x, float y, float w, float height, float z) {
    if (used == items.size()) items.add(new Item());
    Item b = items.get(used++);
    b.id = ids.get(i);
    b.z = z;
    b.slope = 0;
    b.box.set(x - w / 2, y - height / 2, x + w / 2, y + height / 2);
  }

  void tiles(Canvas c) {
    List<Item> visible = items.subList(0, used);
    visible.sort((a, b) -> Float.compare(a.z, b.z));
    p.setStyle(Paint.Style.FILL);
    p.setShader(null);
    for (Item b : visible) {
      Bitmap icon = icons.get(b.id);
      if (icon == null) {
        icon = h.scene.menuTile(b.id, min(256, h.dp(98)));
        icons.put(b.id, icon);
      }
      p.setAlpha(b.z < 0 ? 36 : (int) (135 + 120 * b.z));
      c.save();
      c.translate(b.box.centerX(), b.box.centerY());
      c.skew(0, b.slope);
      c.translate(-b.box.centerX(), -b.box.centerY());
      c.drawBitmap(icon, null, b.box, p);
      if (b.id.equals(pressed)) {
        stroke(0xff9afaff, 2);
        c.drawRoundRect(b.box, 10 * d, 10 * d, p);
        p.setStyle(Paint.Style.FILL);
      }
      c.restore();
    }
    p.setAlpha(255);
  }

  void stroke(int color, float width) {
    p.setShader(null);
    p.setStyle(Paint.Style.STROKE);
    p.setColor(color);
    p.setStrokeWidth(width * d);
  }

  void caption(Canvas c, String text, float y) {
    p.setShader(null);
    p.setStyle(Paint.Style.FILL);
    p.setColor(0xffd2f5ff);
    p.setTextAlign(Paint.Align.CENTER);
    p.setTextSize(15 * d);
    p.setShadowLayer(4 * d, 0, 1, 0xff001328);
    c.drawText(text, cx, y, p);
    p.clearShadowLayer();
  }

  void glass(float top, float bottom) {
    p.setStyle(Paint.Style.FILL);
    p.setColor(Color.WHITE);
    p.setShader(
        new LinearGradient(
            0,
            top,
            0,
            bottom,
            new int[] {0xef264760, 0xe005142b, 0xf111213e},
            null,
            Shader.TileMode.CLAMP));
  }

  void wall(Canvas c, float height) {
    int cols = getWidth() < 390 * d ? 4 : 5;
    float step = min(getWidth() * .94f / cols, height / 3.5f);
    int rows = (ids.size() + cols - 1) / cols;
    float half = step * cols / 2, bow = step * .47f;
    float body = min(max(1, rows) * step, height - bow - 8 * d);
    limit = max(0, rows * step - body);
    scroll = min(scroll, limit);
    float top = cy - body / 2 + bow / 2;
    path.reset();
    path.moveTo(cx - half, top - bow);
    path.quadTo(cx, top + bow, cx + half, top - bow);
    path.rLineTo(0, body);
    path.quadTo(cx, top + body + bow, cx - half, top + body - bow);
    path.close();
    glass(top, top + body);
    c.drawPath(path, p);
    stroke(0x5571eeff, 5);
    c.drawPath(path, p);
    stroke(0xff77eaff, 1.4f);
    c.drawPath(path, p);
    c.save();
    c.clipPath(path);
    for (int i = 0; i < ids.size(); i++) {
      float dx = step * (i % cols + .5f - min(cols, ids.size()) * .5f);
      float y = top + (i / cols + .5f) * step - bow * bend(dx / half) - scroll;
      if (y < top - bow - step || y > top + body + step) continue;
      item(i, cx + dx, y, step, step * .97f, 1);
      items.get(used - 1).slope = -2 * bow * dx / (half * half);
    }
    tiles(c);
    c.restore();
    if (limit > 0) {
      float y = top - bow + (body - 36 * d) * scroll / limit;
      stroke(0xffadffff, 3);
      c.drawLine(cx + half, y, cx + half, y + 36 * d, p);
    }
  }

  void cylinder(Canvas c, float height) {
    int cols = columns(ids.size()), rows = (ids.size() + cols - 1) / cols;
    r = min(cx * .89f, height * .44f);
    float step = min(r * .56f, (float) (2 * PI * r / cols)), lip = r * .135f;
    float body = min(rows * step, height - 2 * lip - 10 * d);
    limit = max(0, rows * step - body);
    scroll = min(limit, scroll);
    float top = cy - body / 2;
    RectF rim = new RectF(cx - r, top - lip, cx + r, top + lip);
    path.reset();
    path.arcTo(rim, 180, 180);
    rim.offset(0, body);
    path.arcTo(rim, 0, 180);
    path.close();
    glass(top, top + body);
    c.drawPath(path, p);
    c.save();
    c.clipPath(path);
    for (int i = 0; i < ids.size(); i++) {
      float y = top + (i / cols + .5f) * step - scroll;
      if (y < top - step || y > top + body + step) continue;
      double a = angle(i, ids.size(), cols) + yaw;
      float z = (float) cos(a);
      if (abs(z) < .07f) continue;
      float width = min(step * 1.13f, (float) (1.9 * r * sin(PI / cols)));
      if (ids.size() - i / cols * cols <= 4) width = min(width, r * .50f);
      item(i, cx + r * .93f * (float) sin(a), y + lip * z, width * abs(z), min(width, step), z);
      items.get(used - 1).slope = Scene.limit((float) (-lip * tan(a) / r), -.6f, .6f);
    }
    tiles(c);
    c.restore();
    stroke(0x9975faff, 1);
    c.drawPath(path, p);
    for (int i = 0; i < 2; i++) {
      stroke(0x5569eaff, 6);
      c.drawArc(rim, 0, i == 0 ? 180 : 360, false, p);
      stroke(0xff95ffff, 1.5f);
      c.drawArc(rim, 0, i == 0 ? 180 : 360, false, p);
      rim.offset(0, -body);
    }
  }

  void globe(Canvas c, float height) {
    int count = min(PAGE, ids.size() - page * PAGE);
    r = min(cx * .90f, height * .48f);
    p.setStyle(Paint.Style.FILL);
    p.setColor(Color.WHITE);
    p.setShader(
        new RadialGradient(
            cx,
            cy,
            r,
            new int[] {0x95112140, 0xc0082641, 0xb82c7089, 0xee88fbff},
            new float[] {0, .82f, .96f, 1},
            Shader.TileMode.CLAMP));
    c.drawCircle(cx, cy, r, p);
    stroke(0x5562ecff, 1);
    for (int k = 1; k <= 4; k++) {
      float a = r * k / 5;
      c.drawOval(cx - a, cy - r, cx + a, cy + r, p);
      c.drawOval(cx - r, cy - a, cx + r, cy + a, p);
    }
    float size = min(.56f, 3.12f / (float) sqrt(count)) * r;
    for (int i = 0; i < count; i++) {
      sphere(xyz, i, count, yaw, pitch);
      float z = xyz[2];
      float scale = .52f + .48f * abs(z);
      item(
          i + page * PAGE,
          cx + xyz[0] * r * .87f,
          cy + xyz[1] * r * .87f,
          size * scale,
          size * scale,
          z);
    }
    tiles(c);
    stroke(0x7484faff, 5);
    c.drawCircle(cx, cy, r, p);
    stroke(0xffd2ffff, 1);
    c.drawCircle(cx, cy, r, p);
    stroke(0xaaffffff, 3);
    c.drawArc(cx - r * .95f, cy - r * .95f, cx + r * .95f, cy + r * .95f, 213, 38, false, p);
  }

  boolean paged() {
    return shape == SPHERE && ids.size() > PAGE;
  }

  protected void onDraw(Canvas c) {
    cx = getWidth() / 2f;
    float height = getHeight() - (paged() ? 48 * d : 0);
    cy = height / 2;
    used = 0;
    if (height < 45 * d || ids.isEmpty()) {
      caption(c, ids.isEmpty() ? "Ничего не найдено" : "Сверните клавиатуру", cy);
      return;
    }
    long now = SystemClock.uptimeMillis();
    float dt = min(.05f, (now - frame) * .001f);
    frame = now;
    if (abs(vx) + abs(vy) > 8) {
      move(vx * dt, vy * dt);
      float decay = (float) exp(-5 * dt);
      vx *= decay;
      vy *= decay;
      postInvalidateOnAnimation();
    }
    if (shape == WALL) wall(c, height);
    else if (shape == CYLINDER) cylinder(c, height);
    else {
      globe(c, height);
      if (paged())
        caption(
            c,
            "❮        " + (page + 1) + "  /  " + pages(ids.size()) + "        ❯",
            height + 29 * d);
    }
  }

  void move(float dx, float dy) {
    if (shape != WALL) yaw += dx / max(1, r);
    if (shape == SPHERE) pitch += dy / max(1, r);
    else scroll = Scene.limit(scroll - dy, 0, limit);
  }

  String pick(float x, float y) {
    for (int i = used - 1; i >= 0; i--) {
      Item b = items.get(i);
      if (b.z >= 0 && b.box.contains(x, y - b.slope * (x - b.box.centerX()))) return b.id;
    }
    return null;
  }

  public boolean onTouchEvent(MotionEvent e) {
    float x = e.getX(), y = e.getY();
    int a = e.getActionMasked();
    if (a == MotionEvent.ACTION_DOWN) {
      if (tracker != null) tracker.recycle();
      tracker = VelocityTracker.obtain();
      vx = vy = 0;
      lastX = downX = x;
      lastY = downY = y;
      dragged = false;
      pressed = paged() && y > getHeight() - 48 * d ? null : pick(x, y);
      if (pressed != null && target == null) postDelayed(hold, h.appDelay());
    }
    if (tracker == null) return true;
    tracker.addMovement(e);
    if (a == MotionEvent.ACTION_MOVE) {
      if (hypot(x - downX, y - downY) > 7 * d) {
        dragged = true;
        stopPress();
      }
      if (dragged) {
        move(x - lastX, y - lastY);
        lastX = x;
        lastY = y;
      }
    } else if (a == MotionEvent.ACTION_UP
        || a == MotionEvent.ACTION_CANCEL
        || a == MotionEvent.ACTION_POINTER_DOWN) {
      String id = pressed;
      stopPress();
      tracker.computeCurrentVelocity(1000, 2400 * d);
      if (a == MotionEvent.ACTION_UP && dragged) {
        vx = tracker.getXVelocity();
        vy = tracker.getYVelocity();
      }
      tracker.recycle();
      tracker = null;
      if (a == MotionEvent.ACTION_UP && !dragged) {
        if (paged() && downY > getHeight() - 48 * d) {
          page = (page + (x < cx ? -1 : 1) + pages(ids.size())) % pages(ids.size());
          yaw = pitch = 0;
        } else if (id != null && id.equals(pick(x, y))) {
          if (target == null) h.launch(id);
          else {
            h.put(target, id);
            h.close();
            h.desktop();
          }
        }
      }
    }
    invalidate();
    return true;
  }
}
