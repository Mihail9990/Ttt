package ru.holocube;

import static java.lang.Math.*;

class RotationModeTest {
  static void check(boolean value) {
    if (!value) throw new AssertionError();
  }

  static void same(Rotation a, Rotation b) {
    check(abs(abs(FaceAlignment.dot(a, b)) - 1) < 1e-7);
  }

  public static void main(String[] args) {
    Spin s = new Spin();
    Rotation r = new Rotation();
    s.mode = Spin.Mode.STEP;
    for (int axis : new int[] {-1, 1}) {
      for (int i = 0; i < 8; i++) {
        Rotation expected = new Rotation();
        expected.copy(r);
        boolean horizontal = i % 2 == 0;
        expected.turn(horizontal ? 0 : -axis * PI / 2, horizontal ? axis * PI / 2 : 0, 0);
        s.begin(r, 0, 0, 100, 1, 0);
        s.drag(r, horizontal ? axis * 15 : 1, horizontal ? 1 : axis * 15, 10);
        s.drag(r, axis * 800, axis * 800, 30);
        s.release(30, 150, 0);
        check(!s.active());
        same(s.stepTarget(), expected);
        same(r, expected);
      }
    }
    r = new Rotation();
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 12, 0, 100);
    FaceAlignment step = new FaceAlignment(r, 100, 50, 60, s.stepTarget(), false);
    check(step.advance(r, 500));
    check(abs(r.y - sqrt(.5)) < 1e-7);

    for (Spin.Mode mode : new Spin.Mode[] {Spin.Mode.ARC, Spin.Mode.COMBINED}) {
      s.mode = mode;
      r = new Rotation();
      s.begin(r, 0, 0, 100, 1, 0);
      s.drag(r, 70, 0, 30);
      check(r.y > 0 && r.z == 0);
      s.drag(r, 70, 70, 60);
      check(r.z > 0 && r.x < 0);
      s.drag(r, 70, 0, 90);
      s.drag(r, 0, 0, 120);
      same(r, new Rotation());
      s.release(120, 80, 35, mode.locks());
      check(s.active());
      check(mode.locks() == (mode == Spin.Mode.COMBINED));
    }
    s.mode = Spin.Mode.MAGNET;
    r = new Rotation();
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 30, 0, 500);
    check(r.y > 0 && r.y < sin(.15));
    FaceAlignment magnet = new FaceAlignment(r, 500, 50, 60, null, true);
    check(!magnet.advance(r, 690) && r.y < 0);
    check(magnet.advance(r, 800));
    same(r, new Rotation());
    s.mode = Spin.Mode.MECHANICAL;
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 15, 12, 10);
    check(r.x == 0 && r.y > 0 && r.y < .05);
    s.drag(r, 180, 250, 80);
    check(r.x == 0 && r.y > .6);
    System.out.println("Rotation modes passed");
  }
}
