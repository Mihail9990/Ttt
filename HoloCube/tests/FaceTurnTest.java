package ru.holocube;

import java.util.Random;

class FaceTurnTest {
  static void check(Rotation r) {
    for (float[] v : r.axes())
      for (float a : v)
        if (!Float.isFinite(a) || Math.abs(a - Math.round(a)) > 1e-5)
          throw new AssertionError("tilt " + a);
  }

  public static void main(String[] args) {
    FaceTurn f = new FaceTurn();
    Rotation r = new Rotation();
    Random random = new Random(75);
    for (int i = 0; i < 20000; i++) {
      boolean horizontal = random.nextBoolean();
      int s = random.nextBoolean() ? 1 : -1;
      float dx = horizontal ? s * 10 : 2, dy = horizontal ? 2 : s * 10;
      f.begin(r, dx, dy);
      f.drag(r, dx, dy, .01f);
      if (f.target(false) != 0) throw new AssertionError();
      f.drag(r, dx * 10, dy * 10, .01f);
      if (f.target(false) != (horizontal ? s : -s) || f.target(true) != 0)
        throw new AssertionError();
      double goal = f.target(i % 5 == 0);
      f.settle(r, goal, .75);
      f.settle(r, goal, 1);
      check(r);
    }
    System.out.println("20,000 axis-locked turns passed");
  }
}
