package ru.holocube;

import static java.lang.Math.*;

/** Screen gestures become angular displacement about the fixed cube centre. */
final class Spin {
  enum Mode {
    FREE("Свободный", "Свободный поворот во всех направлениях."),
    MAGNET("Магнитный", "Грани притягиваются к ровному положению с лёгкой отдачей."),
    STEP("Пошаговый", "Один свайп по основной оси открывает соседнюю грань."),
    ARC("Arcball", "Ведите палец по дуге, чтобы менять ось вращения на ходу."),
    MECHANICAL("Механический", "Одна ось за жест, сопротивление и щелчок при фиксации."),
    COMBINED("Arcball + магнит", "Свободное движение по дуге с инерцией и мягкой фиксацией грани.");

    final String title, hint;
    Mode(String title, String hint) {
      this.title = title;
      this.hint = hint;
    }

    boolean magnetic() {
      return this == MAGNET || this == COMBINED;
    }

    boolean locks() {
      return magnetic() || this == STEP || this == MECHANICAL;
    }
  }

  Mode mode = Mode.FREE;
  int magnet = 50;
  private final Rotation rawArc = new Rotation();
  private boolean horizontal;
  private double previousX, previousY;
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
    rawArc.copy(pose);
    previousX = previousY = 0;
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

  // A sphere near the centre, smoothly continued by a hyperbola outside it.
  private static double depth(double x, double y) {
    double r2 = x * x + y * y;
    return r2 <= .5 ? sqrt(1 - r2) : .5 / sqrt(r2);
  }

  private void arc(Rotation pose, double dx, double dy) {
    double scale = radius * 1.35;
    double a = (startX + previousX) / scale, b = (startY + previousY) / scale;
    double u = (startX + dx) / scale, v = (startY + dy) / scale;
    double c = depth(a, b), w = depth(u, v);
    double i = b * w - c * v, j = c * u - a * w, k = a * v - b * u;
    double len = sqrt(i * i + j * j + k * k);
    if (len > 1e-10) {
      double f = gain * atan2(len, a * u + b * v + c * w) / len;
      pose.turn(i * f, j * f, k * f);
      // Only the velocity estimator needs cumulative screen-axis displacement.
      x += i * f;
      y += j * f;
      z += k * f;
    }
    previousX = dx;
    previousY = dy;
  }

  Rotation stepTarget() {
    Rotation target = FaceAlignment.nearest(origin);
    target.turn(signum(x) * PI / 2, signum(y) * PI / 2, 0);
    return target;
  }

  void drag(Rotation pose, double dx, double dy, long now) {
    if (mode == Mode.ARC || mode == Mode.COMBINED) {
      // Keep the unsnapped arc independent of event frequency.
      arc(rawArc, dx, dy);
      pose.copy(rawArc);
      if (mode == Mode.COMBINED) attract(pose);
      remember(now);
      return;
    }
    if (mode == Mode.STEP || mode == Mode.MECHANICAL) {
      if (!decided) horizontal = abs(dx) >= abs(dy);
      decided = true;
      double a = (horizontal ? dx : -dy) * gain / radius;
      if (mode == Mode.STEP) a = max(-PI / 2, min(PI / 2, a));
      else {
        a *= .82;
        a -= .18 * sin(4 * a);
      }
      x = horizontal ? 0 : a;
      y = horizontal ? a : 0;
      pose.copy(origin);
      pose.turn(x, y, 0);
      remember(now);
      return;
    }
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
    if (mode == Mode.MAGNET) attract(pose);
    remember(now);
  }

  private void attract(Rotation pose) {
    if (magnet == 0) return;
    Rotation q = FaceAlignment.nearest(pose);
    double range = .025 + magnet * .0005;
    double t = max(0, 1 - (1 - FaceAlignment.dot(pose, q)) / range);
    double pull = magnet * .009 * t * t;
    pose.w += pull * (q.w - pose.w);
    pose.x += pull * (q.x - pose.x);
    pose.y += pull * (q.y - pose.y);
    pose.z += pull * (q.z - pose.z);
    double norm = sqrt(FaceAlignment.dot(pose, pose));
    pose.w /= norm;
    pose.x /= norm;
    pose.y /= norm;
    pose.z /= norm;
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
    double threshold = mode.magnetic() ? .06 + .000096 * magnet * magnet : .3;
    return wx * wx + wy * wy + wz * wz < threshold * threshold;
  }

  void release(long now, int power, int brake, boolean snap) {
    stop();
    if (mode == Mode.STEP) return;
    if (mode == Mode.MECHANICAL) power /= 2;
    if (count < 2 || power <= 0) return;
    int i = (count - 1) % samples.length;
    if (now - stamps[i] > 100) return;
    for (int k = 2; k <= min(count, samples.length); k++) {
      int j = (count - k) % samples.length;
      if (now - stamps[j] > 120) break;
      // A curving arc can reverse within 120 ms. Prefer its most recent tangent.
      if ((mode == Mode.ARC || mode == Mode.COMBINED)
          && now - stamps[i] >= 40 && now - stamps[j] > 65) break;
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
