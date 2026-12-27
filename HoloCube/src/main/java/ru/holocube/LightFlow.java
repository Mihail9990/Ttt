package ru.holocube;

import static java.lang.Math.*;

/** A deterministic stream from the emitter to the current silhouette of the cube. */
final class LightFlow {
  static final int MAX = 72;
  final Rotation previous = new Rotation();
  private boolean initialized;
  private double travel;
  float twist, pulse, x, y, radius, opacity;
  private float time;

  void advance(Rotation q, float seconds, int speed, boolean follow, boolean breathe) {
    float dt = min(.08f, max(0, seconds));
    time = (time + dt) % 10000;
    travel += dt * (.10 + speed * .0055);
    pulse = breathe ? (float) sin(time * 1.75) : 0;
    // q * inverse(previous) gives the change in screen axes, including
    // inertial, magnetic and automatic motion. q and -q are the same pose.
    if (follow && initialized && dt > 0) {
      Rotation p = previous;
      double w = q.w * p.w + q.x * p.x + q.y * p.y + q.z * p.z;
      double dx = q.x * p.w - q.w * p.x - q.y * p.z + q.z * p.y;
      double dy = q.y * p.w - q.w * p.y - q.z * p.x + q.x * p.z;
      double dz = q.z * p.w - q.w * p.z - q.x * p.y + q.y * p.x;
      double magnitude = sqrt(dx * dx + dy * dy + dz * dz);
      double axis = abs(dy) > abs(dx) ? dy : -dx;
      if (abs(dz) > abs(axis)) axis = dz;
      double angle = copySign(2 * atan2(magnitude, abs(w)), w < 0 ? -axis : axis);
      float target = (float) tanh(angle / (dt * 2.8));
      twist += (target - twist) * (1 - exp(-dt / (abs(target) > abs(twist) ? .105 : .42)));
    } else if (!follow) twist = 0;
    previous.copy(q);
    initialized = true;
  }

  static int count(int amount) {
    return max(0, min(MAX, round(amount * MAX * .01f)));
  }

  float age(int i) {
    return (float) ((travel * (.72 + .53 * ((i * .41421356) % 1)) + i * .61803399) % 1);
  }

  void sample(
      int i,
      float z,
      float cx,
      float base,
      float r,
      float size,
      float density,
      int width,
      DragEdge edge) {
    double seed = i * 2.39996323;
    double a = seed + .15 * sin(time * 1.4 + seed) + twist * (5.4 * z + .65 * sin(3 * z));
    float spread = (.22f + .49f * ((i * .73205f) % 1));
    float reach = min(size * .99f, r * .54f + (size * .80f - r * .54f) * z);
    x = cx + reach * (spread * (float) cos(a) + .058f * (float) sin(seed * 3 + z * 7));
    float top = edge.bottomAt(x);
    float start = base + .08f * r * spread * (float) sin(a);
    y = start + (min(start, top) - start) * z;
    float strength = (float) (.7 + .3 * sin(seed + time * 2.1));
    opacity = min(1, z * 9) * min(1, (1 - z) * 5) * strength;
    radius = density * (.54f + width * .029f) * (.55f + .82f * ((i * .32472f) % 1));
  }
}
