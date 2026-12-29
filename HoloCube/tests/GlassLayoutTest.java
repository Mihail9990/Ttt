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
            if (style == 3) {
              assert g.rows == (count + 1) / 2;
              assert g.x[6] >= g.cx && g.y[6] > g.y[0];
              for (int i = 0; i < count; i++)
                for (int side : new int[]{-1,1}) {
                  float dx = side * .47f * g.w[i];
                  float u = side * signum(g.x[i] - g.cx) * .94f;
                  for (int edge : new int[]{-1,1}) {
                    float y = g.y[i] + g.plateEdge(i,u,edge);
                    assert g.hit(g.x[i]+dx, y-edge*.01f*g.h[i]) == i;
                    assert g.hit(g.x[i]+dx, y+edge*.01f*g.h[i]) == -1;
                  }
                }
            }
            if (style == 2) assert g.hit(g.cx, g.cy) == -1;
            assert g.hit(0, 0) == -1;
            for (int frame = 0; frame < 140; frame++) {
              if (style != 3) g.move(frame < 80 ? .131f : -.12f, .016f);
              for (int i = 0; i < count; i++) {
                assert g.x[i] >= 0 && g.x[i] <= size[0] && g.y[i] > 0 && g.y[i] < size[1];
                assert g.hit(g.x[i], g.y[i]) == i : style + " " + i + " " + g.offset;
                if (style == GlassLayout.ARC) {
                  // Sample both sides of each projected cell during a swipe, including wrap.
                  for (int sign : new int[]{-1, 1}) {
                    float u = g.angle[i] + sign * .94f * g.w[i] / g.width;
                    if (u > 1) u -= 2;
                    if (u < -1) u += 2;
                    float x = g.cx + g.width * .5f * GlassLayout.arcPosition(u);
                    float y = g.y[i] - g.bend(g.x[i]) + g.bend(x);
                    assert g.hit(x, y) == i : "projected edge " + i;
                  }
                }
                checks++;
              }
            }
            for (int i = 0; i < 200; i++) g.settle(.016f, .65f);
            assert !g.moving && g.offset == round(g.offset);
          }
    for (int style = 1; style <= 3; style++)
      for (int n = 7; n <= 11; n++)
        for (float x : new float[] {27, 150, 180, 210, 333})
          for (float y : new float[] {30, 390, 690}) {
            GlassLayout g = new GlassLayout(style, n, 360, 720, 95, x, y, 23, 1, false);
            if (style == GlassLayout.WHEEL) {
              if (y == 390 && abs(x - 180) <= 30) assert g.cx == x && g.cy == y;
              assert g.cy - g.radius >= 31 && g.bottom <= 715;
            } else if (style == GlassLayout.PLATES) {
              assert g.hit(g.cx,g.cy) == -1;
              assert g.x[1] < g.cx && g.x[5] > g.cx;
              assert g.y[1] == g.cy && g.y[5] == g.cy;
              assert g.y[0] < g.cy && g.y[2] < g.cy;
              assert g.y[3] > g.cy && g.y[4] > g.cy;
              assert g.bottom <= 720 && g.cy - g.rowHeight*1.5f >= 32;
              float lower = (1.5f + (g.rows - 3) * .65f) * g.rowHeight;
              if (y == 390 && y + lower <= 714) assert g.cy == y;
              if (y + lower > 714) assert abs(g.bottom - 714) < .01f;
            } else if (y == 30) assert g.cy - g.rows * g.rowHeight / 2 > y + 23;
            else assert g.bottom <= y - 23 - 5;
            for (int i = 0; i < n; i++) {
              assert g.x[i] > 0 && g.x[i] < 360 && g.y[i] > 0 && g.y[i] < 720;
              assert g.hit(g.x[i], g.y[i]) == i;
            }
          }
    // Extra actions sit below the six primary commands.
    GlassLayout plates = new GlassLayout(GlassLayout.PLATES, 8, 360, 740, 95,
        116, 303, 32, 1, false, 3, 180, 367, 520);
    assert plates.cy == 303 && plates.bottom < 740;
    assert plates.x[7] < plates.cx && plates.x[6] > plates.cx;
    assert plates.y[7] == plates.y[6];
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
