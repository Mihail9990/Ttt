package ru.holocube;

import static java.lang.Math.*;

/** Two opposite strands. The phase advances upwards and follows signed cube motion. */
final class Spiral {
  float phase;

  void advance(float dt, float twist) {
    phase = (phase + dt * 3.2f + twist * .15f) % (float) (2 * PI);
  }

  float x(float z, int side, float strand, float curl, float twist) {
    double a = z * (5.65 + curl * 4.5) - phase + twist * z * 1.3;
    double spread = .11 + .59 * sin(z * 1.78);
    double ripple = sin(11 * z + strand * 2 - phase) * (.04 + .1 * curl);
    return (float)
        (side * spread * sin(a + strand * .21 + ripple) + strand * .09 * sin(z * 7 - phase));
  }
}
