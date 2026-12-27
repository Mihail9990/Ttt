package ru.holocube;

import static java.lang.Math.*;

public class WaterMotionTest {
  public static void main(String[] args) {
    int hits = 0;
    for (int[] screen :
        new int[][] {{480, 782}, {720, 1490}, {1080, 2180}, {1440, 2500}, {800, 985}}) {
      for (int count = 7; count <= 11; count++)
        for (int size : new int[] {75, 95, 100}) {
          WaterMotion m = new WaterMotion(screen[0], screen[1], size, count, 100);
          float ax = m.width * .88f, ay = m.height * .92f;
          m.frame(0, 0, -1, ax, ay, 0, 0, 3000);
          assert m.rx == 0 && m.shellX == ax && m.shellY == ay;
          m.frame(540, 0, -1, ax, ay, 0, 0, 3000);
          assert m.rx > m.radius * 1.15f;
          for (int ms = 1100; ms <= 8100; ms += 100) {
            m.frame(ms, 0, -1, ax, ay, 0, 0, 3000);
            assert m.hit(1, 1) == -1;
            for (int i = 0; i < count; i++) {
              assert m.hit(m.px[i], m.py[i]) == i;
              assert m.x[i] > m.pitch && m.x[i] < m.width - m.pitch;
              assert m.y[i] > m.pitch && m.y[i] < m.height - m.pitch;
              for (int j = 0; j < i; j++)
                assert hypot(m.x[i] - m.x[j], m.y[i] - m.y[j]) >= 2 * m.pitch;
              hits++;
            }
          }
          for (int selected = -1; selected < count; selected++) {
            for (int step = 1; step <= 100; step++) {
              m.frame(1700, step * .01f, selected, ax, ay, m.cx, m.cy, step * 4);
              assert m.hit(m.cx, m.cy) == -1;
              assert m.rx >= 0 && m.ry >= 0 && m.open >= 0 && m.open <= 1;
            }
            assert m.rx == 0 && m.icon == 0 && m.stage == 0;
            for (float r : m.size) assert r == 0;
          }
        }
    }
    System.out.println(
        "Water: " + hits + " bubble hits, no overlaps, 5 screens and all exits passed");
  }
}
