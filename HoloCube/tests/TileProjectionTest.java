package ru.holocube;

class TileProjectionTest {
  static void check(boolean ok) {
    if (!ok) throw new AssertionError();
  }

  public static void main(String[] args) {
    Rotation r = new Rotation();
    float[] base = new float[8], front = new float[8], neighbor = new float[8];
    for (int n = 2; n <= 7; n++) {
      for (int k = 0; k < 48; k++) {
        r.turn(.14, .23, -.05);
        float[][] axes = r.axes();
        for (int id = 0; id < 6 * n * n; id++) {
          int face = id / (n * n);
          float nz = axes[face / 2][2] * (face % 2 == 0 ? 1 : -1);
          float z = TileProjection.project(base, axes, id, n, 0, 0, 120, 0);
          for (float depth : new float[] {0, .13f, .22f}) {
            float raised = TileProjection.project(front, axes, id, n, 0, 0, 120, depth);
            check(Math.abs(raised - z - nz * 2 * depth / n) < 1e-5);
            for (int j = 0; j < 8; j++)
              check(Float.isFinite(front[j]) && (depth != 0 || front[j] == base[j]));
            if (id % n < n - 1) {
              TileProjection.project(neighbor, axes, id + 1, n, 0, 0, 120, depth);
              for (int j = 0; j < 2; j++) {
                check(front[2 + j] == neighbor[j]);
                check(front[4 + j] == neighbor[6 + j]);
              }
            }
          }
        }
      }
    }
    System.out.println("Raised faces, shared edges and zero depth passed for grids 2 through 7");
  }
}
