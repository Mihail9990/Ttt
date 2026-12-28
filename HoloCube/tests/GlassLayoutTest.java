package ru.holocube;

import static java.lang.Math.*;

public class GlassLayoutTest {
  public static void main(String[] args) {
    int checks = 0;
    for (int style = 1; style <= 3; style++)
      for (int count = 7; count <= 11; count++)
        for (int[] size : new int[][] {{320, 480}, {480, 818}, {1080, 2260}, {1536, 2048}})
          for (int scale : new int[] {75, 95, 100}) {
            GlassLayout g = new GlassLayout(style, count, size[0], size[1], scale);
            assert g.bottom < size[1] * .62;
            if (style == 1) assert g.rows == (count == 7 ? 1 : 2);
            if (style == 3) assert g.x[6] == g.cx && g.y[6] > g.y[0];
            if (style == 2) assert g.hit(g.cx, g.cy) == -1;
            assert g.hit(0, 0) == -1;
            for (int frame = 0; frame < 140; frame++) {
              if (style != 3) g.move(frame < 80 ? .131f : -.12f, .016f);
              for (int i = 0; i < count; i++) {
                assert g.x[i] >= 0 && g.x[i] <= size[0] && g.y[i] > 0 && g.y[i] < size[1];
                assert g.hit(g.x[i], g.y[i]) == i : style + " " + i + " " + g.offset;
                checks++;
              }
            }
            for (int i = 0; i < 200; i++) g.settle(.016f, .65f);
            assert !g.moving && g.offset == round(g.offset);
          }
    Spiral s = new Spiral();
    for (int frame = 0; frame < 100; frame++) {
      s.advance(.016f, frame % 2 == 0 ? 1 : -1);
      for (int k = 0; k <= 100; k++) {
        float z = k * .01f;
        assert abs(s.x(z, 1, 0, 1, 0) + s.x(z, -1, 0, 1, 0)) < .001;
        assert abs(s.x(z, 1, 1, 1, 1)) < .85;
      }
    }
    System.out.println("Glass: " + checks + " action centres, snap, exit and spiral passed");
  }
}
