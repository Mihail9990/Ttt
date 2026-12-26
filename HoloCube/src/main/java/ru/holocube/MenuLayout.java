package ru.holocube;

final class MenuLayout {
  static final int COLS = 4, ROWS = 5;

  static int pages(int count, int rows) {
    return Math.max(1, (count + COLS * rows - 1) / (COLS * rows));
  }

  static int destination(int page, int count, float drag, float width, float velocity) {
    int step =
        Math.abs(velocity) > 650
            ? (velocity < 0 ? 1 : -1)
            : Math.abs(drag) > width * .20f ? (drag < 0 ? 1 : -1) : 0;
    return Math.max(0, Math.min(count - 1, page + step));
  }

  static String group(String id) {
    if (id.startsWith("com.google.") || id.startsWith("com.android.vending/")) return "Google";
    if (id.startsWith("com.samsung.") || id.startsWith("com.sec.android.")) return "Samsung";
    if (id.startsWith("com.microsoft.")) return "Microsoft";
    return null;
  }
}
