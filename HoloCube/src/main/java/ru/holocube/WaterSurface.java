package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.WaterMotion.*;

import android.app.ActivityManager;
import android.graphics.*;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.List;

/** Refracting grid under a second polar mesh. Both use the same moving perimeter. */
final class WaterSurface {
  final Home h;
  final WaterMotion m;
  final Bitmap room;
  final int segments, grid, drops, light, tint, quality;
  final float bend;
  final float[] lens, film, x, y, cs, sn;
  final float[] reflected;
  final Paint reflection = new Paint(Paint.FILTER_BITMAP_FLAG);
  final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
  final TextPaint text = new TextPaint(Paint.ANTI_ALIAS_FLAG);
  final Path path = new Path(), pen = new Path();
  final RectF box = new RectF();
  final String[][] words;
  final float[] font;
  final String name;
  final boolean widgets;
  static final int[] COLORS = {
    0xfffdb751, 0xff677dff, 0xffdb58ff, 0xff25ffd3, 0xffa365ff, 0xff28dcff, 0xffff3263, 0xff91ceff
  };
  static final float TAU = (float) (2 * PI);
  static final int STRIPS = 7;

  WaterSurface(Home home, WaterMotion motion, List<String> titles, String appName) {
    h = home;
    m = motion;
    int choice = h.num("waterQuality", 0);
    if (choice == 0) {
      ActivityManager am = h.getSystemService(ActivityManager.class);
      choice = am.isLowRamDevice() || am.getMemoryClass() <= 96 ? 4 : m.width >= 1080 ? 3 : 2;
    }
    // Stored values 1..3 retain the meaning used by 0.22.
    quality = choice == 4 ? 0 : choice;
    segments = quality * 80 + 144;
    grid = quality * 10 + 14;
    drops = h.num("waterDrops", 75) * (quality * 6 + 22) / 100;
    bend = h.num("waterBend", 80) * .01f;
    tint = 185 - h.num("waterClear", 65) * 14 / 10;
    light = h.num("waterLight", 95) * 255 / 100;
    lens = new float[2 * (grid + 1) * (grid + 1)];
    film = new float[2 * (segments + 1) * (STRIPS + 1)];
    reflected = new float[2 * (segments + 1) * 3];
    x = new float[segments + 1];
    y = new float[segments + 1];
    cs = new float[segments + 1];
    sn = new float[segments + 1];
    for (int i = 0; i <= segments; i++) {
      cs[i] = (float) cos(TAU * i / segments);
      sn[i] = (float) sin(TAU * i / segments);
    }
    float scale = min(1, (quality * 224 + 288) / m.width);
    room =
        Bitmap.createBitmap(
            max(1, round(m.width * scale)),
            max(1, round(m.height * scale)),
            Bitmap.Config.ARGB_8888);
    h.wall(new Canvas(room), room.getWidth(), room.getHeight(), p);
    reflection.setColorFilter(
        new ColorMatrixColorFilter(
            new float[] {1.55f, 0, 0, 0, 0, 0, 1.65f, 0, 0, 0, 0, 0, 1.90f, 0, 0, 0, 0, 0, 1, 0}));
    text.setTextAlign(Paint.Align.CENTER);
    text.setTypeface(Typeface.create("sans-serif-medium", 0));
    text.setColor(Color.WHITE);
    text.setTextSize(min(h.dp(17), m.pitch * .37f));
    name =
        TextUtils.ellipsize(
                appName == null ? "" : appName, text, m.width * .74f, TextUtils.TruncateAt.END)
            .toString();
    widgets = titles.contains("Виджеты");
    words = new String[m.count][];
    font = new float[m.count];
    for (int i = 0; i < m.count; i++) {
      String title = titles.get(i);
      if (i >= 7 && title.length() > 11) {
        int split = title.indexOf(' ', max(0, title.length() / 2 - 4));
        if (split > 0) title = title.substring(0, split) + "\n" + title.substring(split + 1);
      }
      words[i] = title.split("\n", 2);
      text.setTextSize(100);
      float longest = 1;
      for (String line : words[i]) longest = max(longest, text.measureText(line));
      font[i] = max(.19f, min(.299f, 159 / longest));
      text.setTextSize(font[i] * 100);
      for (int j = 0; j < words[i].length; j++)
        if (i >= 7)
          words[i][j] =
              TextUtils.ellipsize(words[i][j], text, 166, TextUtils.TruncateAt.END).toString();
    }
  }

