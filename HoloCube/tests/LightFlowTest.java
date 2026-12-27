package ru.holocube;

import static java.lang.Math.*;

public class LightFlowTest {
  public static void main(String[] args) {
    Rotation pose = new Rotation();
    LightFlow flow = new LightFlow();
    DragEdge edge = new DragEdge();
    float dt = 1f / 60;
    flow.advance(pose, dt, 40, true, true);
    for (int n = 0; n < 36; n++) {
      pose.turn(0, .05, 0);
      flow.advance(pose, dt, 40, true, true);
    }
    assert flow.twist > .6;
    for (int n = 0; n < 36; n++) {
      pose.turn(0, -.05, 0);
      flow.advance(pose, dt, 40, true, true);
    }
    assert flow.twist < -.6;
    for (int n = 0; n < 210; n++) flow.advance(pose, dt, 40, true, true);
    assert abs(flow.twist) < .001;
    pose.w *= -1;
    pose.x *= -1;
    pose.y *= -1;
    pose.z *= -1;
    flow.advance(pose, dt, 40, true, true);
    assert abs(flow.twist) < .001;
    pose.turn(1, 0, 0);
    flow.advance(pose, dt, 40, false, false);
    assert flow.twist == 0 && flow.pulse == 0;
    assert LightFlow.count(0) == 0 && LightFlow.count(25) == 18 && LightFlow.count(100) == 72;
    int hits = 0;
    for (int frame = 0; frame < 2500; frame++) {
      pose.turn(.019, -.013, .007);
      edge.project(pose.axes(), 240, 400, 106, .11f);
      flow.advance(pose, dt, 40, true, true);
      for (int i = 0; i < LightFlow.MAX; i++) {
        float age = flow.age(i);
        for (float z : new float[] {0, age, 1}) {
          flow.sample(i, z, 240, 680, frame % 2 == 0 ? 50 : 360, 106, 1.5f, 30, edge);
          assert flow.y >= 400 && flow.y < 710 && flow.opacity >= 0 && flow.opacity <= 1;
          if (z == 0 || z == 1) assert flow.opacity == 0;
          if (z == 1) assert abs(flow.y - edge.bottomAt(flow.x)) < .001;
          hits++;
        }
      }
    }
    System.out.println(
        "Light flow: " + hits + " samples, silhouette, rotation reversal and decay passed");
  }
}
