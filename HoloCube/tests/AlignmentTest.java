package ru.holocube;

import java.util.*;

class AlignmentTest {
  static void check(boolean ok) {
    if (!ok) throw new AssertionError();
  }

  static void validate(Rotation before, Rotation target) {
    float[][] a = before.axes(), b = target.axes();
    float front = 0, chosen = -1;
    for (int i = 0; i < 3; i++) {
      front = Math.max(front, Math.abs(a[i][2]));
      if (Math.abs(b[i][2]) > .99) chosen = a[i][2] * b[i][2];
      for (float x : b[i]) check(Math.abs(x - Math.round(x)) < 1e-5);
    }
    check(Math.abs(front - chosen) < 1e-5);
    Rotation alternative = new Rotation();
    alternative.copy(target);
    double best = FaceAlignment.dot(before, target);
    for (int i = 0; i < 4; i++) {
      alternative.turn(0, 0, Math.PI / 2);
      check(Math.abs(FaceAlignment.dot(before, alternative)) < best + 1e-7);
    }
  }

  public static void main(String[] args) {
    Random rng = new Random(7);
    Rotation r = new Rotation();
    Set<String> all = new HashSet<>();
    for (int i = 0; i < 10000; i++) {
      r.turn(rng.nextGaussian(), rng.nextGaussian(), rng.nextGaussian());
      Rotation end = FaceAlignment.nearest(r);
      validate(r, end);
      for (int face = 0; face < 6; face++) {
        Rotation goal = FaceAlignment.facing(r, face);
        check(goal.axes()[face / 2][2] * (face % 2 == 0 ? 1 : -1) > .99999);
        double dot = FaceAlignment.dot(r, goal);
        check(dot >= 0);
        for (int j = 0; j < 4; j++) {
          goal.turn(0, 0, Math.PI / 2);
          check(Math.abs(FaceAlignment.dot(r, goal)) <= dot + 1e-7);
        }
      }
      String key = "";
      for (float[] row : end.axes()) for (float x : row) key += Math.round(x);
      all.add(key);
      FaceAlignment animation = new FaceAlignment(r, 0, 50, i % 101);
      Rotation frame = new Rotation();
      double last = 0;
      for (int ms = 0; ms <= 300; ms += 15) {
        check(animation.advance(frame, ms) == (ms == 300));
        check(Math.abs(FaceAlignment.dot(frame, frame) - 1) < 1e-8);
        double d = FaceAlignment.dot(frame, end);
        check(d + 1e-8 >= last);
        last = d;
      }
      check(last > .999999);
    }
    check(all.size() == 24);
    for (boolean snap : new boolean[] {true, false}) {
      Spin spin = new Spin();
      spin.begin(r, 0, 0, 100, 1, 0);
      spin.drag(r, 20, 4, 100);
      spin.release(100, 80, 35, snap);
      check(spin.active() != snap);
      spin.begin(r, 0, 0, 100, 1, 0);
      spin.drag(r, 200, 40, 100);
      spin.release(100, 80, 35, snap);
      check(spin.active());
      for (int ms = 116; ms < 10000 && !spin.slowing(); ms += 16) spin.advance(r, ms);
      check(spin.slowing());
      validate(r, FaceAlignment.nearest(r));
    }
    System.out.println("10,000 poses; 24 orientations; slow and fast release passed");
  }
}
