package ru.holocube;

// A drag is measured from one fixed starting pose, never from the previous event.
final class FaceTurn {
  private final Rotation origin = new Rotation();
  private boolean horizontal;
  private double amount;
  private static final double QUARTER = Math.PI / 2;

  void begin(Rotation pose, float dx, float dy) {
    origin.copy(pose);
    horizontal = Math.abs(dx) >= Math.abs(dy);
    amount = 0;
  }

  void drag(Rotation pose, float dx, float dy, float sensitivity) {
    amount = Math.max(-1, Math.min(1, (horizontal ? dx : -dy) * sensitivity / QUARTER));
    render(pose, amount);
  }

  double target(boolean cancel) {
    return cancel || Math.abs(amount) < .22 ? 0 : Math.signum(amount);
  }

  void settle(Rotation pose, double target, double progress) {
    render(pose, amount + (target - amount) * progress);
  }

  private void render(Rotation pose, double fraction) {
    pose.copy(origin);
    double theta = fraction * QUARTER;
    pose.turn(horizontal ? 0 : theta, horizontal ? theta : 0, 0);
  }
}