  static float sine(float a) {
    return (float) sin(a);
  }

  void fill(int color, int alpha) {
    p.setShader(null);
    p.setColor(color);
    p.setAlpha(max(0, min(255, alpha)));
    p.setStyle(Paint.Style.FILL);
  }

  void image(Canvas c, int skin, float u, float v, float r, int alpha) {
    if (r < .35f || alpha < 1) return;
    Bitmap b = h.waterAssets.get(skin);
    fill(0xffffffff, alpha);
    box.set(u - r, v - r, u + r, v + r);
    if (b != null) c.drawBitmap(b, null, box, p);
    else {
      p.setColor(COLORS[skin]);
      c.drawCircle(u, v, r, p);
    }
  }

  void draw(Canvas c, WaterMenu w, long now) {
    if (w.demo) {
      fill(Color.WHITE, 255);
      box.set(0, 0, m.width, m.height);
      c.drawBitmap(room, null, box, p);
      image(c, 5, w.ax, w.ay, w.originSize, 255);
      symbol(c, 3, w.ax, w.ay, w.originSize * .55f, 255);
    } else {
      c.drawColor((int) (m.stage * 65) << 24 | 0x020820);
      if (w.shortcut != null) {
        w.shortcut.setScaleX(1 + m.icon * .11f);
        w.shortcut.setScaleY(1 - m.icon * .085f);
      }
    }
    if (m.rx < .7f) return;
    float t = m.time * m.movement;
    int a = (int) (m.icon * 255);
    outline(w.ax, w.ay, t);
    tendrils(c, t, a);
    liquid(c, w, t, a);
    // Collapsing air pockets follow the same origin as the column of water.
    float nozzle = w.originSize * (.34f + .65f * (1 - m.open)) * m.icon;
    image(c, 7, w.ax, w.ay - nozzle * .42f, nozzle, (int) (a * .34f));
    spray(c, t, a, w.ax, w.ay);
    for (int i = 0; i < m.count; i++) {
      if (m.size[i] < 1) continue;
      float push = w.pressed == i ? .16f * ease((now - w.down) / 85f) : 0;
      bubble(c, i, t, push);
    }
    if (m.chosen >= 0) burst(c, m.chosen);
    float label = ease((w.ms - 680) / 290) * (1 - ease(w.out / .3f));
    if (label > 0) {
      text.setTextSize(min(h.dp(17), m.pitch * .37f));
      text.setAlpha((int) (label * 255));
      text.setShadowLayer(h.dp(6), 0, h.d, 0xff000617);
      c.drawText(name, m.cx, max(text.getTextSize() * 1.12f, m.cy - m.ry * 1.082f), text);
      text.clearShadowLayer();
    }
  }

