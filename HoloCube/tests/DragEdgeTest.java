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
    DragEdge edgeTest = new DragEdge();
    Rotation pose = new Rotation();
    edgeTest.outer = 100;
    edgeTest.ux = 1;
    edgeTest.reach = 135;
    for (int frame = 0; frame < 600; frame++) edgeTest.advance(pose, 16);
    check(Math.abs(pose.w - Math.sqrt(.5)) < .0001);
    edgeTest.reach = 113;
    check(!edgeTest.advance(pose, 16));
    edgeTest.reach = 124;
    check(!edgeTest.advance(pose, 16));
    edgeTest.reach = 125;
    check(edgeTest.advance(pose, 16));
    for (int frame = 0; frame < 600; frame++) edgeTest.advance(pose, 16);
    check(Math.abs(pose.w) < .0001);
    edgeTest.reach = 137;
    check(edgeTest.advance(pose, 16));
    for (int frame = 0; frame < 100; frame++) edgeTest.advance(pose, 16);
    check(Math.abs(pose.w + Math.sqrt(.5)) < .0001);
    edgeTest.enabled = false;
    edgeTest.reach = 200;
    check(!edgeTest.advance(pose, 16));
    // A brief excursion between frames must latch the turn even if the
    // next input already returns to the cube before the first draw.
    DragEdge quick = new DragEdge();
    Rotation quickPose = new Rotation();
    float[] face = {-100, -100, 100, -100, 100, 100, -100, 100};
    for (int dp = 0; dp <= 80; dp++) {
      for (float density : new float[] {1, 1.5f, 3}) {
        for (int dir : new int[] {-2, -1, 1, 2}) {
          DragEdge edge = new DragEdge();
          edge.reactionDistance = dp * density;
          for (float delta : new float[] {-.1f, 0, .1f}) {
            float reach = 100 + edge.reactionDistance + delta;
            float x = Math.abs(dir) == 1 ? dir * reach : 0;
            edge.begin(0, 0, x, dir / 2 * reach);
            edge.include(face);
            check(edge.direction() == (delta > 0 ? dir : 0));
          }
        }
      }
    }
    quick.begin(0, 0, 101, 0);
    quick.include(face);
    check(quick.advance(quickPose, 0) && quick.active == 1);
    quick.begin(0, 0, 85, 0);
    quick.include(face);
    check(quick.advance(quickPose, quick.duration));
    check(quick.active == 0 && Math.abs(quickPose.w - Math.sqrt(.5)) < .0001);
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
