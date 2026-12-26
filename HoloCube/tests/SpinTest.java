package ru.holocube;

class SpinTest {
  static void check(boolean ok) {
    if (!ok) throw new AssertionError();
  }

  static double fling(int power, int brake, int step) {
    Spin s = new Spin();
    Rotation r = new Rotation();
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 125, 13, 50);
    s.drag(r, 250, 30, 100);
    check(r.x == 0 && r.z == 0);
    s.release(100, power, brake);
    double angle = 0, last = 0;
    for (int t = 100 + step; t < 30000 && s.active(); t += step) {
      double before = 2 * Math.atan2(r.y, r.w);
      s.advance(r, t);
      double delta = 2 * Math.atan2(r.y, r.w) - before;
      delta = Math.atan2(Math.sin(delta), Math.cos(delta));
      check(delta >= 0 && (last == 0 || delta <= last + 1e-9));
      angle += delta;
      last = delta;
    }
    check(!s.active());
    return angle;
  }

  public static void main(String[] args) {
    double turn = fling(80, 35, 16);
    check(turn > Math.PI * 4 && Math.abs(turn - fling(80, 35, 33)) < .002);
    check(fling(0, 35, 16) == 0 && fling(80, 80, 16) < turn && fling(30, 35, 16) < turn);
    Rotation r = new Rotation();
    Spin s = new Spin();
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 22, 120, 100);
    check(r.y == 0 && r.z == 0);
    r = new Rotation();
    s.begin(r, 0, 0, 100, 1, 0);
    s.drag(r, 75, 65, 100);
    check(r.x < 0 && r.y > 0 && r.z == 0);
    s.release(100, 80, 35);
    check(s.active());
    s.advance(r, 150);
    s.stop();
    double w = r.w;
    s.advance(r, 500);
    check(r.w == w);
    r = new Rotation();
    s.begin(r, 110, 0, 100, 1, 0);
    s.drag(r, -3, 30, 10);
    s.drag(r, -110, 110, 90);
    check(Math.abs(r.z - Math.sqrt(.5)) < 1e-6 && r.x == 0 && r.y == 0);
    System.out.println(
        "Spin passed. Fast fling revolutions after release: " + turn / (2 * Math.PI));
  }
}
