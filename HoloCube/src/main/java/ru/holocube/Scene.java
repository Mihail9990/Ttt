package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;
import android.os.*;
import android.view.*;
import java.util.*;

class Scene extends View {
  Home h;
  boolean aligned, dragFace;
  final FaceTurn faceTurn = new FaceTurn();
  android.animation.ValueAnimator snap;
  float preview;
  final Rotation rot = new Rotation();
  final Paint p = new Paint(7);
  final Matrix mat = new Matrix();
  final ArrayList<Cell> cells = new ArrayList<>(), pool = new ArrayList<>();
  final float[] unit = {-1, -1, 1, -1, 1, 1, -1, 1};
  String time = "", date = "";
  long minute = -1;
  float W, H, X, Y, B, S, R, d, dock, vx, vy, t;
  long last;
  int color;

  Scene(Home a) {
    super(a);
    h = a;
    d = h.d;
    defaultAngle();
    aligned = h.pref.getBoolean("aligned", false);
    if (h.pref.contains("qw")) {
      rot.w = h.f("qw", 1);
      rot.x = h.f("qx", 0);
      rot.y = h.f("qy", 0);
      rot.z = h.f("qz", 0);
    }
  }

  void defaultAngle() {
    vx = vy = 0;
    rot.w = 1;
    rot.x = rot.y = rot.z = 0;
    rot.turn(0, -.745, 0);
    rot.turn(-.50, 0, 0);
  }

  void rotationMode(boolean lock) {
    finishTurn();
    aligned = lock;
    vx = vy = 0;
    if (lock) rot.copy(new Rotation());
    save();
    invalidate();
  }

  void finishTurn() {
    if (snap != null) snap.end();
    if (dragFace) {
      faceTurn.settle(rot, 0, 1);
      dragFace = false;
    }
  }

  void settleFace(boolean cancel) {
    dragFace = false;
    double goal = faceTurn.target(cancel);
    snap = android.animation.ValueAnimator.ofFloat(0, 1);
    snap.setDuration(230);
    snap.setInterpolator(new android.view.animation.DecelerateInterpolator());
    snap.addUpdateListener(
        a -> {
          faceTurn.settle(rot, goal, (float) a.getAnimatedValue());
          invalidate();
        });
    snap.addListener(
        new android.animation.AnimatorListenerAdapter() {
          public void onAnimationEnd(android.animation.Animator a) {
            faceTurn.settle(rot, goal, 1);
            snap = null;
            save();
          }
        });
    snap.start();
  }

  void edgeTurn(boolean left) {
    if (aligned) {
      finishTurn();
      float sign = left ? -1 : 1;
      faceTurn.begin(rot, sign, 0);
      faceTurn.drag(rot, sign, 0, .4f);
      settleFace(false);
    } else rot.turn(0, left ? -.055 : .055, 0);
  }

  void save() {
    if (dragFace || snap != null) return;
    h.pref
        .edit()
        .putBoolean("aligned", aligned)
        .putFloat("qw", (float) rot.w)
        .putFloat("qx", (float) rot.x)
        .putFloat("qy", (float) rot.y)
        .putFloat("qz", (float) rot.z)
        .apply();
  }

  static float limit(float x, float a, float b) {
    return max(a, min(b, x));
  }

  int alpha(int c, int a) {
    return (c & 0xffffff) | (a << 24);
  }

  void fill(int c) {
    p.setShader(null);
    p.setStyle(Paint.Style.FILL);
    p.setColor(c);
  }

  void line(int c, float width) {
    fill(c);
    p.setStyle(Paint.Style.STROKE);
    p.setStrokeWidth(width);
  }

  void text(Canvas c, String s, float x, float y, float size) {
    fill(Color.WHITE);
    p.setTextAlign(Paint.Align.CENTER);
    p.setTextSize(size);
    p.setShadowLayer(4 * d, 0, d, 0xaa000000);
    c.drawText(s, x, y, p);
    p.clearShadowLayer();
  }

