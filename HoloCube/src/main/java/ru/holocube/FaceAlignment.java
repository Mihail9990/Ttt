package ru.holocube;

import static java.lang.Math.*;

/** Six possible front faces, each with four upright orientations. */
final class FaceAlignment {
  private static final Rotation[] POSES = new Rotation[24];

  static {
    for (int face = 0; face < 6; face++) {
      for (int roll = 0; roll < 4; roll++) {
        Rotation q = new Rotation();
        switch (face) {
          case 0:
            q.turn(0, -PI / 2, 0);
            break;
          case 1:
            q.turn(0, PI / 2, 0);
            break;
          case 2:
            q.turn(PI / 2, 0, 0);
            break;
          case 3:
            q.turn(-PI / 2, 0, 0);
            break;
          case 5:
            q.turn(0, PI, 0);
            break;
        }
        q.turn(0, 0, roll * PI / 2);
        POSES[4 * face + roll] = q;
      }
    }
  }

  static double dot(Rotation a, Rotation b) {
    return a.w * b.w + a.x * b.x + a.y * b.y + a.z * b.z;
  }

  static Rotation nearest(Rotation current) {
    return facing(current, -1);
  }

  // Constrain the normal to the touched face, keeping the closest quarter-turn roll.
  static Rotation facing(Rotation current, int selected) {
    float[][] axes = current.axes();
    double bestFront = -1, bestDot = -1;
    Rotation result = new Rotation();
    for (int face = 0; face < 6; face++) {
      if (selected >= 0 && selected != face) continue;
      double front = axes[face / 2][2] * (face % 2 == 0 ? 1 : -1);
      if (front < bestFront) continue;
      for (int roll = 0; roll < 4; roll++) {
        Rotation q = POSES[4 * face + roll];
        double d = dot(current, q);
        if (front > bestFront || abs(d) > bestDot) {
          bestFront = front;
          bestDot = abs(d);
          // q and -q are the same pose. Pick the short arc.
          double sign = d < 0 ? -1 : 1;
          result.w = sign * q.w;
          result.x = sign * q.x;
          result.y = sign * q.y;
          result.z = sign * q.z;
        }
      }
    }
    return result;
  }

  private final Rotation start = new Rotation();
  private final Rotation end;
  private final long since;
  private final double duration, easing, angle;

  private final boolean magnetic;

  FaceAlignment(Rotation pose, long now, int speed, int smooth) {
    this(pose, now, speed, smooth, null, false);
  }

  FaceAlignment(Rotation pose, long now, int speed, int smooth, Rotation target, boolean magnetic) {
    this.magnetic = magnetic;
    start.copy(pose);
    double len = sqrt(dot(start, start));
    start.w /= len;
    start.x /= len;
    start.y /= len;
    start.z /= len;
    end = target == null ? nearest(start) : target;
    if (dot(start, end) < 0) {
      end.w = -end.w;
      end.x = -end.x;
      end.y = -end.y;
      end.z = -end.z;
    }
    angle = acos(min(1, dot(start, end)));
    since = now;
    duration = 300 * pow(2, (50 - speed) / 40.0);
    easing = 1 + smooth * .02;
  }

  boolean advance(Rotation pose, long now) {
    double t = max(0, (now - since) / duration);
    if (t >= 1 || angle < 1e-6) {
      pose.copy(end);
      return true;
    }
    double u = 1 - pow(1 - t, easing);
    if (magnetic) u = 1 - pow(1 - t, easing + 1) * cos(PI * t);
    double a = sin((1 - u) * angle) / sin(angle), b = sin(u * angle) / sin(angle);
    pose.w = start.w * a + end.w * b;
    pose.x = start.x * a + end.x * b;
    pose.y = start.y * a + end.y * b;
    pose.z = start.z * a + end.z * b;
    return false;
  }
}
