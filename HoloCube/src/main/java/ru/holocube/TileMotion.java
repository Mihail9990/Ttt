package ru.holocube;

final class TileMotion {
  static final String CAPTURE_KEY = "captureArea";
  static final int DEFAULT_CAPTURE = 70;

  // Scale the pointer inversely so the central polygon covers the selected area.
  static float captureScale(int percent) {
    return (float) Math.sqrt(100.0 / Math.max(DEFAULT_CAPTURE, Math.min(100, percent)));
  }

  float lift, travel;

  static float approach(float value, float goal, float step) {
    return value + Math.max(-step, Math.min(step, goal - value));
  }

  static float smooth(float t) {
    return t * t * (3 - 2 * t);
  }

  void update(float dt, float height, boolean fly) {
    lift = approach(lift, height, dt / (height > lift ? 310 : 440));
    travel = approach(travel, fly ? 1 : 0, dt / 350);
  }

  static float wave(float distance, float pitch) {
    return .5f * smooth(Math.max(0, Math.min(1, 2 - distance / pitch)));
  }

  // Projected faces can have opposite winding. Match corners to the
  // screen-aligned tile before interpolating so the quad cannot fold.
  static int corner(float[] q, int index) {
    int start = 0;
    for (int i = 2; i < 8; i += 2) if (q[i] + q[i + 1] < q[start] + q[start + 1]) start = i;
    float cross = (q[2] - q[0]) * (q[7] - q[1]) - (q[3] - q[1]) * (q[6] - q[0]);
    return (start + (cross > 0 ? index : -index) + 8) % 8;
  }

  static <T> void consider(T[] near, float[] distances, T tile, float distance) {
    for (int i = 0; i < near.length; i++) {
      if (near[i] != null && distances[i] <= distance) continue;
      int rest = near.length - i - 1;
      System.arraycopy(near, i, near, i + 1, rest);
      System.arraycopy(distances, i, distances, i + 1, rest);
      near[i] = tile;
      distances[i] = distance;
      return;
    }
  }

  static void drawerQuad(float[] out, float[] from, float[] dest, float t) {
    for (int i = 0; i < 8; i += 2) {
      int to = corner(dest, i);
      out[i] = from[i] + (dest[to] - from[i]) * t;
      out[i + 1] = from[i + 1] + (dest[to + 1] - from[i + 1]) * t;
    }
  }

  // Give the new tile time to seat before sending the displaced one down.
  static float drawerSeat(float progress) {
    return smooth(Math.min(1, progress * 2));
  }

  static float drawerExit(float progress) {
    return smooth(Math.max(0, progress * 2 - 1));
  }

  static boolean preSwap(boolean drawer, boolean dropping, int style) {
    return !drawer && (dropping || style == 1);
  }

  static float landing(float t) {
    float u = t - 1;
    return 1 + u * u * (1.85f * u + .85f);
  }
}

// D0..D4 always occupy the bottom row, including after collapsing the panel.
final class DockLayout {
  static final int COLUMNS = 5, MAX_ROWS = 4;
  int count;
  float top, bottom, step, radius, lastY, left, width, gap;

  void layout(float w, float h, float d, int rows, int icon) {
    rows = Math.max(1, Math.min(MAX_ROWS, rows));
    count = COLUMNS * rows;
    left = 12 * d;
    width = w - 2 * left;
    gap = 2 * d;
    bottom = h - 11 * d;
    step = Math.min(66 * d, h * .46f / rows);
    lastY = bottom - step / 2;
    top = bottom - step * rows;
    radius = Math.min(Math.min(width * .082f, icon * d), step * .445f);
  }

  float x(int index) {
    return left + width * (index % COLUMNS + .5f) / COLUMNS;
  }

  float y(int index) {
    return lastY - step * (index / COLUMNS);
  }

  // Ordinary taps have forgiving margins. A drag ends at the visible glass outline.
  boolean containsDrag(float x, float y) {
    if (count == 0) return false;
    float r = Math.min(16.5f * gap, Math.min(width, bottom - top) / 2);
    float dx = Math.max(0, Math.abs(x - left - width / 2) - (width / 2 - r));
    float dy = Math.max(0, Math.abs(y - (top + bottom) / 2) - ((bottom - top) / 2 - r));
    return dx * dx + dy * dy <= r * r;
  }

  int hit(float x, float y) {
    if (x < 0 || x >= width + 2 * left || y < top - gap || y > bottom + gap) return -1;
    int row = Math.max(0, Math.min(count / COLUMNS - 1, (int) ((bottom - y) / step)));
    int col = Math.max(0, Math.min(COLUMNS - 1, (int) ((x - left) / width * COLUMNS)));
    return row * COLUMNS + col;
  }

  float maxBase(float radius) {
    return top - 5 * gap - .3f * radius;
  }

  float fit(float size, float radius, float liftRatio) {
    float height = (liftRatio + 1.84f) * size + radius * .3f;
    return Math.min(1, Math.min((top - 11 * gap) / height,
        (width + 2 * left) / (2 * Math.max(1.84f * size, radius))));
  }
}
