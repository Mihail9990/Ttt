package ru.holocube;

final class TileMotion {
  float lift, travel;

  static float approach(float value, float goal, float step) {
    return value + Math.max(-step, Math.min(step, goal - value));
  }

  static float smooth(float t) {
    return t * t * (3 - 2 * t);
  }

  void update(float dt, float height, boolean fly) {
    lift = approach(lift, height, dt / (height > lift ? 310 : 440));
    travel = approach(travel, fly ? 1 : 0, dt / 350);
  }

  static float wave(float distance, float pitch) {
    return .5f * smooth(Math.max(0, Math.min(1, 2 - distance / pitch)));
  }

  // Projected faces can have opposite winding. Match corners to the
  // screen-aligned tile before interpolating so the quad cannot fold.
  static int corner(float[] q, int index) {
    int start = 0;
    for (int i = 2; i < 8; i += 2) if (q[i] + q[i + 1] < q[start] + q[start + 1]) start = i;
    float cross = (q[2] - q[0]) * (q[7] - q[1]) - (q[3] - q[1]) * (q[6] - q[0]);
    return (start + (cross > 0 ? index : -index) + 8) % 8;
  }

  static float landing(float t) {
    float u = t - 1;
    return 1 + u * u * (1.85f * u + .85f);
  }
}
