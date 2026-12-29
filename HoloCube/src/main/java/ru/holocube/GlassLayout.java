package ru.holocube;

import static java.lang.Math.*;

/** Positions are in screen pixels. Indices always refer to the original action list. */
final class GlassLayout {
  static final int ARC = 1, WHEEL = 2, PLATES = 3;
  static final float TAU = (float) (2 * PI);
  private static final int[] ORDER = {0, 2, 1, 5, 3, 4};
  final int style, n, rows;
  final float cx, cy, width, rowHeight, bottom, radius, step;
  final float[] x, y, w, h, angle;
  float offset, velocity;
  float shiftY, cubeScale = 1, clockRoom, curve;
  boolean down;
  boolean moving;

  GlassLayout(int style, int count, float screen, float height, int percent) {
    this(style, count, screen, height, percent, 0, 0, 0, 1, true);
  }

  GlassLayout(int style, int count, float screen, float height, int percent,
      float ax, float ay, float halfTile, float density, boolean preview) {
    this(style, count, screen, height, percent, ax, ay, halfTile, density, preview, 0, 0, 0, 0);
  }

  // The projected square is already facing the viewer. Use screen rows even after a roll.
  GlassLayout(int style, int count, float screen, float height, int percent,
      float ax, float ay, float halfTile, float density, boolean preview,
      int grid, float cubeX, float cubeY, float baseTop) {
    this.style = style;
    n = count;
    x = new float[n];
    y = new float[n];
    w = new float[n];
    h = new float[n];
    angle = new float[n];

    float scale = percent * .01f;
    width = min(screen * (style == PLATES ? .89f : .99f), height * .83f) * scale;
    float title = min(32 * density, height * .09f);
    float margin = min(6 * density, height * .02f);
    float desired = min(screen * .473f, height * .252f) * scale;
    // Fit around off-centre tiles before displacing the wheel. Limit shrinking for readability.
    float room = min(min(ax, screen - ax), min(ay - title, height - ay - margin));
    radius = preview ? desired : min(desired, max(.72f * desired, room));
    float extent = style == WHEEL ? radius : width / 2;
    float centerX = (style == ARC || style == PLATES) && grid > 0 ? cubeX : ax;
    cx = preview ? screen / 2 : max(extent, min(screen - extent, centerX));
    step = TAU / n;
    rows = style == ARC ? (n <= 7 ? 1 : 2) : style == WHEEL ? 1 : (n + 1) / 2;
    float preferred =
        style == ARC
            ? min(width * .232f, height * .142f)
            : min(width * .294f, height * .52f / rows);
    curve = style == ARC ? width * .115f : 0;
    if (style == ARC && grid > 0) {
      float span = grid * halfTile;
      down = ay - cubeY > span - 1.5f * halfTile;
      boolean top = cubeY - ay > span - 1.5f * halfTile;
      if (down) curve = -curve;
      float reserve = min(58 * density, baseTop * .23f);
      float roomY = baseTop - reserve;
      rowHeight = min(preferred, roomY * .43f / rows);
      float band = rows * rowHeight;
      // One pose per row. Reserve clearance for the outermost tile even when
      // the middle tile is selected. Only the light source follows the column.
      float edge = min(1, (abs(cubeX - cx) + span) * 2 / width);
      float rise = abs(curve) * (1 - (float) sqrt(1 - edge * edge));
      float gapY = max(halfTile * (top || down ? .96f : 1.16f), rise + .24f * halfTile);
      float dir = down ? 1 : -1;
      float anchor = ay - cubeY + dir * halfTile;
      float reach = dir * anchor + span;
      cubeScale = min(1, max(.35f, (roomY - gapY - band) / reach));
      float near = cubeY + cubeScale * anchor + dir * gapY;
      float lower = max(cubeY + span * cubeScale, near + (down ? band : 0));
      float upper = min(cubeY - span * cubeScale, near - (down ? 0 : band));
      shiftY = max(reserve - upper, min(0, baseTop - lower));
      cy = near + shiftY + dir * band / 2;
      bottom = cy + band / 2 + max(0, curve);
      clockRoom = upper + shiftY;
      place();
      return;
    }
    float gap = style == ARC ? min(height * .065f, width * .14f) : margin;
    float above = ay - halfTile - gap - title - curve;
    float below = height - ay - halfTile - 2 * margin - title - curve;
    // On the cube, fill the space above the tile before considering a flip.
    float threshold = style == PLATES && grid > 0 ? min(40 * density, preferred * .62f)
        : preferred * .7f;
    boolean flip = above < threshold * rows && below > above;
    if (style == PLATES && !flip && grid > 0)
      above -= min(45 * density, max(0, above - rows * 46 * density));
    rowHeight = preview || style == WHEEL ? preferred
        : min(preferred, max(1, (flip ? below : above) / rows));
    float half = rows * rowHeight / 2;
    if (preview) {
      cy = style == ARC ? height * .345f - (rows - 1) * rowHeight * .5f
          : style == WHEEL ? height * .32f : height * .33f;
    } else if (style == WHEEL) {
      cy = max(title + radius, min(height - radius - margin, ay));
    } else {
      cy = flip ? ay + halfTile + margin + title + half : ay - halfTile - gap - half - curve;
    }
    bottom =
        cy
            + (style == WHEEL
                ? radius
                : rowHeight * rows * .5f + (style == ARC ? width * .115f : 0));
    down = style == ARC && !preview && flip;
    clockRoom = cy - (style == WHEEL ? radius : half) - (style == PLATES ? title : 0);
    place();
  }

