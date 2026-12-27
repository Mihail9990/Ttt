package ru.holocube;

import static java.lang.Math.*;

/** Coordinates shared by the renderer and touch handling. All times in ms. */
final class WaterMotion {
  static final int MAX = 11;
  final float[] x = new float[MAX], y = new float[MAX], size = new float[MAX];
  final float[] px = new float[MAX], py = new float[MAX];
  final float width, height, radius, cx, cy, pitch, aspect, movement;
  final int count;
  float shellX, shellY, rx, ry, swell, open, stage, progress, icon, wave, waveX, waveY;
  float time, collapse, pop;
  int chosen = -1;

  WaterMotion(float w, float h, int percent, int n, int motion) {
    width = w;
    height = h;
    count = n;
    movement = motion * .01f;
    aspect = n >= 10 ? 1.33f : 1.12f;
    radius = min(.455f * w, .278f * h / aspect) * percent * .01f;
    cx = w / 2;
    cy = max(radius * aspect + .066f * h, h * .335f);
    if (n == 7) {
      pitch = .295f * radius;
      // Info, move, share, add, remove, swap, uninstall.
      float[] u = {0, -.562f, .562f, 0, -.562f, .562f, 0};
      float[] v = {-.682f, -.339f, -.339f, 0, .339f, .339f, .682f};
      for (int i = 0; i < n; i++) {
        px[i] = cx + u[i] * radius;
        py[i] = cy + v[i] * radius;
      }
    } else {
      pitch = (n <= 8 ? .275f : .257f) * radius;
      int[] rows =
          n == 8
              ? new int[] {3, 2, 3}
              : n == 9
                  ? new int[] {3, 3, 3}
                  : n == 10 ? new int[] {2, 3, 3, 2} : new int[] {3, 3, 3, 2};
      int i = 0;
      for (int row = 0; row < rows.length; row++) {
        for (int col = 0; col < rows[row]; col++, i++) {
          px[i] = cx + (col - .5f * (rows[row] - 1)) * pitch * 2.18f;
          py[i] = cy + (row - .5f * (rows.length - 1)) * pitch * 2.25f;
        }
      }
      // Keep the destructive command in the last row.
      swap(6, n - 1);
    }
  }

  private void swap(int a, int b) {
    float u = px[a], v = py[a];
    px[a] = px[b];
    py[a] = py[b];
    px[b] = u;
    py[b] = v;
  }

  static float ease(float v) {
    return TileMotion.smooth(max(0, min(1, v)));
  }

  static float mix(float a, float b, float t) {
    return a + (b - a) * t;
  }

  void frame(
      float ms,
      float out,
      int selected,
      float anchorX,
      float anchorY,
      float impulseX,
      float impulseY,
      float waveAge) {
    chosen = selected;
    progress = out;
    time = ms * .001f;
    pop = chosen < 0 ? 0 : min(1, out * 2.65f);
    collapse = ease((out - .18f) / .82f);
    stage = ease(ms / 520) * (1 - ease((out - .30f) / .70f));
    icon = ease(ms / 155) * (1 - ease((out - .72f) / .28f));
    open = ease((ms - 75) / 505) * (1 - collapse);
    swell = ease((ms - 205) / 320) * (1 - ease((ms - 535) / 505)) * (1 - collapse);
    shellX = mix(anchorX, cx, open);
    shellY = mix(anchorY, cy, ease((ms - 55) / 400) * (1 - collapse));
    rx = radius * (.155f * icon + .845f * open + .20f * swell);
    ry = rx * mix(1, aspect, open);
    waveX = impulseX;
    waveY = impulseY;
    wave = waveAge * .001f;
    for (int i = 0; i < count; i++) {
      float born = ease((ms - 547 - (py[i] - cy) / radius * 110 - i * 9) / 258);
      float distance = (float) hypot(px[i] - waveX, py[i] - waveY) / radius;
      float shrink = i == chosen ? ease(pop * 1.4f) : ease((out - .09f - distance * .09f) / .43f);
      float t = born * (1 - shrink);
      float bounce = (float) sin(t * PI);
      size[i] = pitch * t * (1 + .21f * bounce);
      float ripple = pulse(distance) * .15f;
      float dx =
          movement
              * pitch
              * (.037f * (float) sin(time * 1.65f + i * 13) + ripple * (px[i] - waveX) / radius);
      float dy =
          movement
              * pitch
              * (.048f * (float) cos(time * 1.95f + i * 7) + ripple * (py[i] - waveY) / radius);
      x[i] = mix(shellX, px[i] + dx, 1 - .42f * (1 - t));
      y[i] = mix(shellY, py[i] + dy, 1 - .42f * (1 - t)) + pitch * bounce * .46f;
      if (i == chosen && pop > 0) {
        x[i] = waveX;
        y[i] = waveY;
        size[i] = pitch * (1 + .14f * (float) sin(pop * PI * 2)) * (1 - ease((pop - .25f) / .39f));
      }
    }
    // A tap compresses its neighbours. Resolve overlap symmetrically while
    // keeping the resting anchors stable for keyboard and touch selection.
    for (int i = 0; i < count; i++)
      for (int j = 0; j < i; j++) {
        float dx = x[i] - x[j], dy = y[i] - y[j];
        float length = (float) hypot(dx, dy);
        float overlap = (size[i] + size[j]) * 1.014f - length;
        if (overlap <= 0 || length < .001f) continue;
        float k = .5f * overlap / length;
        x[i] += dx * k;
        y[i] += dy * k;
        x[j] -= dx * k;
        y[j] -= dy * k;
      }
  }

  float pulse(float dist) {
    float q = dist - wave * 3.8f;
    if (wave < 0 || wave > .86f || abs(q) > .55f) return 0;
    return (float) cos(q * 9) * (1 - ease(abs(q) / .55f)) * (1 - ease(wave / .86f));
  }

  int hit(float u, float v) {
    if (progress > 0) return -1;
    int best = -1;
    double nearest = Double.MAX_VALUE;
    for (int i = 0; i < count; i++) {
      double distance = hypot(u - x[i], v - y[i]);
      if (size[i] >= .88f * pitch && distance < size[i] * 1.045f && distance < nearest) {
        best = i;
        nearest = distance;
      }
    }
    return best;
  }
}