  void outline(float ax, float ay, float t) {
    path.reset();
    float ux = (ax - m.shellX) / m.rx, uy = (ay - m.shellY) / m.ry;
    float distance = max(.001f, (float) hypot(ux, uy));
    ux /= distance;
    uy /= distance;
    for (int i = 0; i <= segments; i++) {
      float a = TAU * i / segments;
      float u = cs[i], v = sn[i];
      float ripple =
          m.pulse(
              (float) hypot(m.shellX + m.rx * u - m.waveX, m.shellY + m.ry * v - m.waveY)
                  / m.radius);
      // A low mode carries surface tension. Higher modes come forward during the splash.
      float lobe = sine(a * 7 + t * 1.8f + .64f * sine(4 * a - t));
      float wave =
          .044f * lobe
              + .026f * sine(a * 11 - t * 1.4f)
              + .022f * sine(5 * a + t)
              + .012f * sine(16 * a + t);
      float point = max(0, sine(7 * a + .56f * sine(4 * a - t) + t * .6f));
      float spike = point * point;
      spike *= spike;
      float r =
          1
              + wave * (.88f + .64f * m.swell)
              + spike * (.025f + .078f * m.swell)
              + .043f * m.movement * ripple
              + .011f * sine(3 * a + t * 2);
      if (m.count > 7) r += .107f * abs(sine(2 * a));
      float dot = u * ux + v * uy;
      float stretch = max(0, distance - r);
      float nozzle = 1 / (1 + (1 - dot) * (22 + 28 * stretch));
      // Pull the neck towards the source along a curve, keeping rounded shoulders.
      float along = stretch * nozzle * nozzle;
      float curve = (1 - nozzle) * along * .24f * sine(t * 1.8f);
      float thin = 1 - .40f * nozzle * min(1, stretch);
      float vx = u * r, vy = v * r;
      vx += (ux * dot * r - vx) * (1 - thin) + ux * along + uy * curve;
      vy += (uy * dot * r - vy) * (1 - thin) + uy * along - ux * curve;
      float dx = m.rx * vx, dy = m.ry * vy;
      x[i] = m.shellX + dx;
      y[i] = m.shellY + dy;
      if (i == 0) path.moveTo(x[i], y[i]);
      else path.lineTo(x[i], y[i]);
      // Vary the local film thickness and tangent as the highlights migrate around the lip.
      float thickness = .40f + .086f * sine(6 * a + t * 2) + .045f * sine(12 * a - t);
      for (int k = 0; k <= STRIPS; k++) {
        float q = 1 - k / (float) STRIPS;
        float offset = q * thickness;
        float turn = q * .034f * sine(5 * a + t + q);
        int j = 2 * (k * (segments + 1) + i);
        film[j] = x[i] - dx * offset - dy * turn;
        film[j + 1] = y[i] - dy * offset + dx * turn;
      }
    }
    path.close();
  }

  // Stretch a small volume out of the rim. Its neck narrows as the tip gathers mass.
  void tendrils(Canvas c, float t, int alpha) {
    for (int j = 0; j < 8; j++) {
      int i = (int) ((.038f + j * .125f) * segments);
      float k = .5f + .5f * sine(t * 1.62f + j * 2.472f);
      float factor = (.15f + .85f * k) * (.56f + 1.2f * m.swell) * m.open;
      float len = m.rx * factor * .255f;
      float r = m.rx * (.018f + .027f * k) * ease(factor * 2.7f);
      if (r < .25f || len < 1 || (j == 5 || j == 6) && abs(x[i] - m.cx) < .28f * m.width) continue;
      float side = r * .47f * sine(t + j);
      c.save();
      c.translate(x[i], y[i]);
      c.rotate(360f * i / segments);
      pen.reset();
      pen.moveTo(-r, -r * 2.2f);
      pen.cubicTo(r, -r * 1.04f, len * .58f, side - r * .21f, len, side - r * .78f);
      pen.lineTo(len, side + r * .78f);
      pen.cubicTo(len * .58f, side + r * .21f, r, r * 1.04f, -r, r * 2.2f);
      pen.close();
      fill(0xff91c6f5, alpha * light / 315);
      pixelScale.setScale(r, r);
      neckShader.setLocalMatrix(pixelScale);
      p.setShader(neckShader);
      c.drawPath(pen, p);
      image(c, 7, len, side, r, alpha);
      c.restore();
    }
  }

  final int[] neck = {0xff9bcbff, 0xffedfaff, 0xff1b4587, 0xff7ecbff, 0xfff2be91};
  final Matrix pixelScale = new Matrix();
  final LinearGradient neckShader =
      new LinearGradient(0, -1, 0, 1, neck, null, Shader.TileMode.CLAMP);

