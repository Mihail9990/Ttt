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
    width = min(screen * (style == PLATES ? .97f : .99f), height * .83f) * scale;
    float title = min(32 * density, height * .09f);
    float margin = min(6 * density, height * .02f);
    float desired = min(screen * .473f, height * .252f) * scale;
    // Fit around off-centre tiles before displacing the wheel. Limit shrinking for readability.
    float room = min(min(ax, screen - ax), min(ay - title, height - ay - margin));
    radius = preview ? desired : min(desired, max(.72f * desired, room));
    float extent = style == WHEEL ? radius : width / 2;
    if (style == PLATES) extent += min(margin, (screen - width) / 2);
    float centerX = style == ARC && grid > 0 ? cubeX : ax;
    cx = preview ? screen / 2 : max(extent, min(screen - extent, centerX));
    step = TAU / n;
    rows = style == ARC ? (n <= 7 ? 1 : 2) : style == WHEEL ? 1 : (n + 1) / 2;
    if (style == PLATES) {
      // Three pairs frame the icon. Reserve compact rows for shortcuts and uninstall.
      float extra = (rows - 3) * .65f;
      float roomHeight = (preview ? .56f * height : height - title - 2 * margin);
      rowHeight = min(width * .372f, roomHeight / (3 + extra));
      float above = rowHeight * 1.5f, below = above + rowHeight * extra;
      cy = preview ? height * .31f - rowHeight * extra / 2
          : max(title + margin + above, min(height - margin - below, ay));
      bottom = cy + below;
      clockRoom = cy - above - title;
      place();
      return;
    }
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
    boolean flip = above < preferred * rows * .7f && below > above;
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
    clockRoom = cy - (style == WHEEL ? radius : half);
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
        int row = slot / 2;
        float side = slot % 2 == 0 ? -1 : 1;
        if (row < 3) {
          boolean mid = row == 1;
          w[i] = width * (mid ? .327f : .484f);
          h[i] = rowHeight * .845f;
          x[i] = cx + side * (width - w[i]) * .5f;
          y[i] = cy + (row - 1) * rowHeight;
        } else {
          boolean single = n % 2 == 1 && slot == n - 1;
          x[i] = cx + (single ? 0 : side * .25f * width);
          y[i] = cy + (1.825f + (row - 3) * .65f) * rowHeight;
          w[i] = width * (single ? .54f : .484f);
          h[i] = rowHeight * .565f;
        }
      }
    }
  }

  // Signed distance toward the outside edge, from -1 (inside) to +1.
  // The painter and pointer tests use the same four projected corners.
  float plateEdge(int i, float outward, int vertical) {
    if (i >= 6) return vertical * h[i] * .5f;
    return (vertical * (.5f + .048f * outward)
        + signum(y[i] - cy) * .071f * outward) * h[i];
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
      if (style == PLATES) {
        if (d > w[i] / 2) continue;
        float u = signum(x[i] - cx) * 2 * (px - x[i]) / w[i];
        if (v >= plateEdge(i,u,-1) && v <= plateEdge(i,u,1)) return i;
        continue;
      }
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
