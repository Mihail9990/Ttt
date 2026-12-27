package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;

/** Low-resolution mirror of the actual visible face colours, softened towards the viewer. */
final class PlatformLight {
  final LightFlow flow = new LightFlow();
  private final Paint ink = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
  private final Matrix matrix = new Matrix();
  private final RectF icon = new RectF(-.89f, -.89f, .89f, .89f), dest = new RectF();
  private final float[] quad = new float[8];
  private final RadialGradient halo =
      new RadialGradient(0, 0, 1, 0xffffffff, 0x00ffffff, Shader.TileMode.CLAMP);
  private Bitmap sharp, diffuse;
  private Canvas mirror, soft;
  private long lastImage;
  private int lastColor;
  private PorterDuffColorFilter tint;

  void floor(Canvas c, Scene s) {
    float start = s.B + .035f * s.R;
    float end = min(s.preview ? s.H : s.panel.top - s.d, start + 1.17f * s.S);
    if (end - start < 2 || s.cells.isEmpty()) return;
    if (sharp == null) {
      sharp = Bitmap.createBitmap(56, 32, Bitmap.Config.ARGB_8888);
      diffuse = Bitmap.createBitmap(14, 8, Bitmap.Config.ARGB_8888);
      mirror = new Canvas(sharp);
      soft = new Canvas(diffuse);
    }
    long key = s.color;
    float low = -Float.MAX_VALUE, high = Float.MAX_VALUE;
    for (Scene.Cell cell : s.cells) {
      key = 31 * key + s.h.slot(cell.key).hashCode() + cell.hue;
      for (int j = 0; j < 8; j += 2) {
        low = max(low, cell.q[j + 1]);
        high = min(high, cell.q[j + 1]);
        key = 31 * key + round(32 * (cell.q[j] - s.X) / s.S);
        key = 31 * key + round(32 * (cell.q[j + 1] - s.Y) / s.S);
      }
    }
    if (s.tiles.dragging) key += 1;
    if (lastImage != key) {
      lastImage = key;
      sharp.eraseColor(0);
      ink.setShader(null);
      ink.setColorFilter(null);
      ink.setStyle(Paint.Style.FILL);
      for (Scene.Cell cell : s.cells) {
        if (s.tiles.dragging && cell == s.tiles.source) continue;
        for (int j = 0; j < 8; j += 2) {
          quad[j] = 28 + 14 * (cell.q[j] - s.X) / s.S;
          quad[j + 1] = 1 + 30 * (low - cell.q[j + 1]) / max(1, low - high);
        }
        if (!matrix.setPolyToPoly(s.unit, 0, quad, 0, 4)) continue;
        mirror.save();
        mirror.concat(matrix);
        ink.setColor(cell.hue);
        mirror.drawRect(-.99f, -.99f, .99f, .99f, ink);
        Bitmap art = s.h.icons.get(s.h.slot(cell.key));
        ink.setColor(Color.WHITE);
        if (art != null) mirror.drawBitmap(art, null, icon, ink);
        mirror.restore();
      }
      diffuse.eraseColor(0);
      ink.setColor(Color.WHITE);
      dest.set(0, 0, 14, 8);
      soft.drawBitmap(sharp, null, dest, ink);
    }
    // Cross-fade the two levels of diffusion in screen-space strips.
    float half = 2 * s.S;
    dest.set(s.X - half, start, s.X + half, end);
    for (int band = 0; band < 10; band++) {
      float f = band * .1f;
      c.save();
      c.clipRect(
          dest.left, start + (end - start) * f, dest.right, start + (end - start) * (f + .1f));
      float a = 56 * (1 - f) * (1 - f);
      ink.setAlpha(round(a * .72f * (1 - f)));
      c.drawBitmap(sharp, null, dest, ink);
      ink.setAlpha(round(a * (.36f + f * .64f)));
      c.drawBitmap(diffuse, null, dest, ink);
      c.restore();
    }
  }

  void particles(Canvas c, Scene s) {
    Home h = s.h;
    int count = LightFlow.count(h.num("lightCount", 25));
    int width = h.num("lightSize", 30);
    float tail = h.num("lightTrail", 15) * .0022f;
    if (s.color != lastColor || tint == null) {
      lastColor = s.color;
      tint = new PorterDuffColorFilter(s.color, PorterDuff.Mode.SRC_IN);
    }
    c.save();
    c.clipRect(0, 0, s.W, s.preview ? s.H : s.panel.top);
    for (int i = 0; i < count; i++) {
      float z = flow.age(i);
      int steps = tail > 0 && i % 3 != 0 ? 6 : 0;
      for (int j = steps; j >= 0; j--) {
        float progress = z - j * tail / 6;
        if (progress <= 0) continue;
        flow.sample(i, progress, s.X, s.B, s.R, s.S, s.d, width, s.boundary);
        float x = flow.x, y = flow.y, r = flow.radius;
        ink.setColor(s.color);
        if (j > 0) {
          ink.setAlpha(round(95 * flow.opacity * (1 - j / 7f)));
          c.drawCircle(x, y, r * (1 - j / 8f), ink);
          continue;
        }
        c.save();
        c.translate(x, y);
        c.scale(r * 3.3f, r * 3.3f);
        ink.setColorFilter(tint);
        ink.setShader(halo);
        ink.setAlpha(round(95 * flow.opacity));
        c.drawCircle(0, 0, 1, ink);
        ink.setColorFilter(null);
        ink.setShader(null);
        c.restore();
        ink.setAlpha(round(236 * flow.opacity));
        c.drawCircle(x, y, r, ink);
        ink.setColor(Color.WHITE);
        ink.setAlpha(round(167 * flow.opacity));
        c.drawCircle(x, y, r * .46f, ink);
      }
    }
    c.restore();
  }
}
