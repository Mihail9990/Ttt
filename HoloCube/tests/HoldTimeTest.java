package ru.holocube;

class HoldTimeTest {
  static void check(boolean condition) {
    if (!condition) throw new AssertionError();
  }

  public static void main(String[] args) {
    for (int i = 1; i <= 10; i++) check(HoldTime.millis(i) == 100 * i);
    check(HoldTime.millis(0) == 100 && HoldTime.millis(12) == 1000);
    check(HoldTime.label(HoldTime.APP, 10).endsWith("1,0 с"));
    check(HoldTime.label(HoldTime.STAND, 5).endsWith("0,5 с"));
    check(HoldTime.onBase(0, 0, 100) && HoldTime.onBase(0, 27, 100));
    check(!HoldTime.onBase(0, -21, 100) && !HoldTime.onBase(99, 20, 100));
    check(!HoldTime.onBase(101, 0, 100));
    System.out.println("All hold intervals and base hit tests passed");
  }
}
