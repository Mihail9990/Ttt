package ru.holocube;

// A slot belongs to a physical face, independent of camera or visible-face order.
final class TileProjection {
  static final float[] UNIT = {-1, -1, 1, -1, 1, 1, -1, 1};

  static int index(int face, int local, int grid) {
    return face * grid * grid + local;
  }

  static void project(float[] q, float[][] axes, int slot, int n, float X, float Y, float S) {
    project(q, axes, slot, n, X, Y, S, 0);
  }

  static float project(
      float[] q, float[][] axes, int slot, int n, float X, float Y, float S, float elevation) {
    int face = slot / (n * n), i = slot % (n * n), axis = face / 2, sg = (face % 2 == 0 ? 1 : -1);
    float[] normal = axes[axis], u = axes[(axis + 1) % 3], v = axes[(axis + 2) % 3];
    float height = sg * (1 + 2 * elevation / n);
    float depth = 0;
    for (int j = 0; j < 8; j += 2) {
      float a = (2 * (i % n) + 1 + UNIT[j]) / n - 1, b = (2 * (i / n) + 1 + UNIT[j + 1]) / n - 1;
      float z = height * normal[2] + a * u[2] + b * v[2];
      depth += z;
      float m = S / (1 - z / 8);
      q[j] = X + m * (height * normal[0] + a * u[0] + b * v[0]);
      q[j + 1] = Y + m * (height * normal[1] + a * u[1] + b * v[1]);
    }
    return depth / 4;
  }
}
