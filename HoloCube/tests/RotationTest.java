package ru.holocube;

import java.util.Random;

class RotationTest {
  static void check(double actual, double expected) {
    if (!Double.isFinite(actual) || Math.abs(actual - expected) > 1e-5)
      throw new AssertionError(actual + " != " + expected);
  }

  public static void main(String[] args) {
    Rotation r = new Rotation();
    r.turn(0, Math.PI / 2, 0);
    check(r.axes()[2][0], 1);
    r.turn(0, -Math.PI / 2, 0);
    check(r.axes()[2][2], 1);
    r.turn(0, 0, Math.PI);
    check(r.axes()[0][0], -1);
    r.turn(0, 0, Math.PI);
    check(r.axes()[0][0], 1);
    Random rng = new Random(37);
    for (int trial = 0; trial < 100000; trial++) {
      r.turn(rng.nextDouble() - .5, rng.nextDouble() - .5, rng.nextDouble() - .5);
      float[][] a = r.axes();
      int faces = 0;
      for (int i = 0; i < 3; i++) {
        if (Math.abs(a[i][2]) > .126) faces++;
        for (int j = 0; j < 3; j++) {
          double dot = 0;
          for (int k = 0; k < 3; k++) dot += a[i][k] * a[j][k];
          check(dot, i == j ? 1 : 0);
        }
      }
      if (faces < 1 || faces > 3) throw new AssertionError();
    }
    System.out.println("Rotation: 100000 orientation checks passed");
  }
}
