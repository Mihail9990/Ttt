package ru.holocube;

import static java.lang.Math.*;

public class ArcLayoutTest {
  public static void main(String[] args) {
    int count = 0;
    for (int n = 2; n <= 7; n++)
      for (int row = 0; row < n; row++)
        for (int col = 0; col < n; col++)
          for (int commands = 7; commands <= 11; commands++)
            for (int size : new int[] {75, 95, 100})
              for (int base : new int[] {245, 330, 540, 660})
                for (float y : new float[] {138, base * .61f}) {
                  float r = min(100, base * .26f) / n;
                  float ax = 180 + (2 * col + 1 - n) * r;
                  float ay = y + (2 * row + 1 - n) * r;
                  GlassLayout g = new GlassLayout(1, commands, 360, 740, size, ax, ay, r, 1,
                      false, n, 180, y, base);
                  GlassLayout middle = new GlassLayout(1, commands, 360, 740, size,
                      180, ay, r, 1, false, n, 180, y, base);
                  assert g.cx == 180 && g.cy == middle.cy;
                  assert g.shiftY == middle.shiftY && g.cubeScale == middle.cubeScale;
                  assert g.down == (row == n - 1);
                  float side = g.cx + g.width * .499f;
                  float mid = g.cy + g.bend(side);
                  float edge = mid + g.rows * g.rowHeight * .5f;
                  assert g.hit(side, edge - g.edgeInset() * .5f) == -1;
                  assert g.hit(side, edge - g.edgeInset() * 1.1f) >= 0;
                  assert g.clockRoom > 0 && g.bottom <= base + .01f : g.bottom + " " + base;
                  float x = 180 + (ax - 180) * g.cubeScale;
                  float center = y + g.shiftY + (ay - y) * g.cubeScale;
                  float gap = abs(g.cy + g.bend(x) - center) - g.rows * g.rowHeight / 2;
                  assert gap >= r * g.cubeScale * 1.12f;
                  for (int i = 0; i < commands; i++) {
                    assert g.hit(g.x[i], g.y[i]) == i;
                    assert g.y[i] - g.h[i] / 2 >= 0 && g.y[i] + g.h[i] / 2 <= base + .01f;
                  }
                  count++;
                }
    System.out.println("Arc: " + count + " projected tile layouts passed");
  }
}