  float bend(float px) {
    float f = (px - cx) * 2 / width;
    return curve * (1 - (float) sqrt(max(0, 1 - f * f)));
  }

  // Ellipse rims converge at the sides. Keep touch bounds on the glass.
  float edgeInset() {
    return min(rows * rowHeight * .1f, abs(curve) * .2f);
  }

  int index(int slot) {
    if (slot < 6) return ORDER[slot];
    return slot == n - 1 ? 6 : slot + 1;
  }

  void place() {
    for (int slot = 0; slot < n; slot++) {
      int i = index(slot);
      if (style == WHEEL) {
        angle[i] = (slot - 1 + offset) * step - TAU / 4;
        x[i] = cx + radius * .686f * (float) cos(angle[i]);
        y[i] = cy + radius * .686f * (float) sin(angle[i]);
        w[i] = radius * min(.50f, 3.55f / n);
        h[i] = w[i];
      } else if (style == ARC) {
        int first = (n + rows - 1) / rows, row = slot / first;
        int cols = row == 0 ? first : n - first;
        w[i] = width / cols;
        h[i] = rowHeight;
        float col = slot - row * first + offset;
        col -= cols * floor((col + .5f) / cols);
        // Ease outer commands away from the turn of the glass. The mapping
        // is continuous at both ends, including while swiping through the seam.
        float u = 2 * (col + .5f) / cols - 1;
        angle[i] = u;
        x[i] = cx + width * .5f * arcPosition(u);
        y[i] = cy + (row - (rows - 1) * .5f) * rowHeight + bend(x[i]);
      } else {
        boolean single = n % 2 == 1 && slot == n - 1;
        int row = slot / 2;
        float span = width * (.91f + .09f * row / (rows - 1));
        x[i] = cx + (single ? 0 : slot % 2 == 0 ? -.25f : .25f) * span;
        y[i] = cy + (row - (rows - 1) * .5f) * rowHeight;
        w[i] = span * (single ? .62f : .484f);
        h[i] = rowHeight * .91f;
        // Both columns slope toward the same shallow central fold.
        angle[i] = signum(cx - x[i]) * min(.058f, h[i] * .084f / w[i]);
      }
    }
  }

  static float arcPosition(float u) {
    return u * (.94f + .06f * u * u);
  }

  int hit(float px, float py) {
    float dx = px - cx, dy = py - cy;
    if (style == WHEEL) {
      double r = hypot(dx, dy);
      if (r < radius * .355f || r > radius) return -1;
      int slot = round((float) (atan2(dy, dx) + TAU / 4) / step - offset) + 1;
      return index(Math.floorMod(slot, n));
    }
    if (abs(dx) > width / 2) return -1;
    float point = dx * 2 / width;
    if (style == ARC) {
      // Undo the perspective once for the pointer, then hit-test equal slots.
      float projected = point;
      for (int k = 0; k < 3; k++)
        point -= (arcPosition(point) - projected) / (.94f + .18f * point * point);
    }
    for (int i = 0; i < n; i++) {
      float d = abs(px - x[i]), v = py - y[i];
      if (style == PLATES) v -= (px - x[i]) * angle[i];
      if (style == ARC) {
        float distance = abs(point - angle[i]);
        d = min(distance, 2 - distance) * width * .5f;
        v += bend(x[i]) - bend(px);
        float inset = edgeInset() * abs(bend(px) / curve);
        if (abs(dy - bend(px)) > rows * rowHeight * .5f - inset) continue;
      }
      if (d <= w[i] / 2 && abs(v) <= h[i] / 2) return i;
    }
    return -1;
  }

  float delta(float x0, float y0, float x1, float y1) {
    if (style == ARC) return (x1 - x0) / w[0];
    if (style != WHEEL) return 0;
    double a = atan2(y1 - cy, x1 - cx) - atan2(y0 - cy, x0 - cx);
    return (float) atan2(sin(a), cos(a)) / step;
  }

  void move(float distance, float dt) {
    offset += distance;
    velocity = max(-9, min(9, distance / max(.012f, dt)));
    moving = true;
    place();
  }

  void settle(float dt, float magnet) {
    if (!moving) return;
    if (abs(velocity) > .35f) {
      offset += velocity * dt;
      velocity *= exp(-6 * dt);
    } else {
      velocity = 0;
      offset += (round(offset) - offset) * (1 - exp(-(8 + magnet * 14) * dt));
      if (abs(round(offset) - offset) < .001f) {
        offset = round(offset);
        moving = false;
      }
    }
    place();
  }
}
