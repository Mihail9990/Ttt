package ru.holocube;

import static java.lang.Math.*;

/** Low-resolution density field in the space between the emitter and the projected hull. */
final class Mist {
  static final int W = 96, H = 64;
  private static final float[] NOISE = new float[128 * 128];
  static {
    java.util.Random random = new java.util.Random(2407);
    for (int i = 0; i < NOISE.length; i++) NOISE[i] = random.nextFloat();
  }

  final int[] pixels = new int[W * H];
  private final float[] heights = new float[W];
  private final LightFlow spin = new LightFlow();
  float time, half, height, twist;

  void advance(Rotation pose, float seconds, int speed, boolean follow) {
    spin.advance(pose, seconds, 0, follow, false);
    twist = spin.twist;
    time += min(.08f, max(0, seconds)) * speed * .012f;
  }

  private static float smooth(float t) {
    return t * t * (3 - 2 * t);
  }

  // Periodic value noise. The table is shared by the launcher and settings preview.
  private static float noise(float x, float y) {
    int a = (int) floor(x), b = (int) floor(y);
    float u = smooth(x - a), v = smooth(y - b);
    int l = a & 127, r = (a + 1) & 127;
    int top = (b & 127) << 7, bottom = ((b + 1) & 127) << 7;
    float first = NOISE[top + l] * (1 - u) + NOISE[top + r] * u;
    float second = NOISE[bottom + l] * (1 - u) + NOISE[bottom + r] * u;
    return first + v * (second - first);
  }

  void render(DragEdge hull, float cx, float base, float radius, float size,
      int rgb, int density, int brightness, int swirl) {
    half = min(size * .96f, radius * .57f + size * .36f);
    height = 0;
    for (int i = 0; i < W; i++) {
      float x = 2f * i / (W - 1) - 1;
      float y = hull.bottomAt(cx + x * half);
      heights[i] = y == -Float.MAX_VALUE ? 0 : max(0, base - y);
      height = max(height, heights[i]);
    }
    float light = brightness * .01f;
    int color = shade(rgb >> 16, light) << 16 | shade(rgb >> 8, light) << 8 | shade(rgb, light);
    for (int i = 0; i < W; i++) {
      float x = 2f * i / (W - 1) - 1;
      float step = height / max(.01f, heights[i]) / (H - 1);
      for (int j = 0; j < H; j++) {
        float z = j * step;
        int p = (H - 1 - j) * W + i;
        if (z >= 1 || j == 0 || heights[i] < 1 || abs(x) >= 1) {
          pixels[p] = 0;
          continue;
        }
        float drift = z - time * .39f;
        float curl = noise(x * 2 + time * .18f, drift * 2) - .5f;
        float u = x - twist * z * .31f + curl * swirl * .011f;
        float v = drift + (noise(x * 3, drift - time * .21f) - .5f) * swirl * .017f;
        float cloud = .56f * noise(u * 3, v * 4)
            + .29f * noise(u * 6 - time * .27f, v * 9)
            + .15f * noise(u * 14, v * 21);
        float edge = max(0, 1 - x * x) * max(0, 1 - u * u);
        float fade = smooth(min(1, z * 5)) * smooth(min(1, (1 - z) * 4));
        float wisp = max(0, cloud - .24f);
        int alpha = round(min(235, density * 11f * edge * fade * wisp * wisp));
        pixels[p] = (alpha << 24) | color;
      }
    }
  }

  private static int shade(int channel, float light) {
    float c = (channel & 255) * (.55f + .9f * light);
    return round(min(255, c + 80 * light));
  }
}
