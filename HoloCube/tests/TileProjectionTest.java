package ru.holocube;

class TileProjectionTest {
  static void check(boolean ok) {
    if (!ok) throw new AssertionError();
  }

  public static void main(String[] args) {
    Rotation r = new Rotation();
    float[] base = new float[8], front = new float[8], neighbor = new float[8];
    for (int n = 2; n <= 7; n++) {
      for (int pitch = 0; pitch < 4; pitch++)
        for (int yaw = 0; yaw < 4; yaw++) {
          Rotation aligned = new Rotation();
          aligned.turn(pitch * Math.PI / 2, 0, 0);
          aligned.turn(0, yaw * Math.PI / 2, 0);
          float[][] view = aligned.axes();
          int[] sides = new int[4];
          for (int f = 0; f < 6; f++)
            for (int i = 0; i < n * n; i++) {
              if (!TileProjection.rim(view, f, i, n)) continue;
              int sign = f % 2 == 0 ? 1 : -1;
              float[] normal = view[f / 2];
              check(Math.abs(normal[2]) < .00001);
              int side =
                  Math.abs(normal[0]) > .5
                      ? (normal[0] * sign > 0 ? 0 : 1)
                      : (normal[1] * sign > 0 ? 2 : 3);
              sides[side]++;
              int id = TileProjection.index(f, i, n);
              TileProjection.project(base, view, id, n, 0, 0, 120, 0);
              TileProjection.project(front, view, id, n, 0, 0, 120, .13f);
              for (int j = 0; j < 8; j += 2) {
                float outward =
                    (front[j] - base[j]) * normal[0] + (front[j + 1] - base[j + 1]) * normal[1];
                check(sign * outward > 0);
              }
            }
          for (int side : sides) check(side == n);
        }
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
