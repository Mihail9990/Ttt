package ru.holocube;

import android.graphics.*;
import static java.lang.Math.*;

final class PlatformMist {
  private static final int[] COLORS = {0, 0xff49dbff, 0xffc099ff, 0xff75ffcd, 0xffffc36b, 0xffe3f6ff};
  private final Mist mist = new Mist();
  private final Bitmap layer = Bitmap.createBitmap(Mist.W, Mist.H, Bitmap.Config.ARGB_8888);
  private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
  private final RectF bounds = new RectF();

  void draw(Canvas c, Scene s, float dt) {
    Home h = s.h;
    int density = h.num("mistDensity", 20), brightness = h.num("mistBrightness", 30);
    int swirl = h.num("mistSwirl", 20), dust = h.num("mistDust", 25);
    int choice = h.num("mistColor", 0);
    int rgb = choice == 0 ? s.color : COLORS[choice];
    mist.advance(s.rot, dt, h.num("mistSpeed", 25), h.on("mistTwist"));
    if (brightness == 0 || s.S <= 0 || s.R <= 0) return;
    if (density > 0) {
      mist.render(s.boundary, s.X, s.B, s.R, s.S, rgb, density, brightness, swirl);
      if (mist.height > 1) {
        layer.setPixels(mist.pixels, 0, Mist.W, 0, 0, Mist.W, Mist.H);
        bounds.set(s.X - mist.half, s.B - mist.height, s.X + mist.half, s.B);
        paint.setAlpha(255);
        c.drawBitmap(layer, null, bounds, paint);
      }
    }
    paint.setColor(rgb);
    for (int i = 0; i < dust * 2; i++) {
      double seed = i * 2.399963;
      float z = (float) ((i * .75487767 + mist.time * (.32 + .18 * sin(seed))) % 1);
      float u = (float) (.61 * sin(seed) + .002 * swirl * sin(seed * 3 + z * 6 + mist.time))
          + mist.twist * z * .24f;
      float x = s.X + min(s.S * .90f, s.R * .68f) * u;
      float top = s.boundary.bottomAt(x);
      if (top == -Float.MAX_VALUE || top >= s.B) continue;
      float fade = 4 * z * (1 - z);
      paint.setAlpha(min(220, round(brightness * fade * (1.9f + (float) sin(seed + mist.time * 5)))));
      c.drawCircle(x, s.B - z * (s.B - top), s.d * (.35f + .32f * (i % 7) / 6), paint);
    }
  }
}
