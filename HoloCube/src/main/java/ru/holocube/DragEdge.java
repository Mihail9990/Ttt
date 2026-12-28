package ru.holocube;

import static java.lang.Math.*;

/** Screen-space intersection of a moving tile with projected sockets and the cube. */
final class DragEdge {
  private float x, y, ux, uy, stop;
  int active;
  float elapsed, lastAngle;
  private int previous;
  private boolean clear, returned;
  private float lastX, lastY;
  float repeatDistance = 12, duration = 500;
  boolean enabled = true;

  // Four outer corners per face, including the thickness of edge-on tiles.
  private final float[] points = new float[48], face = new float[8];
  private final float[] hull = new float[96];
  private final float[] first = new float[64], second = new float[64];
  private int hullSize;

  private static float cross(float[] p, int i, float x, float y) {
    return (p[i+2] - p[i]) * (y - p[i+1]) - (p[i+3] - p[i+1]) * (x - p[i]);
  }

  void project(float[][] axes, float x, float y, float size, float elevation) {
    int count = 0;
    for (int f = 0; f < 6; f++) {
      TileProjection.project(face, axes, f, 1, x, y, size, elevation);
      for (int i = 0; i < 8; i += 2) {
        int j = count;
        while (j > 0 && (points[j-2] > face[i]
            || points[j-2] == face[i] && points[j-1] > face[i+1])) {
          points[j] = points[j-2];
          points[j+1] = points[j-1];
          j -= 2;
        }
        points[j] = face[i];
        points[j+1] = face[i+1];
        count += 2;
      }
    }
    // Monotone chain, with collinear and duplicate corners removed.
    hullSize = 0;
    for (int i = 0; i < count; i += 2) append(i, 4);
    int upper = hullSize + 2;
    for (int i = count - 4; i >= 0; i -= 2) append(i, upper);
    hullSize -= 2;
  }

  private void append(int i, int lowerBound) {
    while (hullSize >= lowerBound &&
        cross(hull, hullSize - 4, points[i], points[i+1]) <= 0) hullSize -= 2;
    hull[hullSize++] = points[i];
    hull[hullSize++] = points[i+1];
  }

  // Copy only the active vertices. The scratch hull also contains the closing point.
  int copyOutline(float[] xy) {
    System.arraycopy(hull, 0, xy, 0, hullSize);
    return hullSize;
  }

  // Lowest point of the projected cube at a particle's horizontal position.
  float bottomAt(float px) {
    float low = -Float.MAX_VALUE;
    for (int i = 0, j = hullSize - 2; i < hullSize; j = i, i += 2) {
      float a = hull[j], b = hull[i];
      if (px < min(a, b) || px > max(a, b)) continue;
      float y =
          a == b
              ? max(hull[i + 1], hull[j + 1])
              : hull[j + 1] + (hull[i + 1] - hull[j + 1]) * (px - a) / (b - a);
      low = max(y, low);
    }
    return low;
  }

  static double area(float[] p, int n) {
    double sum = 0;
    for (int i = 2; i + 3 < n; i += 2)
      sum += (p[i]-p[0]) * (double)(p[i+3]-p[1]) - (p[i+1]-p[1]) * (double)(p[i+2]-p[0]);
    return abs(sum) * .5;
  }

  // Clip a convex polygon against the four moving edges. No allocations per event.
  double overlap(float[] polygon, int n, float[] moving) {
    System.arraycopy(polygon, 0, first, 0, n);
    float[] in = first, out = second;
    for (int i = 0; i < 8 && n >= 6; i += 2) {
      int next = (i+2) % 8, used = 0;
      float dx = moving[next] - moving[i], dy = moving[next+1] - moving[i+1];
      int prev = n-2;
      float a = dx * (in[prev+1]-moving[i+1]) - dy * (in[prev]-moving[i]);
      for (int j = 0; j < n; j += 2) {
        float b = dx * (in[j+1]-moving[i+1]) - dy * (in[j]-moving[i]);
        if ((a >= 0) != (b >= 0)) {
          float t = a / (a-b);
          out[used++] = in[prev] + t * (in[j]-in[prev]);
          out[used++] = in[prev+1] + t * (in[j+1]-in[prev+1]);
        }
        if (b >= 0) {
          out[used++] = in[j];
          out[used++] = in[j+1];
        }
        a = b;
        prev = j;
      }
      n = used;
      float[] tmp = in;
      in = out;
      out = tmp;
    }
    return area(in, n);
  }

  boolean holds(float[] slot, float[] moving, int releasePercent) {
    return overlap(slot, 8, moving) > area(slot, 8) * (100 - releasePercent) / 100 + .0001;
  }

  void begin(float centerX, float centerY, float x, float y, float[] moving) {
    this.x = x;
    this.y = y;
    ux = x - centerX;
    uy = y - centerY;
    clear = hullSize >= 6 && overlap(hull, hullSize, moving) <= .0001;
  }

  int direction() {
    if (!clear || (ux == 0 && uy == 0)) return 0;
    return abs(ux) >= abs(uy) ? (ux > 0 ? 1 : -1) : (uy > 0 ? 2 : -2);
  }

  void reset() {
    active = 0;
    previous = 0;
    returned = false;
    elapsed = lastAngle = 0;
  }

  // Distance along the exit direction, independent of drift along the edge.
  private float outward(int dir) {
    return (abs(dir) == 1 ? x : y) * signum(dir);
  }

  private int nextTurn() {
    if (previous == 0) return direction();
    boolean moved = x != lastX || y != lastY;
    lastX = x;
    lastY = y;
    if (!clear) {
      // Rearm on overlap anywhere along the outline, not at a particular coordinate.
      returned = true;
      return 0;
    }
    if (!moved) return 0;
    if (returned) return direction();
    return outward(previous) - stop >= repeatDistance ? previous : 0;
  }

  boolean advance(Rotation pose, float ms) {
    if (!enabled) {
      reset();
      return false;
    }
    if (active == 0) {
      active = nextTurn();
      if (active == 0) return false;
      elapsed = lastAngle = 0;
    }
    elapsed += ms;
    float u = min(1, elapsed / duration);
    float angle = (float) (PI * .5) * u * u * (3 - 2 * u);
    float step = angle - lastAngle;
    pose.turn(
        abs(active) == 2 ? signum(active) * step : 0, abs(active) == 1 ? -active * step : 0, 0);
    lastAngle = angle;
    if (u >= 1) {
      previous = active;
      stop = outward(previous);
      lastX = x;
      lastY = y;
      returned = false;
      active = 0;
    }
    return true;
  }
}
