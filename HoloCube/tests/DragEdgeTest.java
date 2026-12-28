package ru.holocube;

import java.util.Random;

class DragEdgeTest {
  static void check(boolean b) {
    if (!b) throw new AssertionError();
  }

  static void compare(float[] a, float[] b) {
    for (int i = 0; i < 8; i++) check(Math.abs(a[i] - b[i]) < .001);
  }

  static float[] square(float x, float y, float r) {
    return new float[]{x-r,y-r, x+r,y-r, x+r,y+r, x-r,y+r};
  }

  static void move(DragEdge edge, int dir, float along, float across, float radius) {
    float x = Math.abs(dir) == 1 ? dir * along : across;
    float y = Math.abs(dir) == 2 ? dir / 2 * along : across;
    edge.begin(0, 0, x, y, square(x, y, radius));
  }

  public static void main(String[] args) {
    DragEdge edge = new DragEdge();
    // The projected outline used by the rear ribbon must include both side walls.
    float[] outline = new float[48];
    for (int grid = 2; grid <= 7; grid++)
      for (float depth : new float[] {0, .13f, .3f}) {
        edge.project(new Rotation().axes(), 200, 300, 105, depth / grid);
        int count = edge.copyOutline(outline);
        float left = Float.MAX_VALUE, right = -Float.MAX_VALUE;
        for (int j = 0; j < count; j += 2) {
          left = Math.min(left, outline[j]);
          right = Math.max(right, outline[j]);
        }
        float extent = 120 * (1 + 2 * depth / grid);
        check(Math.abs(left - (200 - extent)) < .001f);
        check(Math.abs(right - (200 + extent)) < .001f);
      }
    float[] slot = square(0, 0, 50);
    for (int percent = 70; percent <= 100; percent++) {
      check(edge.holds(slot, square(percent-.1f, 0, 50), percent));
      check(!edge.holds(slot, square(percent, 0, 50), percent));
    }
    check(edge.holds(slot, square(95,0,50),100));
    check(!edge.holds(slot, square(95,0,50),95));
    for (int dir : new int[]{-2,-1,1,2}) {
      Rotation pose = new Rotation();
      edge.reset();
      edge.project(pose.axes(), 0, 0, 105, 0);
      move(edge, dir, 139.9f, 0, 20);
      check(!edge.advance(pose, 0));
      move(edge, dir, 141, 0, 20);
      check(edge.advance(pose, 0) && edge.active == dir);
      check(edge.advance(pose, edge.duration));
      for (int frame=0; frame<600; frame++) check(!edge.advance(pose,16));
      move(edge, dir, 141, 80, 20);
      check(!edge.advance(pose, 0));
      move(edge, dir, 152, 80, 20);
      check(!edge.advance(pose, 0));
      move(edge, dir, 153, 80, 20);
      check(edge.advance(pose, edge.duration));
      // Return just inside, then exit elsewhere, short of the previous stop.
      move(edge, dir, 139, -55, 20);
      check(!edge.advance(pose, 0));
      move(edge, dir, 140.5f, -55, 20);
      check(edge.advance(pose, 0) && edge.active == dir);
      move(edge, dir, 85, 0, 20);
      check(edge.advance(pose, edge.duration));
      check(Math.abs(pose.w + Math.sqrt(.5)) < .0001);
      edge.enabled = false;
      move(edge, dir, 205, 0, 20);
      check(!edge.advance(pose, 0));
      edge.enabled = true;
    }
    Rotation tilted = new Rotation();
    tilted.turn(0,0,Math.PI/4);
    edge.project(tilted.axes(),0,0,105,0);
    edge.begin(0,0,100,100,square(100,100,20));
    check(edge.direction()==0); // corner still inside the diamond
    edge.begin(0,0,106,106,square(106,106,20));
    check(edge.direction()!=0);
    edge.project(new Rotation().axes(),0,0,105,.1f);
    move(edge,1,146,0,20);
    check(edge.direction()==0); // protruding rim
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
          edge.reset();
          edge.project(r.axes(), 0, 0, 105, 0);
          float radius = 120f / n;
          move(edge, dir, 120 + radius + off - .01f, 0, radius);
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
