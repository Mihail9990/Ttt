package ru.holocube;

import static java.lang.Math.*;

/** Screen gestures become angular displacement about the fixed cube centre. */
final class Spin {
  final Rotation origin = new Rotation();
  private double x, y, z, radius, gain, startX, startY, roll;
  private boolean rim, decided;
  private double wx, wy, wz, friction;
  private long last;
  private final long[] stamps = new long[32];
  private final double[][] samples = new double[32][3];
  private int count;

  boolean active() {
    return wx != 0 || wy != 0 || wz != 0;
  }

  void stop() {
    wx = wy = wz = 0;
  }

  void begin(
      Rotation pose, double offsetX, double offsetY, double size, double sensitivity, long now) {
    stop();
    origin.copy(pose);
    startX = offsetX;
    startY = offsetY;
    radius = max(1, size);
    gain = sensitivity;
    x = y = z = roll = 0;
    decided = rim = false;
    count = 0;
    remember(now);
  }

  // Ignore small cross-axis drift, then blend smoothly into a diagonal gesture.
  private static double filter(double minor, double major) {
    double t = min(1, max(0, (abs(minor) - .24 * abs(major)) / (.31 * abs(major) + 1e-8)));
    return minor * t * t * (3 - 2 * t);
  }

  void drag(Rotation pose, double dx, double dy, long now) {
    if (!decided) {
      double r = hypot(startX, startY);
      rim = r > radius * 1.02 && abs(startX * dy - startY * dx) > .88 * r * hypot(dx, dy);
      decided = true;
    }
    if (rim) {
      double a = startX + dx, b = startY + dy;
      if (hypot(a, b) > radius * .32) {
        double angle = atan2(startX * b - startY * a, startX * a + startY * b);
        roll += atan2(sin(angle - roll), cos(angle - roll));
        z = roll * gain;
      }
    } else {
      x = -filter(dy, dx) * gain / radius;
      y = filter(dx, dy) * gain / radius;
    }
    pose.copy(origin);
    pose.turn(x, y, z);
    remember(now);
  }

  private void remember(long now) {
    int i = count++ % samples.length;
    stamps[i] = now;
    samples[i][0] = x;
    samples[i][1] = y;
    samples[i][2] = z;
  }

  void release(long now, int power, int brake) {
    release(now, power, brake, false);
  }

  boolean slowing() {
    return wx * wx + wy * wy + wz * wz < .09;
  }

  void release(long now, int power, int brake, boolean snap) {
    stop();
    if (count < 2 || power <= 0) return;
    int i = (count - 1) % samples.length;
    if (now - stamps[i] > 100) return;
    for (int k = 2; k <= min(count, samples.length); k++) {
      int j = (count - k) % samples.length;
      if (now - stamps[j] > 120) break;
      i = j;
    }
    double rate = 1000.0 / max(16, now - stamps[i]);
    double a = (x - samples[i][0]) * rate,
        b = (y - samples[i][1]) * rate,
        c = (z - samples[i][2]) * rate;
    double speed = sqrt(a * a + b * b + c * c);
    if (speed < (snap ? 3.0 : 1.3)) return;
    double scale = min(27, (speed - 1.3) * power / 65.0) / speed;
    wx = a * scale;
    wy = b * scale;
    wz = c * scale;
    friction = .55 + brake * .024;
    last = now;
  }

  // Integrate exponential drag exactly, independent of display refresh rate.
  void advance(Rotation pose, long now) {
    if (!active() || now <= last) return;
    double decay = exp(-friction * (now - last) / 1000.0);
    double step = (1 - decay) / friction;
    pose.turn(wx * step, wy * step, wz * step);
    wx *= decay;
    wy *= decay;
    wz *= decay;
    last = now;
    if (wx * wx + wy * wy + wz * wz < .0016) stop();
  }
}
