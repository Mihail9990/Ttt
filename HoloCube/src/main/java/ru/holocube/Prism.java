package ru.holocube;

import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

final class Prism extends View {
  final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
  final Path path = new Path();
  final int accent;

  Prism(Home home) {
    super(home);
    accent = home.tint();
  }

  static GradientDrawable glass(Home h, int top, int bottom, int stroke, int radius) {
    GradientDrawable g =
        new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[] {top, bottom});
    g.setCornerRadius(h.dp(radius));
    g.setStroke(h.dp(1), stroke);
    return g;
  }

  void face(Canvas c, int color, float... corners) {
    path.reset();
    path.moveTo(corners[0], corners[1]);
    for (int i = 2; i < corners.length; i += 2) path.lineTo(corners[i], corners[i + 1]);
    path.close();
    paint.setColor(color);
    paint.setStyle(Paint.Style.FILL);
    c.drawPath(path, paint);
    paint.setStyle(Paint.Style.STROKE);
    paint.setColor(accent);
    paint.setStrokeWidth(.9f);
    c.drawPath(path, paint);
  }

  protected void onDraw(Canvas c) {
    c.scale(getWidth() / 44f, getHeight() / 44f);
    face(c, 0x654482dd, 6, 12, 22, 4, 38, 12, 22, 20);
    face(c, 0x703961a4, 6, 12, 22, 20, 22, 37, 6, 29);
    face(c, 0x90132244, 22, 20, 38, 12, 38, 29, 22, 37);
    paint.setAlpha(150);
    c.drawLine(14, 16, 14, 33, paint);
    c.drawLine(30, 16, 30, 33, paint);
    c.drawLine(6, 20, 22, 28, paint);
    c.drawLine(22, 28, 38, 20, paint);
    c.drawLine(14, 8, 30, 16, paint);
    c.drawLine(14, 16, 30, 8, paint);
    paint.setStyle(Paint.Style.FILL);
    paint.setColor(Color.WHITE);
    c.drawCircle(22, 20, 1.8f, paint);
    paint.setColor(accent);
    c.drawOval(13, 39, 31, 41, paint);
  }
}