  void liquid(Canvas c, WaterMenu menu, float t, int alpha) {
    c.save();
    c.clipPath(path);
    if (!menu.drawRefraction(c) && bend > 0) {
      int index = 0;
      for (int j = 0; j <= grid; j++) {
        float v = m.height * j / grid;
        for (int i = 0; i <= grid; i++) {
          float u = m.width * i / grid;
          float nx = (u - m.shellX) / m.rx, ny = (v - m.shellY) / m.ry;
          float d2 = nx * nx + ny * ny, du = 0, dv = 0;
          if (d2 < 2.25f) {
            float dist = (float) hypot(u - m.waveX, v - m.waveY) / m.radius;
            float pressure = m.pulse(dist);
            float k = bend * m.rx * max(0, min(1, (2.25f - d2) * 1.6f));
            float z = .072f + .047f * sine(10 * d2 - t * 2) + .045f * pressure;
            du =
                k
                    * (nx * z
                        + .027f * sine(8 * ny + 3 * nx + t)
                        + pressure * (u - m.waveX) / m.radius * .07f);
            dv =
                k
                    * (ny * z
                        + .033f * sine(7 * nx + ny * 4 - t)
                        + pressure * (v - m.waveY) / m.radius * .07f);
          }
          lens[index++] = u + du;
          lens[index++] = v + dv;
        }
      }
      fill(Color.WHITE, (int) (alpha * .90f * m.open));
      c.drawBitmapMesh(room, grid, grid, lens, 0, null, 0, p);
    }
    fill(0xff093a7b, alpha * tint / 255);
    c.drawPath(path, p);
    if (m.wave >= 0 && m.wave < .86f) {
      float wave = m.wave * 3.8f * m.radius;
      for (int i = 0; i < 3; i++) {
        fill(0xff9beaff, (int) ((1 - ease(m.wave / .86f)) * (115 - 30 * i) * m.movement));
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(h.d * (1 + i * 1.3f));
        c.drawCircle(m.waveX, m.waveY, max(0, wave - i * m.pitch * .14f), p);
      }
    }
    c.restore();
    Bitmap rim = h.waterAssets.get(8);
    if (rim != null) {
      fill(Color.WHITE, alpha * light / 255);
      c.drawBitmapMesh(rim, segments, STRIPS, film, 0, null, 0, p);
      // The narrow, curved band reflects the room upside down. The unwarped
      // label layer remains independent of both the reflection and refraction.
      reflection.setAlpha(alpha * light / 1280);
      System.arraycopy(film, 2 * (segments + 1) * (STRIPS - 3), reflected, 0, reflected.length);
      c.drawBitmapMesh(room, segments, 2, reflected, 0, null, 0, reflection);
    }
    fill(0xffc5f4ff, alpha * light / 395);
    p.setStyle(Paint.Style.STROKE);
    p.setStrokeWidth(max(.7f, m.rx * .0042f));
    c.drawPath(path, p);
  }

  void spray(Canvas c, float t, int alpha, float ax, float ay) {
    float expand = m.open * (1 + .18f * m.swell);
    for (int i = 0; i < drops; i++) {
      float f = (i * .618034f) % 1, a = TAU * f + .045f * sine(i + t);
      float speed = t * (.66f + i % 4 * .18f);
      float k = (i % 3 == 0 ? .76f : 1.12f) + .085f * sine(i * 51 + speed);
      float u = m.shellX + m.rx * (float) cos(a) * k;
      float v = m.shellY + m.ry * sine(a) * k + .042f * m.rx * sine(i * 7 + speed);
      float r =
          m.radius * (.012f + .036f * ((i * .754f) % 1)) * (.9f + .24f * sine(speed + i)) * expand;
      float drift = ease((m.progress - .12f - f * .22f) / .65f);
      float avoid = ease((v - m.height * .072f) / (m.height * .064f));
      image(c, 7, mix(u, ax, drift), mix(v, ay, drift), r, (int) (alpha * avoid));
    }
  }

