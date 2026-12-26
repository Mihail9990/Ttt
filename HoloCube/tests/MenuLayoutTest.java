package ru.holocube;

import static ru.holocube.MenuLayout.*;

class MenuLayoutTest {
  static void check(boolean b) {
    if (!b) throw new AssertionError();
  }

  public static void main(String[] args) {
    check(pages(0, 5) == 1 && pages(20, 5) == 1 && pages(21, 5) == 2 && pages(21, 2) == 3);
    for (int n = 1; n <= 500; n++)
      for (int r = 1; r <= ROWS; r++) {
        int p = pages(n, r);
        check((p - 1) * r * COLS < n && n <= p * r * COLS);
        check(destination(0, p, 200, 480, 0) == 0 && destination(p - 1, p, -200, 480, 0) == p - 1);
      }
    check(
        destination(1, 3, 30, 480, 0) == 1
            && destination(1, 3, 230, 480, 0) == 0
            && destination(1, 3, -30, 480, -710) == 2);
    check("Samsung".equals(group("com.sec.android.app.camera/x")));
    check("Google".equals(group("com.android.vending/main")));
    check(group("com.microsoftfake.app/a") == null);
    System.out.println("Pages, gestures and publisher groups passed");
  }
}
