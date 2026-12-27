package ru.holocube;

import static java.lang.Math.*;

/** Intersect the pointer ray with the actual projected tiles, including tilted faces. */
final class DragEdge {
  float cx, cy, ux, uy, reach, outer;
  int active;
  float elapsed, lastAngle, nearest;
  boolean waiting;
  float reactionDistance;
  float repeatDistance = 12, duration = 500;
  boolean enabled = true;

  void begin(float centerX, float centerY, float x, float y) {
    cx = centerX;
    cy = centerY;
    reach = (float) hypot(x - cx, y - cy);
    ux = (x - cx) / max(1, reach);
    uy = (y - cy) / max(1, reach);
    outer = 0;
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
    }
  }

  int direction() {
    if (outer <= 0 || reach <= outer + reactionDistance + .001f) return 0;
    return abs(ux) >= abs(uy) ? (ux > 0 ? 1 : -1) : (uy > 0 ? 2 : -2);
  }

  void reset() {
    active = 0;
    waiting = false;
    elapsed = lastAngle = 0;
  }

  // A stationary pointer must never advance another face, even if the
  // projected outline changes underneath it during the first turn.
  boolean advance(Rotation pose, float ms) {
    if (!enabled) {
      reset();
      return false;
    }
    int dir = direction();
    if (active == 0) {
      if (waiting) nearest = min(nearest, reach);
      if (dir == 0) return false;
      if (waiting) {
        if (reach - nearest < repeatDistance) return false;
      }
      active = dir;
      elapsed = lastAngle = 0;
    }
    elapsed += ms;
    float u = min(1, elapsed / duration);
    float angle = (float) (PI * .5) * u * u * (3 - 2 * u);
    float step = angle - lastAngle;
    pose.turn(
        abs(active) == 2 ? signum(active) * step : 0, abs(active) == 1 ? -active * step : 0, 0);
    lastAngle = angle;
    if (u >= 1) {
      active = 0;
      waiting = true;
      nearest = reach;
    }
    return true;
  }
}
