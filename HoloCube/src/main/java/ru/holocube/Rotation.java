package ru.holocube;

// Unit quaternion. Incremental rotations use screen axes.
class Rotation {
  double w = 1, x, y, z;

  void copy(Rotation other) {
    w = other.w;
    x = other.x;
    y = other.y;
    z = other.z;
  }

  void turn(double a, double b, double c) {
    double angle = Math.sqrt(a * a + b * b + c * c);
    if (angle == 0) return;
    double k = Math.sin(angle / 2) / angle, q = Math.cos(angle / 2);
    a *= k;
    b *= k;
    c *= k;
    double W = q * w - a * x - b * y - c * z,
        X = q * x + a * w + b * z - c * y,
        Y = q * y + b * w + c * x - a * z,
        Z = q * z + c * w + a * y - b * x;
    double d = Math.sqrt(W * W + X * X + Y * Y + Z * Z);
    w = W / d;
    x = X / d;
    y = Y / d;
    z = Z / d;
  }

  float[][] axes() {
    return new float[][] {
      {
        (float) (1 - 2 * (y * y + z * z)),
        (float) (2 * (x * y + w * z)),
        (float) (2 * (x * z - w * y))
      },
      {
        (float) (2 * (x * y - w * z)),
        (float) (1 - 2 * (x * x + z * z)),
        (float) (2 * (y * z + w * x))
      },
      {
        (float) (2 * (x * z + w * y)),
        (float) (2 * (y * z - w * x)),
        (float) (1 - 2 * (x * x + y * y))
      }
    };
  }
}
