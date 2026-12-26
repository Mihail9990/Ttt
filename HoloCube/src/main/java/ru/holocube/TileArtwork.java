package ru.holocube;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.graphics.*;
import android.graphics.drawable.*;
import android.util.LruCache;

/** Unmasked adaptive artwork or a square legacy icon with extended edge colours. */
final class TileArtwork {
  private static final int N = 112;
  private final LruCache<String, BitmapShader> cache = new LruCache<>(160);
  private final Matrix local = new Matrix();
  private final float[] values = new float[9];

  private Bitmap make(Home home, String id, Bitmap original) {
    Bitmap image = Bitmap.createBitmap(N, N, Bitmap.Config.ARGB_8888);
    Canvas c = new Canvas(image);
    try {
      ComponentName component = ComponentName.unflattenFromString(id);
      Drawable d = component == null ? null : home.getPackageManager().getActivityIcon(component);
      if (d instanceof AdaptiveIconDrawable) {
        AdaptiveIconDrawable adaptive = (AdaptiveIconDrawable) d.mutate();
        Drawable bg = adaptive.getBackground(), fg = adaptive.getForeground();
        if (bg != null && fg != null) {
          c.drawColor(0xff25334b);
          int pad = Math.round(N * AdaptiveIconDrawable.getExtraInsetFraction());
          bg.setBounds(-pad, -pad, N + pad, N + pad);
          bg.draw(c);
          fg.setBounds(-pad, -pad, N + pad, N + pad);
          fg.draw(c);
          return image;
        }
      }
    } catch (PackageManager.NameNotFoundException | SecurityException ignored) {
    }
    int[] pixels = new int[N * N];
    original.getPixels(pixels, 0, N, 0, 0, N, N);
    int left = N, top = N, right = -1, bottom = -1;
    for (int i = 0; i < pixels.length; i++)
      if ((pixels[i] >>> 24) > 100) {
        left = Math.min(left, i % N);
        right = Math.max(right, i % N);
        top = Math.min(top, i / N);
        bottom = Math.max(bottom, i / N);
      }
    c.drawColor(0xff23324a);
    if (right < left) return image;
    int span = Math.max(right - left, bottom - top) + 1;
    int x0 = (left + right + 1 - span) / 2, y0 = (top + bottom + 1 - span) / 2;
    Paint p = new Paint(Paint.FILTER_BITMAP_FLAG);
    // Legacy launchers often supply a transparent silhouette. Use a soft
    // two-tone backing instead of stretching the logo through empty corners.
    int[] red = new int[2], green = new int[2], blue = new int[2], count = new int[2];
    for (int i = 0; i < pixels.length; i++) {
      int sample = pixels[i];
      if ((sample >>> 24) < 210) continue;
      int half = (i / N - y0) * 2 < span ? 0 : 1;
      red[half] += Color.red(sample);
      green[half] += Color.green(sample);
      blue[half] += Color.blue(sample);
      count[half]++;
    }
    int[] colors = new int[2];
    for (int j = 0; j < 2; j++) {
      float gain = (j == 0 ? 1.06f : .82f) / Math.max(1, count[j]);
      colors[j] =
          Color.rgb(
              Math.min(255, (int) (red[j] * gain)),
              Math.min(255, (int) (green[j] * gain)),
              Math.min(255, (int) (blue[j] * gain)));
    }
    p.setShader(new LinearGradient(0, 0, N * .2f, N, colors[0], colors[1], Shader.TileMode.CLAMP));
    c.drawPaint(p);
    p.setShader(null);
    float scale = (float) N / span;
    c.scale(scale, scale);
    c.drawBitmap(original, -x0, -y0, p);
    return image;
  }

  void draw(Canvas c, Home home, String id, Bitmap original, float[] q, float g, float r, Paint p) {
    BitmapShader shader = cache.get(id);
    if (shader == null) {
      shader =
          new BitmapShader(make(home, id, original), Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
      cache.put(id, shader);
    }
    // Invert the rotation/reflection of the projected tile. The enclosing
    // projective Canvas matrix supplies perspective and exact rounded clipping.
    float ax = q[2] + q[4] - q[0] - q[6], ay = q[3] + q[5] - q[1] - q[7];
    float bx = q[6] + q[4] - q[0] - q[2], by = q[7] + q[5] - q[1] - q[3];
    float sign = ax * by - ay * bx < 0 ? -1 : 1;
    float u = ax + sign * by, v = ay - sign * bx;
    float scale = 2 * g / N / Math.max(.00001f, (float) Math.hypot(u, v));
    u *= scale;
    v *= scale;
    values[0] = u;
    values[1] = v;
    values[2] = -(u + v) * N / 2;
    values[3] = -sign * v;
    values[4] = sign * u;
    values[5] = sign * (v - u) * N / 2;
    values[8] = 1;
    local.setValues(values);
    shader.setLocalMatrix(local);
    p.setShader(shader);
    c.drawRoundRect(-g, -g, g, g, r, r, p);
    p.setShader(null);
  }
}
