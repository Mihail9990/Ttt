package ru.holocube;

import android.graphics.*;
import android.graphics.drawable.*;
import android.view.View;

final class SettingsArt extends View {
  final int id, theme;
  final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
  final Path path = new Path();
  final int accent;

  static int accent(int theme) {
    return theme == 0 ? 0xff59f6ff : theme == 1 ? 0xff8cd6ff : 0xffce9bff;
  }

  static GradientDrawable card(Home h, int theme) {
    return Prism.glass(
        h,
        theme == 0 ? 0xe11a4863 : theme == 1 ? 0xff2e3239 : 0xf339286a,
        theme == 0 ? 0xef06182c : theme == 1 ? 0xff17191d : 0xee121539,
        theme == 0 ? 0xb465dafa : theme == 1 ? 0x605d6878 : 0xc59d83ff,
        theme == 1 ? 14 : 18);
  }

  static Drawable background(Home h, int theme, boolean overlay, int w, int height) {
    int[] colors =
        theme == 0
            ? new int[] {0x68021732, 0x65001832, 0xf6021528}
            : theme == 1
                ? new int[] {0xff16181b, 0xff07090c, 0xff101319}
                : new int[] {0xff19123d, 0xff252064, 0xff080925};
    if (overlay) for (int i = 0; i < 3; i++) colors[i] = (colors[i] & 0xffffff) | 0xd5000000;
    GradientDrawable tint = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, colors);
    if (theme != 0 || overlay) return tint;
    // Downsample once per opening, then filter when painting the glass.
    Bitmap b = Bitmap.createBitmap(96, Math.max(1, 96 * height / w), Bitmap.Config.ARGB_8888);
    h.wall(new Canvas(b), b.getWidth(), b.getHeight(), new Paint(7));
    // Two small separable blur passes soften edges before scaling to the display.
    int bw = b.getWidth(), bh = b.getHeight();
    int[] src = new int[bw * bh], tmp = new int[bw * bh];
    b.getPixels(src, 0, bw, 0, 0, bw, bh);
    for (int pass = 0; pass < 2; pass++) {
      int stride = pass == 0 ? 1 : bw;
      for (int i = 0; i < src.length; i++) {
        int pos = pass == 0 ? i % bw : i / bw;
        int a = src[pos == 0 ? i : i - stride],
            mid = src[i],
            z = src[pos + 1 == (pass == 0 ? bw : bh) ? i : i + stride];
        tmp[i] = ((a >>> 2) & 0x3f3f3f3f) + ((mid >>> 1) & 0x7f7f7f7f) + ((z >>> 2) & 0x3f3f3f3f);
      }
      int[] swap = src;
      src = tmp;
      tmp = swap;
    }
    b.setPixels(src, 0, bw, 0, 0, bw, bh);
    BitmapDrawable bg = new BitmapDrawable(h.getResources(), b);
    bg.setFilterBitmap(true);
    return new LayerDrawable(new Drawable[] {bg, tint});
  }

  SettingsArt(Home h, int id, int theme) {
    super(h);
    this.id = id;
    this.theme = theme;
    accent = accent(theme);
    if (theme != 1) {
      setLayerType(View.LAYER_TYPE_SOFTWARE, null);
      p.setShadowLayer(5, 0, 0, theme == 2 ? 0xaeb755ff : 0xa344e8ff);
    }
    p.setStrokeCap(Paint.Cap.ROUND);
    p.setStrokeJoin(Paint.Join.ROUND);
    p.setStrokeWidth(3f);
    p.setShader(
        new LinearGradient(
            9,
            3,
            49,
            58,
            new int[] {
              0xfff4ffff,
              theme == 2 ? 0xffd771ff : theme == 1 ? 0xffb6c0d0 : accent,
              theme == 2 ? 0xff877bff : theme == 1 ? 0xff547593 : 0xff089fc9,
              0xff80ffff
            },
            null,
            Shader.TileMode.CLAMP));
  }

  void poly(Canvas c, float... xy) {
    path.reset();
    path.moveTo(xy[0], xy[1]);
    for (int i = 2; i < xy.length; i += 2) path.lineTo(xy[i], xy[i + 1]);
    c.drawPath(path, p);
  }

  void box(Canvas c, float x, float y, float w, float h, float radius) {
    p.setAlpha(85);
    p.setStyle(Paint.Style.FILL);
    c.drawRoundRect(x, y, x + w, y + h, radius, radius, p);
    p.setStyle(Paint.Style.STROKE);
    p.setAlpha(255);
    c.drawRoundRect(x, y, x + w, y + h, radius, radius, p);
  }

  protected void onDraw(Canvas c) {
    c.scale(getWidth() / 64f, getHeight() / 64f);
    p.setStyle(Paint.Style.STROKE);
    switch (id) {
      case 0:
        poly(c, 32, 5, 56, 18, 56, 45, 32, 58, 8, 45, 8, 18, 32, 5);
        poly(c, 8, 18, 32, 31, 56, 18);
        poly(c, 32, 31, 32, 58);
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(80);
        poly(c, 8, 18, 32, 5, 56, 18, 32, 31, 8, 18);
        p.setAlpha(255);
        break;
      case 1:
        for (int i = 0; i < 2; i++) {
          c.drawArc(9, 9, 55, 55, 190, 146, false, p);
          poly(c, 41, 21, 54, 23, 55, 10);
          c.rotate(180, 32, 32);
        }
        break;
      case 2:
        for (int i = 0; i < 3; i++) c.drawOval(5 + i * 7, 26 + i * 2, 59 - i * 7, 45 - i * 2, p);
        c.drawArc(5, 34, 59, 53, 0, 180, false, p);
        poly(c, 5, 35, 5, 44);
        poly(c, 59, 35, 59, 44);
        p.setAlpha(150);
        poly(c, 22, 35, 14, 10);
        poly(c, 42, 35, 50, 10);
        p.setAlpha(255);
        break;
      case 3:
        c.drawArc(15, 7, 49, 41, 125, 290, false, p);
        poly(c, 22, 38, 25, 45, 39, 45, 42, 38);
        poly(c, 26, 51, 38, 51);
        poly(c, 29, 57, 35, 57);
        poly(c, 32, 44, 32, 29);
        poly(c, 26, 24, 32, 30, 38, 24);
        break;
      case 4:
        for (int i = 0; i < 9; i++) box(c, 8 + i % 3 * 18, 8 + i / 3 * 18, 12, 12, 3);
        break;
      case 5:
        poly(c, 13, 16, 46, 16);
        poly(c, 39, 9, 46, 16, 39, 23);
        path.reset();
        path.moveTo(24, 55);
        path.lineTo(10, 38);
        path.quadTo(8, 30, 16, 33);
        path.lineTo(22, 39);
        path.lineTo(22, 24);
        path.cubicTo(22, 17, 30, 17, 30, 24);
        path.lineTo(30, 34);
        path.cubicTo(37, 27, 40, 34, 45, 34);
        path.quadTo(56, 34, 47, 55);
        path.close();
        c.drawPath(path, p);
        break;
      case 6:
        box(c, 6, 10, 52, 44, 7);
        poly(c, 8, 46, 23, 29, 35, 42, 43, 35, 56, 49);
        c.drawCircle(41, 22, 5, p);
        break;
      case 7:
        box(c, 4, 37, 56, 13, 6);
        for (int i = 0; i < 3; i++) box(c, 9 + i * 18, 15, 11, 15, 4);
        break;
      case 9:
        path.reset();
        path.moveTo(30, 6);
        path.cubicTo(26, 19, 11, 27, 11, 39);
        path.cubicTo(11, 64, 49, 64, 49, 39);
        path.cubicTo(49, 27, 34, 18, 30, 6);
        c.drawPath(path, p);
        c.drawArc(19, 28, 42, 50, 95, 80, false, p);
        c.drawCircle(51, 15, 6, p);
        break;
      default:
        c.drawCircle(32, 32, 17, p);
        c.drawCircle(32, 32, 7, p);
        p.setStrokeWidth(6);
        for (int i = 0; i < 8; i++) {
          poly(c, 32, 9, 32, 14);
          c.rotate(45, 32, 32);
        }
        p.setStrokeWidth(3f);
    }
  }
}