  void bubble(Canvas c, int i, float t, float push) {
    float r = m.size[i], u = m.x[i], v = m.y[i];
    int skin = min(7, i), alpha = round(255 * ease(r / m.pitch));
    float wet = .018f * m.movement * sine(2.2f * t + i * 9);
    c.save();
    c.translate(u, v);
    c.scale(1 + push * .58f + wet, 1 - push - wet);
    fill(0xff02091e, alpha / 2);
    c.drawCircle(0, r * .054f, r * 1.02f, p);
    // A faint inverted patch of the actual backdrop inside each spherical lens.
    c.save();
    pen.reset();
    pen.addCircle(0, 0, .974f * r, Path.Direction.CW);
    c.clipPath(pen);
    c.scale(-.45f, -.45f);
    box.set(-u, -v, m.width - u, m.height - v);
    reflection.setAlpha(alpha * light / 830);
    c.drawBitmap(room, null, box, reflection);
    c.restore();
    image(c, skin, 0, 0, r, alpha);
    // Narrow travelling glints on the curved side facing the ceiling light.
    fill(0xffd3f8ff, light * alpha / 460);
    c.drawOval(-r * .48f, -r * .80f, -r * .33f, -r * .74f, p);
    fill(Color.WHITE, light * alpha / 340);
    p.setStyle(Paint.Style.STROKE);
    p.setStrokeWidth(max(.75f, r * .018f));
    c.drawArc(-r * .93f, -r * .93f, r * .93f, r * .93f, 200 + 32 * sine(t + i * 7), 19, false, p);
    c.restore();
    float opacity = ease((r / m.pitch - .43f) / .53f);
    if (opacity <= 0) return;
    int ink = (int) (255 * opacity);
    int lines = words[i].length;
    symbol(c, i, u, v - r * (lines == 1 ? .24f : .34f), r * .267f, ink);
    text.setTextSize(r * max(.256f, font[i]));
    text.setTextScaleX(min(1, font[i] / .256f));
    text.setAlpha(ink);
    text.setShadowLayer(r * .065f, 0, r * .02f, 0xff020318);
    for (int j = 0; j < lines; j++)
      c.drawText(
          words[i][j],
          u,
          v + r * (lines == 1 ? .363f : .206f) + j * text.getTextSize() * 1.07f,
          text);
    text.clearShadowLayer();
    text.setTextScaleX(1);
  }

