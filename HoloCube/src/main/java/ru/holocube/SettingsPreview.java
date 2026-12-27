package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;
import android.os.SystemClock;
import android.view.MotionEvent;

/** Separate projection buffers keep the desktop hit map intact during preview. */
final class SettingsPreview extends Scene {
  final SettingsPage side;
  final Rotation pose = new Rotation();
  boolean rotating, dragged;
  float px, py;

  SettingsPreview(SettingsPage page) {
    super(page.h);
    side = page;
    preview = true;
    // Present three sides on entry without changing the saved desktop pose.
    defaultAngle();
    pose.copy(rot);
    setContentDescription("Предпросмотр куба. Проведите пальцем для вращения");
    setElevation(3 * d);
  }

  protected void onDraw(Canvas c) {
    W = getWidth();
    H = getHeight();
    if (W < 1 || H < 1) return;
    long now = SystemClock.uptimeMillis();
    float dt = min(.05f, (now - last) * .001f);
    last = now;
    t += dt;
    if (!rotating && (alignment != null || spin.active())) advanceSpin(pose, now);
    else if (!rotating && h.pref.getBoolean("autoSpin", false))
      pose.turn(0, h.num("autoSpeed", 20) * .01 * dt, 0);
    Scene main = h.scene;
    float v = side.progress;
    double k = FaceAlignment.dot(main.rot, pose) < 0 ? -v : v;
    rot.w = (1 - v) * main.rot.w + k * pose.w;
    rot.x = (1 - v) * main.rot.x + k * pose.x;
    rot.y = (1 - v) * main.rot.y + k * pose.y;
    rot.z = (1 - v) * main.rot.z + k * pose.z;
    double norm = sqrt(FaceAlignment.dot(rot, rot));
    rot.w /= norm;
    rot.x /= norm;
    rot.y /= norm;
    rot.z /= norm;
    float scale = min(H / 4.7f, W / 4.15f);
    float size = scale * h.num("size", 86) / 86;
    float lift = size * (1.94f + h.num("lift", 32) * .01f);
    float fit = min(1f, H / (lift + size * 1.84f + scale * .55f));
    size *= fit;
    lift *= fit;
    scale *= fit;
    float bottom = min(H * .5f + (lift + size * 1.44f) * .5f, H - scale * .55f);
    X = (main.X - getLeft() - side.page.getTranslationX()) * (1 - v) + W * .5f * v;
    B = (main.B - getTop()) * (1 - v) + bottom * v;
    S = main.S * (1 - v) + size * v;
    R = main.R * (1 - v) + scale * 1.52f * h.num("base", 95) / 100 * v;
    Y =
        (main.Y - getTop()) * (1 - v)
            + (bottom - lift + (h.on("float") ? d * 2 * (float) sin(t * 1.75) : 0)) * v;
    color = h.tint();
    if (side.theme == 2) {
      light(c, W * .26f, H * .47f, H * .54f, 0x752952da);
      light(c, W * .74f, H * .50f, H * .56f, 0x779820ea);
      c.save();
      c.rotate(-13, W / 2, H * .44f);
      line(0x7787cfff, d);
      c.drawOval(W * .13f, H * .21f, W * .87f, H * .68f, p);
      c.restore();
    }
    if (h.on("showBase")) base(c);
    cube(c, dt * 1000);
    if (h.active && isShown()) postInvalidateDelayed(rotating || alignment != null || spin.active() ? 16 : 40);
  }

  public boolean onTouchEvent(MotionEvent e) {
    float x = e.getX(), y = e.getY();
    int action = e.getActionMasked();
    if (action == MotionEvent.ACTION_DOWN) {
      px = x;
      py = y;
      rotating = true;
      dragged = false;
      beginSpin(pose, x, y, e.getEventTime());
    } else if (action == MotionEvent.ACTION_CANCEL || action == MotionEvent.ACTION_POINTER_DOWN) {
      rotating = false;
    } else if (rotating && (action == MotionEvent.ACTION_MOVE || action == MotionEvent.ACTION_UP)) {
      if (hypot(x - px, y - py) >= 7 * d) dragged = true;
      if (dragged) spin.drag(pose, x - px, y - py, e.getEventTime());
      if (action == MotionEvent.ACTION_UP) {
        rotating = false;
        if (dragged) releaseSpin(pose, e.getEventTime());
      }
    }
    invalidate();
    return true;
  }
}
