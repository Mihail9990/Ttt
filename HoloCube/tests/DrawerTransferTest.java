package ru.holocube;

import java.util.Arrays;
import static java.lang.Math.*;

class DrawerTransferTest {
  static int paths, frames;

  static void check(boolean value) {
    if (!value) throw new AssertionError("path " + paths + ", frame " + frames);
  }

  static void path(float[] dest, float width, float height) {
    float[] start = new float[8], q = new float[8];
    for (int i = 0; i < 8; i += 2) {
      start[i] = width / 2 + 34 * TileProjection.UNIT[i];
      start[i+1] = height / 3 + 34 * TileProjection.UNIT[i+1];
    }
    float previous = 0;
    for (int frame = 0; frame <= 40; frame++) {
      float p = frame / 40f, seat = TileMotion.drawerSeat(p), exit = TileMotion.drawerExit(p);
      check(exit >= previous && exit <= 1 && (exit == 0 || seat == 1));
      previous = exit;
      TileMotion.drawerQuad(q, start, dest, seat);
      for (int i = 0; i < 8; i += 2) {
        int j = (i+2)%8, k = (i+4)%8;
        check((q[j]-q[i])*(q[k+1]-q[i+1]) - (q[j+1]-q[i+1])*(q[k]-q[i]) > 0);
        if (frame == 0) check(q[i] == start[i] && q[i+1] == start[i+1]);
        if (seat == 1) {
          int to = TileMotion.corner(dest, i);
          check(abs(q[i]-dest[to]) < .001 && abs(q[i+1]-dest[to+1]) < .001);
        }
      }
      frames++;
    }
    check(previous == 1);
    paths++;
  }

  static void panel() {
    DockLayout d = new DockLayout();
    for (int rows = 1; rows <= 4; rows++)
      for (int height : new int[] {430, 568, 900})
        for (int width : new int[] {320, 410})
          for (int icon : new int[] {15, 24, 29}) {
            d.layout(width, height, 1, rows, icon);
            check(d.count == 5 * rows && d.hit(100, d.top - 3) < 0);
            check(d.hit(-1, d.top) < 0 && d.hit(width, d.bottom) < 0);
            for (int i = 0; i < d.count; i++) {
              float[] q = new float[8];
              for (int j = 0; j < 8; j += 2) {
                q[j] = d.x(i) + d.radius * TileProjection.UNIT[j];
                q[j+1] = d.y(i) + d.radius * TileProjection.UNIT[j+1];
                check(d.hit(q[j], q[j+1]) == i);
              }
              check(d.hit(d.x(i), d.y(i)) == i);
              path(q, width, height);
            }
            for (float lift : new float[] {1.94f, 2.26f, 2.69f}) {
              float size = width * .32f, base = width * .52f;
              float fit = d.fit(size, base, lift);
              check(d.maxBase(base * fit) + base * fit * .3f < d.top);
              check(d.maxBase(base * fit) >= size * fit * (lift + 1.84f) + 10.99f);
            }
          }
  }

  static void cube() {
    for (int n = 2; n <= 7; n++)
      for (int face = 0; face < 6; face++)
        for (int roll = 0; roll < 4; roll++) {
          Rotation view = new Rotation();
          if (face < 2) view.turn(0, face == 0 ? -PI/2 : PI/2, 0);
          else if (face < 4) view.turn(face == 2 ? PI/2 : -PI/2, 0, 0);
          else if (face == 5) view.turn(0, PI, 0);
          view.turn(0, 0, roll * PI/2);
          for (float depth : new float[] {0, .13f, .22f}) {
            float[][] axes = view.axes();
            float[] q = new float[8];
            for (int i = 0; i < n*n; i++) {
              int slot = TileProjection.index(face, i, n);
              check(TileProjection.project(q, axes, slot, n, 180, 280, 100, depth) >= .99f);
              path(q, 360, 680);
              Integer[] near = new Integer[4];
              float[] distances = new float[4], sorted = new float[n*n];
              for (int j = 0; j < n*n; j++) {
                sorted[j] = j == i ? Float.POSITIVE_INFINITY :
                    (float) hypot(j%n-i%n, j/n-i/n);
                if (j != i) TileMotion.consider(near, distances, j, sorted[j]);
              }
              Arrays.sort(sorted);
              for (int j = 0; j < 4; j++) {
                if (j == n*n-1) check(near[j] == null);
                else check(near[j] != i && distances[j] == sorted[j]);
              }
            }
          }
        }
  }

  static void angled() {
    Rotation pose = new Rotation();
    float[] q = new float[8];
    for (int k = 0; k < 24; k++) {
      pose.turn(.25, .32, -.12);
      float[][] axes = pose.axes();
      for (int n = 2; n <= 7; n++)
        for (int face = 0; face < 6; face++) {
          float nz = axes[face / 2][2] * (face % 2 == 0 ? 1 : -1);
          if (nz <= (1 + .44f/n) / 8 + .0001f) continue;
          for (int i = 0; i < n*n; i++) {
            TileProjection.project(q, axes, TileProjection.index(face, i, n), n, 180, 280, 96, .22f);
            path(q, 360, 640);
          }
        }
    }
  }

  static void magnet() {
    for (Spin.Mode mode : new Spin.Mode[] {Spin.Mode.COMBINED, Spin.Mode.MAGNET}) {
      double previous = 1;
      for (int strength = 0; strength <= 100; strength++) {
        Spin spin = new Spin();
        spin.mode = mode;
        spin.magnet = strength;
        Rotation pose = new Rotation();
        spin.begin(pose, 0, 0, 100, 1, 0);
        spin.drag(pose, 25, 0, 50);
        check(pose.y > 0 && pose.y < previous);
        previous = pose.y;
        spin.drag(pose, 25, 0, 55);
        check(abs(pose.y - previous) < 1e-10);
      }
    }
  }

  public static void main(String[] args) {
    for (int style : new int[] {0, 1}) {
      check(!TileMotion.preSwap(true, false, style));
      check(!TileMotion.preSwap(true, true, style));
      check(TileMotion.preSwap(false, false, style) == (style == 1));
      check(TileMotion.preSwap(false, true, style));
    }
    magnet();
    cube();
    angled();
    panel();
    System.out.println("Drawer transfers passed: " + paths + " paths, " + frames + " frames");
  }
}