  void light(Canvas c, float x, float y, float r, int rgb) {
    fill(-1);
    p.setShader(new RadialGradient(x, y, r, rgb, alpha(rgb, 0), Shader.TileMode.CLAMP));
    c.drawCircle(x, y, r, p);
  }

  void base(Canvas c) {
    float r = R;
    if (h.on("glow")) {
      c.save();
      c.translate(X, B + .18f * r);
      c.scale(1, .34f);
      light(c, 0, 0, 1.40f * r, alpha(color, 175));
      c.restore();
    }
    if (h.on("rays")) {
      Path cone = new Path();
      cone.moveTo(X - .34f * r, B);
      cone.lineTo(X - S * 1.3f, Y);
      cone.lineTo(X + S * 1.3f, Y);
      cone.lineTo(X + .34f * r, B);
      cone.close();
      fill(-1);
      p.setShader(new LinearGradient(X, B, X, Y, alpha(color, 176), 0, Shader.TileMode.CLAMP));
      c.drawPath(cone, p);
      for (int i = -9; i <= 9; i++) {
        float k = i / 9f;
        line(alpha(color, 60), d * .7f);
        p.setShader(new LinearGradient(X, B, X, Y, alpha(color, 155), 0, Shader.TileMode.CLAMP));
        c.drawLine(X + k * r * .32f, B, X + k * S * 1.25f, Y, p);
      }
    }
    if (h.on("particles"))
      for (int i = 0; i < 34; i++) {
        float z = (t * .25f + i * .618f) % 1;
        fill(alpha(color, (int) (210 * (1 - z))));
        c.drawCircle(
            X + (float) sin(i * 83) * r * (.3f + z), B - z * (B - Y), d * (1 + i % 3) * .55f, p);
      }
    c.save();
    c.translate(X, B);
    c.scale(r, r * .20f);
    fill(-1);
    p.setShader(
        new LinearGradient(
            -1,
            0,
            1,
            0,
            new int[] {0xff121735, 0xff879abe, 0xff121128, 0xff05071b, 0xff606880, 0xff141a29},
            null,
            Shader.TileMode.CLAMP));
    c.drawCircle(0, .40f, 1, p);
    c.drawRect(-1, 0, 1, .4f, p);
    line(color, .025f);
    c.drawArc(-1, -.6f, 1, 1.4f, 0, 180, false, p);
    fill(0xff09112b);
    c.drawCircle(0, 0, 1, p);
    for (float a : new float[] {1, .93f, .76f, .61f, .55f, .31f}) {
      line(alpha(color, 85), .056f);
      c.drawCircle(0, 0, a, p);
      line(a > .95f ? 0xffe6efff : color, .013f);
      c.drawCircle(0, 0, a, p);
    }
    line(-1, .018f);
    c.drawArc(-.84f, -.84f, .84f, .84f, t * 42, 89, false, p);
    light(c, 0, 0, .81f, color);
    light(c, 0, 0, .4f, -1);
    c.restore();
    light(c, X, B, .42f * r, alpha(color, 130));
    if (h.on("glow")) {
      light(c, X, B, .22f * r, 0xccf0ffff);
      for (float k : new float[] {-.84f, .84f}) {
        light(c, X + k * r, B + .11f * r, .18f * r, alpha(color, 205));
        light(c, X + k * r, B + .11f * r, .055f * r, 0xeeffffff);
      }
    }
  }

  class Cell {
    String key;
    float[] q = new float[8];

    Cell(String k) {
      key = k;
    }

    boolean contains(float x, float y) {
      boolean pos = false, neg = false;
      for (int i = 0; i < 8; i += 2) {
        int j = (i + 2) % 8;
        float z = (q[j] - q[i]) * (y - q[i + 1]) - (q[j + 1] - q[i + 1]) * (x - q[i]);
        pos |= z > 0;
        neg |= z < 0;
      }
      return !(pos && neg);
    }
  }