  void symbol(Canvas c, int i, float x, float y, float r, int alpha) {
    c.save();
    c.translate(x, y);
    pen.reset();
    switch (i) {
      case 0:
        pen.addCircle(0, 0, 1, Path.Direction.CW);
        line(0, -.05f, 0, .52f);
        line(0, -.54f, 0, -.50f);
        break;
      case 1:
        line(-1, -.43f, 1, -.43f);
        line(1, -.43f, .57f, -.86f);
        line(1, -.43f, .57f, 0);
        line(1, .43f, -1, .43f);
        line(-1, .43f, -.57f, .86f);
        line(-1, .43f, -.57f, 0);
        break;
      case 2:
        pen.moveTo(-1, .8f);
        pen.quadTo(-1, -.4f, .21f, -.5f);
        pen.lineTo(.21f, -.97f);
        pen.lineTo(1.12f, -.12f);
        pen.lineTo(.21f, .62f);
        pen.lineTo(.21f, .18f);
        pen.quadTo(-.56f, .17f, -1, .8f);
        break;
      case 3:
        line(0, -1, 0, 1);
        line(-1, 0, 1, 0);
        break;
      case 4:
        line(-.88f, 0, .88f, 0);
        break;
      case 5:
        pen.moveTo(-1, 0);
        pen.quadTo(-1, -.62f, -.46f, -.62f);
        pen.lineTo(.92f, -.62f);
        line(.92f, -.62f, .54f, -1);
        line(.92f, -.62f, .54f, -.24f);
        pen.moveTo(1, 0);
        pen.quadTo(1, .62f, .46f, .62f);
        pen.lineTo(-.92f, .62f);
        line(-.92f, .62f, -.54f, .24f);
        line(-.92f, .62f, -.54f, 1);
        break;
      case 6:
        line(-.94f, -.6f, .94f, -.6f);
        line(-.26f, -.94f, .26f, -.94f);
        pen.moveTo(-.71f, -.57f);
        pen.lineTo(-.56f, .9f);
        pen.lineTo(.56f, .9f);
        pen.lineTo(.71f, -.57f);
        line(-.2f, -.21f, -.2f, .52f);
        line(.2f, -.21f, .2f, .52f);
        break;
      case 7:
        if (widgets) {
          for (int j = 0; j < 4; j++) {
            float u = j % 2 - .85f, v = j / 2 - .85f;
            pen.moveTo(u, v);
            pen.lineTo(u + .7f, v);
            pen.lineTo(u + .7f, v + .7f);
            pen.lineTo(u, v + .7f);
            pen.close();
          }
          break;
        }
      default:
        line(-.76f, .76f, .76f, -.76f);
        line(.76f, -.76f, -.58f, -.76f);
        line(.76f, -.76f, .76f, .58f);
    }
    // Oreo HWUI caches a path at its untransformed bounds. Build the glyph
    // in pixels before rasterization so it never enlarges a two-pixel mask.
    pixelScale.setScale(r, r);
    pen.transform(pixelScale);
    p.setStrokeJoin(Paint.Join.ROUND);
    p.setStrokeCap(Paint.Cap.ROUND);
    for (int j = 2; j >= 0; j--) {
      fill(j == 0 ? Color.WHITE : COLORS[min(i, 7)], j == 0 ? alpha : alpha / (j * 3));
      p.setStyle(Paint.Style.STROKE);
      p.setStrokeWidth(r * (.16f + j * .17f));
      c.drawPath(pen, p);
    }
    c.restore();
  }

  void line(float x, float y, float u, float v) {
    pen.moveTo(x, y);
    pen.lineTo(u, v);
  }

  void burst(Canvas c, int i) {
    float t = m.pop;
    if (t >= 1) return;
    float radius = m.pitch * (.84f + 1.2f * t), u = m.waveX, v = m.waveY;
    int rgb = COLORS[min(i, 7)];
    float flash = sine(t * (float) PI);
    fill(rgb, (int) (234 * flash));
    p.setShader(
        new RadialGradient(
            u,
            v,
            radius,
            new int[] {0xffffffff, rgb, rgb & 0xffffff},
            new float[] {0, .46f, 1},
            Shader.TileMode.CLAMP));
    c.drawCircle(u, v, radius, p);
    for (int j = 0; j < 16; j++) {
      float dx = sine(j * 2.4f), dy = (float) cos(j * 2.4f);
      float d = radius * (.59f + .059f * (j % 6));
      fill(0xffffddff, (int) (140 * flash));
      p.setStrokeWidth(.025f * m.pitch);
      float base = d * (.78f + .13f * sine(j * 11));
      c.drawLine(u + base * dx, v + base * dy, u + d * dx, v + d * dy, p);
    }
    fill(rgb, (int) (105 * flash));
    p.setStyle(Paint.Style.STROKE);
    p.setStrokeWidth(m.pitch * .065f);
    c.drawCircle(u, v, radius * .76f, p);
    for (int j = 0; j < drops; j++) {
      float angle = j * 2.4f;
      float d = m.pitch * (.8f + (1 - (1 - t) * (1 - t)) * (.56f + (j % 8) * .16f));
      float a = u + d * sine(angle), b = v + d * (float) cos(angle) + m.pitch * t * t * .62f;
      float r = m.pitch * (.047f + .03f * (j % 4)) * (1 - t * t);
      c.save();
      c.translate(a, b);
      c.rotate(-angle * 57.296f);
      c.scale(.75f, 1 + 1.2f * (1 - t));
      image(c, min(i, 7), 0, 0, r, (int) (255 * (1 - ease(t * t))));
      c.restore();
    }
  }
}
