package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;

/** Project both contours of a rounded slab. Only camera-facing side strips are painted. */
final class TileFinish {
  final Matrix backMatrix = new Matrix();
  final Path wall = new Path();
  final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
  final float[] outline = new float[48],
      front = new float[48],
      back = new float[48],
      floatingBack = new float[8];
  final PorterDuffColorFilter shadow =
      new PorterDuffColorFilter(0xc0000410, PorterDuff.Mode.SRC_IN);
  final PorterDuffColorFilter edge =
      new PorterDuffColorFilter(0xff1e2944, PorterDuff.Mode.MULTIPLY);
  float lastRadius = -1, lastGap = -1;
  // Project the overhead light into the face basis. Cache the ramps so
  // turning a large grid doesn't allocate shaders for every cell and frame.
  final Shader[][] ramps = new Shader[48][3];

  Shader[] lighting(float[] q) {
    float x = .5f * (q[2] + q[4] - q[0] - q[6]) + q[3] + q[5] - q[1] - q[7];
    float y = .5f * (q[4] + q[6] - q[0] - q[2]) + q[5] + q[7] - q[1] - q[3];
    int i = (48 + (int) Math.round(atan2(y, x) * 24 / PI)) % 48;
    Shader[] set = ramps[i];
    if (set[0] == null) {
      float u = (float) cos(i * PI / 24), v = (float) sin(i * PI / 24);
      set[0] =
          new LinearGradient(
              -u,
              -v,
              u,
              v,
              new int[] {0xff8298bc, 0xff516487, 0xff273855, 0xff0a1022, 0xff25304b},
              new float[] {0, .18f, .49f, .87f, 1},
              Shader.TileMode.CLAMP);
      set[1] =
          new LinearGradient(
              -u,
              -v,
              u,
              v,
              new int[] {0xff374865, 0xff232f4a, 0xff172037, 0xff10172a},
              null,
              Shader.TileMode.CLAMP);
      set[2] =
          new LinearGradient(
              -u,
              -v,
              u,
              v,
              new int[] {0x84eef6ff, 0x40718fc6, 0x0d314972, 0x90030a16},
              null,
              Shader.TileMode.CLAMP);
    }
    return set;
  }

  void contour(float g, float radius) {
    if (lastGap == g && lastRadius == radius) return;
    lastGap = g;
    lastRadius = radius;
    for (int i = 0; i < 24; i++) {
      int corner = i / 6;
      double a = (corner + 2 + i % 6 / 5.0) * PI / 2;
      outline[2 * i] =
          (corner == 0 || corner == 3 ? -1 : 1) * (g - radius) + radius * (float) cos(a);
      outline[2 * i + 1] = (corner < 2 ? -1 : 1) * (g - radius) + radius * (float) sin(a);
    }
  }

  void walls(Canvas c, Matrix face, float[] rear, float g, float r) {
    if (!backMatrix.setPolyToPoly(TileProjection.UNIT, 0, rear, 0, 4)) return;
    contour(g, r);
    face.mapPoints(front, outline);
    backMatrix.mapPoints(back, outline);
    float winding =
        (front[12] - front[0]) * (front[37] - front[1])
            - (front[13] - front[1]) * (front[36] - front[0]);
    strips(c, winding, false);
  }

  // The projected front can collapse to a line or reverse winding. Project
  // both rings directly and use the physical face orientation for culling.
  void rim(Canvas c, float[][] axes, int slot, int grid, Scene scene, float gap, float radius) {
    contour(gap, radius);
    TileProjection.contour(
        front, outline, axes, slot, grid, scene.X, scene.Y, scene.S, scene.thickness);
    TileProjection.contour(back, outline, axes, slot, grid, scene.X, scene.Y, scene.S, 0);
    strips(c, (slot / (grid * grid)) % 2 == 0 ? 1 : -1, true);
  }

  void strips(Canvas c, float winding, boolean rim) {
    paint.setStyle(Paint.Style.FILL_AND_STROKE);
    paint.setStrokeWidth(.65f);
    paint.setStrokeJoin(Paint.Join.ROUND);
    for (int i = 0; i < 48; i += 2) {
      int j = (i + 2) % 48;
      float x = front[j] - front[i], y = front[j + 1] - front[i + 1];
      float dx = back[i] - front[i], dy = back[i + 1] - front[i + 1];
      if ((x * dy - y * dx) * winding >= 0) continue;
      float light = (float) ((.42f * y - .9f * x) * signum(winding) / max(.001, hypot(x, y)));
      int shade = rim ? (int) (37 - 14 * light) : (int) (24 - 15 * light);
      paint.setColor(Color.rgb(shade, shade + 7, shade * 2 + 11));
      wall.rewind();
      wall.moveTo(front[i], front[i + 1]);
      wall.lineTo(front[j], front[j + 1]);
      wall.lineTo(back[j], back[j + 1]);
      wall.lineTo(back[i], back[i + 1]);
      wall.close();
      c.drawPath(wall, paint);
      if (rim) {
        paint.setColor(0x93040916);
        c.drawLine(back[i], back[i + 1], back[j], back[j + 1], paint);
        paint.setColor(0x9baec7ee);
        c.drawLine(front[i], front[i + 1], front[j], front[j + 1], paint);
      }
    }
  }

  void round(Canvas c, Shader shader, float g, float r) {
    paint.setStyle(Paint.Style.FILL);
    paint.setShader(shader);
    paint.setColor(Color.WHITE);
    c.drawRoundRect(-g, -g, g, g, r, r, paint);
    paint.setShader(null);
  }
}