  String hit(float x, float y) {
    if (y > dock - 35 * d) return "D" + (int) limit(x / W * 5, 0, 4);
    for (Cell cell : cells) if (cell.contains(x, y)) return cell.key;
    if (h.on("showBase") && abs(x - X) <= R + 8 * d && abs(y - B) < max(24 * d, R * .29f))
      return "base";
    return "";
  }

  void cube(Canvas c) {
    cells.clear();
    int n = h.num("grid", 3);
    float[][] axes = rot.axes();
    for (int face = 0; face < 6; face++) {
      int axis = face / 2, sg = face % 2 == 0 ? 1 : -1;
      float[] normal = axes[axis], u = axes[(axis + 1) % 3], v = axes[(axis + 2) % 3];
      if (normal[2] * sg <= .126f) continue;
      for (int i = 0; i < n * n; i++) {
        int index = face * n * n + i;
        while (pool.size() <= index) pool.add(new Cell("C" + pool.size()));
        Cell cell = pool.get(index);
        cells.add(cell);
        float[] q = cell.q;
        for (int j = 0; j < 8; j += 2) {
          float a = (2 * (i % n) + 1 + unit[j]) / n - 1,
              b = (2 * (i / n) + 1 + unit[j + 1]) / n - 1;
          float m = S / (1 - (sg * normal[2] + a * u[2] + b * v[2]) / 8);
          q[j] = X + m * (sg * normal[0] + a * u[0] + b * v[0]);
          q[j + 1] = Y + m * (sg * normal[1] + a * u[1] + b * v[1]);
        }
        mat.reset();
        if (!mat.setPolyToPoly(unit, 0, q, 0, 4)) continue;
        c.save();
        c.concat(mat);
        fill(alpha(0x091029, h.num("solid", 235)));
        c.drawRect(-1, -1, 1, 1, p);
        float r = h.num("round", 29) * .01f, g = 1 - h.num("gap", 6) * .01f;
        int hue =
            h.num("theme", 0) == 0
                ? Color.HSVToColor(new float[] {(face * 39 + i * 14 + 180) % 360, .68f, 1})
                : color;
        fill(-1);
        p.setShader(
            new LinearGradient(0, -1, 0, 1, alpha(hue, 154), 0x66040a19, Shader.TileMode.CLAMP));
        c.drawRoundRect(-g, -g, g, g, r, r, p);
        if (h.on("glow")) {
          line(alpha(hue, h.num("brightness", 100) * 55 / 100), .115f);
          c.drawRoundRect(-g, -g, g, g, r, r, p);
          line(alpha(hue, h.num("brightness", 100) * 255 / 100), .028f);
          c.drawRoundRect(-g, -g, g, g, r, r, p);
        }
        line(0xbbe4faff, .026f);
        c.drawRect(-1, -1, 1, 1, p);
        c.restore();
        if (h.on("glow") && i == 0) {
          light(c, q[0], q[1], .19f * S, alpha(hue, 175));
          light(c, q[0], q[1], .07f * S, 0xeeffffff);
        }
        // Remove the rotational part of the projected tile basis.
        // A symmetric stretch keeps artwork upright even after a full flip.
        float ax = (q[2] + q[4] - q[0] - q[6]) / 4, ay = (q[3] + q[5] - q[1] - q[7]) / 4;
        float bx = (q[6] + q[4] - q[0] - q[2]) / 4, by = (q[7] + q[5] - q[1] - q[3]) / 4;
        float det = abs(ax * by - ay * bx),
            len = (float) sqrt(ax * ax + ay * ay + bx * bx + by * by + 2 * det);
        float shear = (ax * ay + bx * by) / len;
        mat.setValues(
            new float[] {
              (ax * ax + bx * bx + det) / len,
              shear,
              (q[0] + q[2] + q[4] + q[6]) / 4,
              shear,
              (ay * ay + by * by + det) / len,
              (q[1] + q[3] + q[5] + q[7]) / 4,
              0,
              0,
              1
            });
        c.save();
        c.concat(mat);
        icon(c, h.slot(cell.key), 0, 0, g * .78f);
        c.restore();
      }
    }
  }

