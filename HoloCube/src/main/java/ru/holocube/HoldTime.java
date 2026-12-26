package ru.holocube;

final class HoldTime {
  static final String APP = "appHold", STAND = "standHold";

  static int millis(int tenths) {
    return 100 * Math.max(1, Math.min(10, tenths));
  }

  static String label(String key, int value) {
    String name = key.equals(STAND) ? "Удержание стойки" : "Удержание приложения";
    return name + "   " + (value / 10) + "," + (value % 10) + " с";
  }

  static boolean onBase(float x, float y, float radius) {
    if (radius <= 0 || Math.abs(x) > radius) return false;
    // The visible cylinder is an ellipse plus an 8% thick front rim.
    float dy = y < 0 ? y : Math.max(0, y - radius * .08f);
    return x * x + 25 * dy * dy <= radius * radius;
  }
}
