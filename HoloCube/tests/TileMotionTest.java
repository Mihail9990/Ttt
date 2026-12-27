package ru.holocube;

class TileMotionTest {
  static void check(boolean ok) {
    if (!ok) throw new AssertionError();
  }

  public static void main(String[] args) {
    float[] reverse = {1, 1, 1, -1, -1, -1, -1, 1};
    for (int i = 0; i < 8; i += 2) check(TileMotion.corner(reverse, i) == (12 - i) % 8);
    check(TileMotion.DEFAULT_CAPTURE == 70);
    check(TileMotion.captureScale(69) == TileMotion.captureScale(70));
    for (int percent = 70; percent <= 100; percent++) {
      float scale = TileMotion.captureScale(percent);
      check(Math.abs(100 / (scale * scale) - percent) < .0001);
    }
    TileMotion m = new TileMotion();
    m.update(220, .5f, false);
    check(m.lift == .5f && m.travel == 0);
    m.update(160, 1, false);
    check(m.lift == 1 && m.travel == 0);
    m.update(175, 1, true);
    check(m.travel == .5f);
    m.update(175, 1, true);
    check(m.travel == 1);
    m.update(450, 0, false);
    check(m.lift == 0 && m.travel == 0);
    check(TileMotion.wave(10, 10) == .5f && TileMotion.wave(20, 10) == 0);
    check(TileMotion.wave(12, 10) > TileMotion.wave(14, 10));
    check(TileMotion.landing(0) == 0 && TileMotion.landing(1) == 1);
  }
}
