package ru.holocube;

import static java.lang.Math.*;

/** Intersect the pointer ray with the actual projected tiles, including tilted faces. */
final class DragEdge {
  float cx, cy, ux, uy, reach, outer, half;
  int active;
  float delay, angle, entry;

  void begin(float centerX, float centerY, float x, float y) {
    cx = centerX;
    cy = centerY;
    reach = (float) hypot(x - cx, y - cy);
    ux = (x - cx) / max(1, reach);
    uy = (y - cy) / max(1, reach);
    outer = half = 0;
  }

  void include(float[] q) {
    float lo = Float.MAX_VALUE, hi = -Float.MAX_VALUE;
    for (int i = 0; i < 8; i += 2) {
      int j = (i + 2) % 8;
      float ax = q[i] - cx, ay = q[i + 1] - cy, bx = q[j] - cx, by = q[j + 1] - cy;
      float a = ax * uy - ay * ux, b = bx * uy - by * ux;
      if ((a > 0) == (b > 0)) continue;
      float k = a / (a - b);
      float r = (ax + k * (bx - ax)) * ux + (ay + k * (by - ay)) * uy;
      lo = min(lo, r);
      hi = max(hi, r);
    }
    if (hi > outer && hi - lo > .01f) {
      outer = hi;
      half = (hi + lo) / 2;
    }
  }

  int direction() {
    if (outer <= 0 || reach <= half) return 0;
    return abs(ux) >= abs(uy) ? (ux > 0 ? 1 : -1) : (uy > 0 ? 2 : -2);
  }

  void reset() {
    active = 0;
    delay = angle = 0;
  }

  boolean advance(Rotation pose, float ms) {
    int dir = direction();
    // A changing silhouette must not stop a stationary finger mid-turn.
    if (dir == 0 && active != 0 && reach >= entry - 3 && angle > 0) dir = active;
    if (dir != active) {
      reset();
      active = dir;
      entry = reach;
    }
    if (active == 0) return false;
    // Brief dwell lets users drop on an outside cell without a stray turn.
    delay += ms;
    if (delay < 150) return false;
    float step = min((float) PI / 2 - angle, ms * .00265f);
    pose.turn(abs(dir) == 2 ? -signum(dir) * step : 0, abs(dir) == 1 ? dir * step : 0, 0);
    angle += step;
    if (angle > 1.57079f) {
      angle = 0;
      delay = -240;
    }
    return true;
  }
}
