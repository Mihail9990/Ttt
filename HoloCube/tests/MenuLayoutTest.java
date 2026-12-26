package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.MenuLayout.*;

class MenuLayoutTest {
  static void check(boolean value) {
    if (!value) throw new AssertionError();
  }

  public static void main(String[] args) {
    float[] v = new float[3];
    for (int count = 1; count <= 500; count++) {
      int cols = columns(count);
      check((pages(count) - 1) * PAGE < count && count <= pages(count) * PAGE);
      for (int i = 0; i < count; i++) {
        double a = angle(i, count, cols);
        if (count <= 4) check(cos(a) > 0);
        if (i % cols != 0) check(a > angle(i - 1, count, cols));
        int n = min(PAGE, count - i / PAGE * PAGE);
        sphere(v, i % PAGE, n, 0, 0);
        if (n <= 4) check(v[2] > 0);
        double yaw = -atan2(v[0], v[2]), pitch = -asin(v[1]);
        sphere(v, i % PAGE, n, yaw, pitch);
        check(v[2] > .99999);
      }
    }
    check(bend(-1) == bend(1) && bend(0) == 0);
    System.out.println("Menu layouts passed for 1..500 apps");
  }
}
