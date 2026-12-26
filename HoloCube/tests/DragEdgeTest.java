package ru.holocube;

import java.util.Random;

class DragEdgeTest {
  static void check(boolean b) {
    if (!b) throw new AssertionError();
  }

  static void compare(float[] a, float[] b) {
    for (int i = 0; i < 8; i++) check(Math.abs(a[i] - b[i]) < .001);
  }

  public static void main(String[] args) {
    Random random = new Random(99);
    for (int n = 2; n <= 7; n++) {
      Rotation r = new Rotation();
      float[] q = new float[8];
      float[][] start = new float[6 * n * n][8];
      for (int f = 0; f < 6; f++)
        for (int i = 0; i < n * n; i++) {
          int id = TileProjection.index(f, i, n);
          check(id == f * n * n + i);
          TileProjection.project(start[id], r.axes(), id, n, 0, 0, 105);
        }
      for (int dir : new int[] {1, -1, 2, -2}) {
        int x = Math.abs(dir) == 1 ? dir : 0, y = dir / 2;
        for (int off : new int[] {-60, -10, -1, 0, 1}) {
          DragEdge edge = new DragEdge();
          float reach = 120f + off;
          edge.begin(0, 0, x * reach, y * reach);
          for (int i = 4 * n * n; i < 5 * n * n; i++) edge.include(start[i]);
          check(edge.direction() == (off > 0 ? dir : 0));
          for (int step = 0; step < 60; step++) edge.advance(r, 16);
          if (off == 1) {
            check(Math.abs(r.w - Math.sqrt(.5)) < .0001);
            float[][] basis = r.axes();
            check(basis[2][0] * x + basis[2][1] * y < -.999f);
            check(basis[0][2] * x + basis[1][2] * y > .999f);
          } else check(r.w == 1);
          r = new Rotation();
        }
      }
      for (int turn = 0; turn < 200; turn++) {
        double x = random.nextDouble() * 6 - 3,
            y = random.nextDouble() * 6 - 3,
            z = random.nextDouble() * 6 - 3;
        r.turn(x, y, z);
        r.turn(-x, -y, -z);
        float[][] axes = r.axes();
        for (int id = 0; id < start.length; id++) {
          TileProjection.project(q, axes, id, n, 0, 0, 105);
          compare(q, start[id]);
        }
      }
    }
    System.out.println("All grid sizes, 4 edge directions and 1200 rotation round trips passed");
  }
}