  RectF bounds = new RectF();

  RectF iconBox(float x, float y, float r) {
    bounds.set(x - r, y - r, x + r, y + r);
    return bounds;
  }

  void icon(Canvas c, String id, float x, float y, float r) {
    Bitmap b = h.icons.get(id);
    if (b == null) {
      line(0x88ffffff, r * .07f);
      c.drawLine(x - r * .32f, y, x + r * .32f, y, p);
      c.drawLine(x, y - r * .32f, x, y + r * .32f, p);
      return;
    }
    fill(-1);
    c.drawBitmap(b, null, iconBox(x, y, r), p);
  }

  protected void onDraw(Canvas c) {
    W = getWidth();
    H = getHeight();
    if (W < 1 || H < 1) return;
    long now = SystemClock.uptimeMillis();
    float dt = min(.05f, (now - last) * .001f);
    last = now;
    if (mode == null && h.panel == null && h.moving == null) {
      t += dt;
      if (abs(vx) + abs(vy) > .03f) {
        rot.turn(vy * dt, vx * dt, 0);
        vx *= exp(-5 * dt);
        vy *= exp(-5 * dt);
        if (abs(vx) + abs(vy) <= .03f) save();
      } else if (!aligned && !h.on("manual")) rot.turn(0, .21f * dt, 0);
    }
    h.wall(c, W, H, p);
    dock = H - 44 * d;
    float w = min(W, (dock - 46 * d) * .88f);
    int room = h.num("room", 0);
    float fy = h.f("y" + room, .78f);
    float depth = h.on("depth") ? 1 + (fy - .78f) * .4f : 1;
    S = w * .233f * h.num("size", 86) / 86 * depth;
    R = w * .34f * h.num("base", 95) / 100 * depth;
    float span = max(S * 1.8f, R);
    X = limit(h.f("x" + room, .5f) * W, span, W - span);
    float lift = S * (1.94f + h.num("lift", 32) * .01f) + 8 * d;
    B = limit(fy * H, min(dock - 43 * d - R * .3f, lift + S * 1.8f), dock - 43 * d - R * .3f);
    Y = B - lift + (h.on("float") ? d * 3 * (float) sin(t * 1.75) : 0);
    color = h.tint();
    if (preview > 0) {
      c.drawColor(alpha(0x040a21, (int) (preview * 108)));
      c.save();
      float height = H - h.holoHeight;
      float factor = Math.min(1, (height - 12 * d) / (W * 1.14f));
      c.translate((W * .5f - X) * preview, (height * .5f - (B + Y - S * 1.47f) * .5f) * preview);
      float zoom = 1 + (factor - 1) * preview;
      c.scale(zoom, zoom, X, (B + Y - S * 1.47f) * .5f);
    }
    if (preview == 0 && h.on("clock") && Y - S * 1.74f > 105 * d) {
      if (minute != System.currentTimeMillis() / 60000) {
        minute = System.currentTimeMillis() / 60000;
        time = android.text.format.DateFormat.getTimeFormat(h).format(new Date());
        date = new java.text.SimpleDateFormat("EEEE, d MMMM", new Locale("ru")).format(new Date());
      }
      text(c, time, W / 2, 65 * d, 49 * d);
      text(c, date, W / 2, 90 * d, 15 * d);
    }
    if (h.on("showBase")) base(c);
    cube(c);
    if (preview > 0) {
      c.restore();
      return;
    }
    fill(alpha(0x111429, h.num("dockAlpha", 181)));
    c.drawRoundRect(8 * d, dock - 33 * d, W - 8 * d, dock + 33 * d, 27 * d, 27 * d, p);
    line(alpha(color, 142), d);
    c.drawRoundRect(8 * d, dock - 33 * d, W - 8 * d, dock + 33 * d, 27 * d, 27 * d, p);
    for (int i = 0; i < 5; i++)
      icon(c, h.slot("D" + i), W * (i + .5f) / 5, dock, min(W * .078f, d * h.num("dock", 24)));
    if (isShown() && h.active) {
      boolean anim =
          h.on("float")
              || h.on("showBase")
              || !h.on("manual")
              || abs(vx) + abs(vy) > .03f
              || !h.on("static");
      postInvalidateDelayed(h.panel != null ? 250 : mode != null ? 16 : anim ? 33 : 1000);
    }
  }

