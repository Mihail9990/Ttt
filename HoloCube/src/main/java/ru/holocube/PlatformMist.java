package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;

final class PlatformMist {
  private static final int[] COLORS = {
    0, 0xff49dbff, 0xffc099ff, 0xff75ffcd, 0xffffc36b, 0xffe3f6ff
  };
  private final Mist mist = new Mist();
  private final Bitmap layer = Bitmap.createBitmap(Mist.W, Mist.H, Bitmap.Config.ARGB_8888);
  private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
  private final RectF bounds = new RectF();

  final Spiral spiral = new Spiral();
  final Path ribbon = new Path();
  private final Matrix transform = new Matrix();
  private LinearGradient fadeOut;
  private int tint;

  private void streams(Canvas c, Scene s, int rgb, int density, int brightness, int swirl) {
    float height = s.B - s.boundary.bottomAt(s.X);
    if (height <= 0 || height > s.H) return;
    float width = min(s.S * .9f, s.R * .75f);
    paint.setStyle(Paint.Style.STROKE);
    paint.setStrokeCap(Paint.Cap.ROUND);
    paint.setColor(rgb);
    if (fadeOut == null || tint != rgb) {
      tint = rgb;
      fadeOut =
          new LinearGradient(
              0,
              0,
              0,
              1,
              new int[] {rgb & 0xffffff, rgb, rgb, rgb & 0xffffff},
              new float[] {0, .08f, .88f, 1},
              Shader.TileMode.CLAMP);
    }
    transform.setScale(1, height);
    transform.postTranslate(0, s.B - height);
    fadeOut.setLocalMatrix(transform);
    paint.setShader(fadeOut);
    float light = density * .05f * brightness / 30f;
    float fade = min(1, height / (s.S * .45f));
    for (int side = -1; side <= 1; side += 2) {
      for (int line = -6; line <= 6; line++) {
        float strand = line / 6f;
        ribbon.rewind();
        for (int k = 0; k <= 48; k++) {
          float z = k / 48f;
          float x = s.X + width * spiral.x(z, side, strand, swirl * .01f, mist.twist);
          float y = s.B - height * z;
          if (k == 0) ribbon.moveTo(x, y);
          else ribbon.lineTo(x, y);
        }
        float weight = (1 - abs(strand) * .65f) * fade;
        paint.setStrokeWidth(width * .105f);
        paint.setAlpha(min(36, round(8 * light * weight)));
        c.drawPath(ribbon, paint);
        paint.setStrokeWidth(max(.5f, width * (line % 3 == 0 ? .014f : .006f)));
        paint.setAlpha(min(183, round(62 * light * weight)));
        c.drawPath(ribbon, paint);
      }
    }
    paint.setShader(null);
    paint.setStyle(Paint.Style.FILL);
  }

  void draw(Canvas c, Scene s, float dt) {
    Home h = s.h;
    int density = h.num("mistDensity", 20), brightness = h.num("mistBrightness", 30);
    int swirl = h.num("mistSwirl", 20), dust = h.num("mistDust", 25);
    int choice = h.num("mistColor", 0);
    int rgb = choice == 0 ? s.color : COLORS[choice];
    float before = mist.time;
    mist.advance(s.rot, dt, h.num("mistSpeed", 25), h.on("mistTwist"));
    spiral.advance(mist.time - before, mist.twist * dt * 12);
    if (brightness == 0 || s.S <= 0 || s.R <= 0) return;
    boolean helix = h.num("mistStyle", 0) == 0;
    if (helix && density > 0) streams(c, s, rgb, density, brightness, swirl);
    if (density > 0 && !helix) {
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
      float u =
          (float) (.61 * sin(seed) + .002 * swirl * sin(seed * 3 + z * 6 + mist.time))
              + mist.twist * z * .24f;
      if (helix) u = spiral.x(z, i % 2 == 0 ? 1 : -1, (float) sin(seed), swirl * .01f, mist.twist);
      float x = s.X + min(s.S * .90f, s.R * .68f) * u;
      float top = s.boundary.bottomAt(x);
      if (top == -Float.MAX_VALUE || top >= s.B) continue;
      float fade = 4 * z * (1 - z);
      paint.setAlpha(
          min(220, round(brightness * fade * (1.9f + (float) sin(seed + mist.time * 5)))));
      c.drawCircle(x, s.B - z * (s.B - top), s.d * (.35f + .32f * (i % 7) / 6), paint);
    }
  }
}
