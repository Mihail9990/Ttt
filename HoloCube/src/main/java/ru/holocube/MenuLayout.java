package ru.holocube;

import static java.lang.Math.*;

final class MenuLayout {
  static final int CYLINDER = 0, WALL = 1, SPHERE = 2, GRID = 3, PAGE = 48;

  static int columns(int count) {
    return min(16, max(8, (count + 3) / 4));
  }

  static double angle(int index, int count, int cols) {
    int inRow = min(cols, count - index / cols * cols);
    return (index % cols - (inRow - 1) / 2.0) * 2 * PI / (inRow <= 4 ? 12 : cols);
  }

  static int pages(int count) {
    return max(1, (count + PAGE - 1) / PAGE);
  }

  // Equal area bands and the golden angle keep the polar caps usable.
  static void sphere(float[] out, int i, int count, double yaw, double pitch) {
    double y = (2 * i + 1.0) / count - 1;
    if (count <= 4) y = count <= 2 ? 0 : (i < 2 ? -.39 : .39);
    double radius = sqrt(1 - y * y);
    double a = (i - count / 2) * 2.399963229728653 + yaw;
    if (count <= 4) a = yaw + (count == 1 || count == 3 && i == 2 ? 0 : i % 2 == 0 ? -.48 : .48);
    double z = radius * cos(a);
    out[0] = (float) (radius * sin(a));
    out[1] = (float) (y * cos(pitch) + z * sin(pitch));
    out[2] = (float) (z * cos(pitch) - y * sin(pitch));
  }

  static float bend(float normalizedX) {
    return normalizedX * normalizedX;
  }
}
