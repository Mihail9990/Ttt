package ru.holocube;

import java.util.Arrays;

public class MistTest {
  public static void main(String[] args) {
    Mist mist = new Mist();
    Rotation pose = new Rotation();
    DragEdge hull = new DragEdge();
    hull.project(pose.axes(), 200, 240, 100, .06f);
    mist.advance(pose, .02f, 25, true);
    mist.render(hull, 200, 480, 130, 100, 0x4deaff, 20, 30, 20);
    int[] still = mist.pixels.clone();
    assert Arrays.stream(still).anyMatch(c -> (c >>> 24) > 15);
    mist.advance(pose, .05f, 0, true);
    mist.render(hull, 200, 480, 130, 100, 0x4deaff, 20, 30, 20);
    assert Arrays.equals(still, mist.pixels);
    mist.advance(pose, .05f, 25, true);
    mist.render(hull, 200, 480, 130, 100, 0x4deaff, 20, 30, 20);
    assert !Arrays.equals(still, mist.pixels);
    for (int n = 0; n < 360; n++) {
      pose.turn(.017, .04, -.011);
      hull.project(pose.axes(), 200, 240, 100, .06f);
      mist.advance(pose, .02f, 60, true);
      mist.render(hull, 200, 480, n % 2 == 0 ? 30 : 300, 100, 0xffc36b, 100, 100, n % 101);
      for (int i = 0; i < Mist.W; i++) {
        float x = 200 + mist.half * (2f * i / (Mist.W - 1) - 1);
        float top = hull.bottomAt(x);
        for (int j = 0; j < Mist.H; j++) {
          int alpha = mist.pixels[j * Mist.W + i] >>> 24;
          float y = 480 - mist.height * (1 - j / (Mist.H - 1f));
          if (i == 0 || i == Mist.W - 1 || y <= top || y >= 480) assert alpha == 0;
          assert alpha <= 235;
        }
      }
    }
    assert Math.abs(mist.twist) > .1;
    mist.advance(pose, .02f, 25, false);
    assert mist.twist == 0;
    mist.render(hull, 200, 480, 130, 100, 0x4deaff, 0, 30, 20);
    assert Arrays.stream(mist.pixels).allMatch(c -> (c >>> 24) == 0);
    System.out.println("Mist: animation, pause, rotation, fade and bounds in 360 poses passed");
  }
}