  String mode;
  float x0, y0, x1, y1, angle;
  boolean moved, multi, stop;
  long prev;
  Runnable hold =
      () -> {
        if (mode == null || moved || h.moving != null) return;
        String key = mode;
        mode = null;
        performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        if (key.equals("base")) h.settings(true);
        else if (key.isEmpty()) h.settings(false);
        else h.edit(key);
      };

  public boolean onTouchEvent(MotionEvent e) {
    int a = e.getActionMasked();
    float x = e.getX(), y = e.getY();
    if (h.holoOpen) {
      if (a == MotionEvent.ACTION_DOWN) h.dismissHolo();
      return true;
    }
    if (a == 0) {
      finishTurn();
      mode = hit(x, y);
      stop = abs(vx) + abs(vy) > .15f;
      vx = vy = 0;
      moved = multi = false;
      x0 = x1 = x;
      y0 = y1 = y;
      prev = e.getEventTime();
      removeCallbacks(hold);
      postDelayed(hold, 1000);
      return true;
    }
    if (mode == null) return true;
    if (e.getPointerCount() > 1) {
      removeCallbacks(hold);
      moved = multi = true;
      float dx = e.getX(1) - x, dy = e.getY(1) - y;
      float ang = (float) atan2(dy, dx);
      vx = vy = 0;
      if (a == 2 && !aligned && mode.startsWith("C")) {
        rot.turn(0, 0, ang - angle);
        invalidate();
      }
      angle = ang;
      return true;
    }
    if (a == 2 && !multi) {
      if (!moved && hypot(x - x0, y - y0) < 7 * d) return true;
      moved = true;
      removeCallbacks(hold);
      if (mode.equals("base")) {
        String room = "" + h.num("room", 0);
        h.pref
            .edit()
            .putFloat("x" + room, limit((X + x - x1) / W, 0, 1))
            .putFloat("y" + room, limit((B + y - y1) / H, .12f, .9f))
            .apply();
      } else if (mode.startsWith("C")) {
        float k = h.num("speed", 65) * .015f / S, dx = (x - x1) * k, dy = (y1 - y) * k;
        if (aligned) {
          if (!dragFace) faceTurn.begin(rot, x - x0, y - y0);
          dragFace = true;
          faceTurn.drag(rot, x - x0, y - y0, k);
          invalidate();
          return true;
        }
        rot.turn(dy, dx, 0);
        float rate = 1000f / max(12, e.getEventTime() - prev);
        vx = limit(dx * rate, -7, 7);
        vy = limit(dy * rate, -7, 7);
      }
      prev = e.getEventTime();
      x1 = x;
      y1 = y;
      invalidate();
    }
    if (a == 1 || a == 3) {
      removeCallbacks(hold);
      String key = mode;
      mode = null;
      if (dragFace) settleFace(a == 3 || multi);
      else save();
      invalidate();
      if (!h.on("inertia") || e.getEventTime() - prev > 65 || a == 3) vx = vy = 0;
      if (a == 1 && !multi) {
        if (!moved && h.moving != null) {
          String from = h.moving;
          h.moving = null;
          h.place(h.slot(from), from, x, y);
          return true;
        }
        if (!moved && !key.equals("base") && !key.isEmpty() && !stop) h.launchSlot(key);
        if (key.isEmpty() && y0 - y > 38 * d) h.drawer(null);
        if (key.isEmpty() && y - y0 > 45 * d) h.shade();
      }
    }
    return true;
  }
}
