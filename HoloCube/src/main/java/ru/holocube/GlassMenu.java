package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.GlassLayout.*;
import static ru.holocube.WaterMotion.*;

import android.graphics.*;
import android.text.*;

/** Glass rendering and rotation only. WaterMenu owns the action lifecycle for all styles. */
final class GlassMenu {
  final WaterMenu menu;
  final GlassLayout g;
  final ArcMenu arc;
  final PlateGlass plates;
  final Paint ink = new Paint(3);
  final TextPaint text = new TextPaint(3);
  final Path path = new Path();
  final RectF oval = new RectF();
  final int cyan = 0xff67f4ff;
  final float d, light, depth, magnet, inertia;
  final String title;
  final String[][] labels;
  final Bitmap room, icon;
  final LinearGradient glass;
  final RadialGradient glow =
      new RadialGradient(0, 0, 1, 0xff51eaff, 0x0051eaff, Shader.TileMode.CLAMP);
  final float dust, fog, rate, haze;
  float lastX, lastY;
  long lastMove, lastFrame;
  boolean held;

  GlassMenu(WaterMenu menu, int style, String title) {
    this.menu = menu;
    Home h = menu.h;
    this.title = title == null ? "" : title;
    d = menu.s.d;
    light = h.num("glassLight", 75) * .01f;
    depth = h.num("glassDepth", 65) * .01f;
    magnet = h.num("glassMagnet", 65) * .01f;
    inertia = h.num("glassInertia", 55) * .01f;
    dust = h.num("arcDust", 35);
    fog = h.num("arcMist", 30) * .01f;
    haze = h.num("arcBrightness", 45) * .01f;
    rate = h.num("arcSpeed", 30) * .001f;
    g = new GlassLayout(style, menu.actions.size(), menu.s.W, menu.s.H, h.num("waterSize", 95),
        menu.ax, menu.ay, menu.originSize, d, menu.demo,
        !menu.demo && menu.key.startsWith("C") ? h.num("grid", 3) : 0,
        menu.s.X, menu.s.Y, menu.s.B - menu.s.R * .33f - 6 * d);
    arc = style == ARC ? new ArcMenu(this) : null;
    plates = style == PLATES ? new PlateGlass(this) : null;
    int alpha = 225 - h.num("glassClear", 60) * 16 / 10;
    glass =
        new LinearGradient(
            0,
            -1,
            0,
            1,
            new int[] {
              alpha << 24 | 0x4789ad,
              alpha << 24 | 0x0b3554,
              alpha << 24 | 0x071a37,
              alpha << 24 | 0x226d88
            },
            new float[] {0, .21f, .78f, 1},
            Shader.TileMode.CLAMP);
    icon = h.icons.get(menu.id);
    text.setTextAlign(Paint.Align.CENTER);
    text.setTypeface(Typeface.create("sans-serif-condensed", style == WHEEL ? Typeface.BOLD : Typeface.NORMAL));
    ink.setStrokeCap(Paint.Cap.ROUND);
    ink.setStrokeJoin(Paint.Join.ROUND);
    labels = new String[g.n][];
    for (int i = 0; i < g.n; i++) {
      String label = menu.titles.get(i);
      if (i == 0 && style != PLATES) label = "О\nприложении";
      if (i == 1) label = "Переместить";
      if (i == 6 && style != PLATES) label = "Удалить";
      if (style == PLATES && i == 4) label = label.replace('\n', ' ');
      if (i >= 7) label = label.replace('\n', ' ');
      if (style == ARC && i < 7)
        label = new String[] {"Сведения", "Перенести", "Поделиться", "На стол",
            "Убрать", "Заменить", "Удалить"}[i];
      labels[i] = label.split("\n");
    }
    if (style != WHEEL || h.num("room", 0) == 7) room = null;
    else {
      room =
          Bitmap.createBitmap(
              max(1, round(menu.s.W / 3)), max(1, round(menu.s.H / 3)), Bitmap.Config.ARGB_8888);
      h.wall(new Canvas(room), room.getWidth(), room.getHeight(), new Paint(3));
    }
  }

  void down(float x, float y, long now) {
    lastX = x;
    lastY = y;
    lastMove = now;
    held = true;
    g.velocity = 0;
  }

  void move(float x, float y, long now) {
    if (g.style == PLATES || menu.ms < (arc == null ? 480 : 650) || g.hit(menu.pressX, menu.pressY) < 0) return;
    g.move(g.delta(lastX, lastY, x, y), (now - lastMove) * .001f);
    lastX = x;
    lastY = y;
    lastMove = now;
  }

  void release(long now) {
    held = false;
    g.velocity *= now - lastMove > 100 ? 0 : inertia * 1.4f;
  }

  void fill(int color) {
    ink.setColor(color);
    ink.setStyle(Paint.Style.FILL);
  }

  void line(int color, float width) {
    ink.setColor(color);
    ink.setStyle(Paint.Style.STROKE);
    ink.setStrokeWidth(width);
  }

  void halo(Canvas c, float x, float y, float w, float h, int alpha) {
    c.save();
    c.translate(x, y);
    c.scale(w, h);
    fill(-1);
    ink.setAlpha(alpha);
    ink.setShader(glow);
    c.drawCircle(0, 0, 1, ink);
    ink.setShader(null);
    c.restore();
  }

  final Matrix matrix = new Matrix();

  void pane(Canvas c, float x, float y, float half, boolean active) {
    if (room != null && arc == null) {
      c.save();
      c.clipPath(path);
      c.scale(1.055f, 1.055f, x, y);
      oval.set(0, 0, menu.s.W, menu.s.H);
      fill(0x99ffffff);
      c.drawBitmap(room, null, oval, ink);
      c.restore();
    }
    matrix.setScale(1, half);
    matrix.postTranslate(0, y);
    glass.setLocalMatrix(matrix);
    fill(-1);
    ink.setShader(glass);
    c.drawPath(path, ink);
    ink.setShader(null);
    if (active) {
      fill(0x6034e8ff);
      c.drawPath(path, ink);
    }
    line(cyan, (active ? 6 : 3) * d);
    ink.setAlpha(round(light * (active ? 100 : 40)));
    c.drawPath(path, ink);
    line(active ? Color.WHITE : cyan, (active ? 1.65f : .85f) * d);
    ink.setAlpha(round(106 + 149 * light));
    c.drawPath(path, ink);
  }

  boolean active(int i) {
    return menu.pressed == i || menu.selected == i;
  }

  void wheelCell(Canvas c, int i, float p) {
    float radius = g.radius;
    float a = g.angle[i], start = (float) toDegrees(a - g.step / 2) + 1.2f;
    float sweep = 360f / g.n - 2.4f;
    float x = g.x[i], y = g.y[i];
    c.save();
    c.translate((x - g.cx) * (1 - p) * -.7f, (y - g.cy) * (1 - p) * -.7f);
    c.scale(p, p, x, y);
    if (active(i)) c.scale(1 + .13f * depth, 1 + .13f * depth, x, y);
    path.rewind();
    oval.set(g.cx - radius, g.cy - radius, g.cx + radius, g.cy + radius);
    path.arcTo(oval, start, sweep);
    float inner = radius * .355f;
    oval.set(g.cx - inner, g.cy - inner, g.cx + inner, g.cy + inner);
    path.arcTo(oval, start + sweep, -sweep);
    path.close();
    pane(c, x, y, g.h[i] * .64f, active(i));
    content(c, i, x, y, g.w[i], g.h[i]);
    c.restore();
  }

  void plate(Canvas c, int i, float p) {
    boolean hot = active(i);
    float x = g.x[i], y = g.y[i], w = g.w[i] / 2, h = g.h[i] / 2;
    c.save();
    c.translate(mix(menu.ax, x, p), mix(menu.ay, y, p));
    float scale = hot ? 1 + .10f * depth : menu.pressed >= 0 ? 1 - .06f * depth : 1;
    c.scale(p * scale, p * p * scale);
    c.rotate((1 - p) * (x - g.cx) * 35 / g.width + (hot ? -3 * depth : 0));
    c.skew(0, g.angle[i]);
    plates.draw(c, i, w, h, hot);
    content(c, i, 0, 0, w * 2, h * 2);
    c.restore();
  }

  void content(Canvas c, int i, float x, float y, float w, float h) {
    float labelAlpha = 1;
    boolean hot = active(i), plate = g.style == PLATES;
    float r = plate ? min(w * .063f, h * .126f) : min(w * .18f, h * .175f);
    float tx = plate ? x + w * .094f : x, ty = plate ? y : y + h * .184f;
    float ix = plate ? x - w * .36f : x, iy = plate ? y : y - h * .205f;
    if (hot) halo(c, x, y, w * .58f, h * .66f, 115);
    if (arc != null) {
      float reveal = arc.reveal(x);
      if (reveal <= 0) return;
      float radius = min(w * .30f, h * .194f) * reveal * (hot ? 1.15f : 1);
      if (i < 7) arc.symbol(c, i, ix, y - h * .11f, radius);
      else glyph(c, i, ix, y - h * .11f, radius);
      ty = y + h * .205f;
      labelAlpha = ease((reveal - .5f) * 2);
    } else glyph(c, i, ix, iy, r * (hot ? 1 + depth * .15f : 1));
    String[] words = labels[i];
    float limit = w * (plate ? .685f : g.style == ARC ? .895f : .96f);
    float size = min(plate ? 15 * d : 12 * d, h * (plate ? .218f : .20f));
    if (arc != null) size = min(h * .15f, w * .224f);
    text.setTextScaleX(1);
    text.setTextSize(size);
    for (String word : words)
      size = min(size, text.getTextSize() * limit / max(1, text.measureText(word)));
    text.setTextSize(i < 7 ? size : max(min(9 * d, h * .17f), size));
    if (arc != null && i < 7) {
      // Keep the caption height consistent, fitting long words horizontally.
      text.setTextSize(min(h * .15f, w * .224f));
      text.setTextScaleX(min(1, limit / max(1, text.measureText(words[0]))));
    }
    text.setColor(Color.argb(round(255 * labelAlpha), 255, 255, 255));
    text.setShadowLayer(d, 0, d, 0xff001124);
    float line = text.getTextSize() * 1.06f;
    for (int k = 0; k < words.length; k++) {
      String word = words[k];
      if ((arc == null || i >= 7) && text.measureText(word) > limit + 1)
        word = TextUtils.ellipsize(word, text, limit, TextUtils.TruncateAt.END).toString();
      c.drawText(
          word,
          tx,
          ty + (k - (words.length - 1) * .5f) * line - (text.ascent() + text.descent()) / 2,
          text);
    }
  }

  void glyph(Canvas c, int i, float x, float y, float r) {
    halo(c, x, y, r * 1.95f, r * 1.95f, round(100 * light));
    c.save();
    c.translate(x, y);
    c.scale(r / 10, r / 10);
    line(active(i) || plates != null ? -1 : cyan, plates != null ? 1.48f : 1.85f);
    path.rewind();
    if (plates != null && i >= 1 && i <= 4) {
      if (i == 2) c.rotate(-45);
      c.drawLine(-8, 0, 8, 0, ink);
      if (i == 3) c.drawLine(0, -8, 0, 8, ink);
      if (i == 1 || i == 2) {
        c.drawLine(4, -4, 8, 0, ink);
        c.drawLine(4, 4, 8, 0, ink);
        if (i == 1) {
          c.drawLine(-4, -4, -8, 0, ink);
          c.drawLine(-4, 4, -8, 0, ink);
        }
      }
      c.restore();
      return;
    }
    switch (i) {
      case 0:
        c.drawCircle(0, 0, 9, ink);
        c.drawLine(0, -1, 0, 5, ink);
        c.drawPoint(0, -5, ink);
        break;
      case 1:
        for (int k = 0; k < 4; k++) {
          c.rotate(90);
          c.drawLine(0, 0, 0, -9, ink);
          c.drawLine(-3, -6, 0, -9, ink);
          c.drawLine(3, -6, 0, -9, ink);
        }
        break;
      case 2:
        for (int k = -1; k <= 1; k += 2) {
          c.drawLine(-6, 0, 6, k * 7, ink);
          c.drawCircle(6, k * 7, 2, ink);
        }
        c.drawCircle(-6, 0, 2, ink);
        break;
      case 3:
        path.moveTo(-9, 0);
        path.lineTo(0, -9);
        path.lineTo(9, 0);
        path.moveTo(-6, -2);
        path.lineTo(-6, 8);
        path.lineTo(0, 8);
        path.moveTo(5, 1);
        path.lineTo(5, 9);
        path.moveTo(1, 5);
        path.lineTo(9, 5);
        break;
      case 4:
        c.drawCircle(0, 0, 9, ink);
        c.drawLine(-5, 0, 5, 0, ink);
        break;
      case 5:
        for (int k = 0; k < 2; k++) {
          c.rotate(180);
          c.drawLine(-8, -4, 8, -4, ink);
          c.drawLine(4, -8, 8, -4, ink);
          c.drawLine(4, 0, 8, -4, ink);
        }
        break;
      case 6:
        c.drawRect(-6, -5, 6, 9, ink);
        c.drawLine(-9, -5, 9, -5, ink);
        c.drawLine(-3, -9, 3, -9, ink);
        for (int k = -2; k <= 2; k += 4) c.drawLine(k, -1, k, 5, ink);
        break;
      default:
        if (menu.titles.get(i).equals("Виджеты")) {
          for (int k = -8; k <= 2; k += 10)
            for (int j = -8; j <= 2; j += 10) c.drawRect(k, j, k + 6, j + 6, ink);
        } else {
          c.drawLine(-7, 7, 7, -7, ink);
          c.drawLine(-2, -7, 7, -7, ink);
          c.drawLine(7, 2, 7, -7, ink);
        }
    }
    c.drawPath(path, ink);
    c.restore();
  }

  void draw(Canvas c, long now) {
    if (!held && !menu.closing && g.moving) {
      g.settle(min(.05f, (now - lastFrame) * .001f), magnet);
      menu.positionTargets();
    }
    lastFrame = now;
    float p =
        ease(menu.ms / 495)
            * (1
                - ease(
                    (menu.out - (menu.selected >= 0 ? .22f : 0))
                        / (menu.selected >= 0 ? .78f : 1)));
    if (p <= 0) return;
    c.drawColor(round((menu.demo ? 185 : 38) * p) << 24 | 0x000614);
    if (arc != null) {
      arc.draw(c, now);
      return;
    } else {
      boolean wheel = g.style == WHEEL;
      text.setTextSize(min(17 * d, g.width * .05f));
      text.setColor(Color.argb(round(255 * p), 255, 255, 255));
      text.setShadowLayer(3 * d, 0, 0, 0xff001322);
      String name = menu.pressed < 0 ? title : menu.titles.get(menu.pressed).replace('\n', ' ');
      c.drawText(
          TextUtils.ellipsize(name, text, wheel ? 2 * g.radius : g.width, TextUtils.TruncateAt.END).toString(),
          g.cx,
          g.cy - (g.bottom - g.cy) - g.width * .02f,
          text);
      if (wheel) {
        c.save();
        c.translate(mix(menu.ax, g.cx, p), mix(menu.ay, g.cy, p));
        c.scale(p, p);
        c.translate(-g.cx, -g.cy);
      }
      if (plates != null) plates.project(c, p);
      int focus = menu.selected >= 0 ? menu.selected : menu.pressed;
      for (int k = 0; k <= g.n; k++) {
        if (k == focus || (k == g.n && focus < 0)) continue;
        int i = k == g.n ? focus : k;
        float t = ease((p - .19f * i / g.n) / .81f);
        if (t > 0) {
          if (wheel) wheelCell(c, i, t);
          else plate(c, i, t);
        }
      }
      if (wheel) {
        float r = g.radius * .316f;
        halo(c, g.cx, g.cy, r * 1.45f, r * 1.45f, 148);
        line(cyan, 1.7f * d);
        c.drawCircle(g.cx, g.cy, r, ink);
        if (icon != null) {
          float a = r * .74f;
          oval.set(g.cx - a, g.cy - a, g.cx + a, g.cy + a);
          fill(-1);
          c.drawBitmap(icon, null, oval, ink);
        } else glyph(c, 3, g.cx, g.cy, r * .54f);
        c.restore();
      }
    }
    if (!menu.demo && !menu.departing && g.style != WHEEL) {
      float half = menu.originSize * 1.08f;
      oval.set(menu.ax - half, menu.ay - half, menu.ax + half, menu.ay + half);
      path.rewind();
      Scene.Cell source = menu.s.tiles.source;
      if (menu.shortcut == null && source != null) {
        for (int k = 0; k < 8; k += 2) {
          float x = menu.ax + (source.q[k] - menu.ax) * 1.035f;
          float y = menu.ay + (source.q[k + 1] - menu.ay) * 1.035f;
          if (k == 0) path.moveTo(x, y);
          else path.lineTo(x, y);
        }
        path.close();
      } else path.addRoundRect(oval, half * .25f, half * .25f, Path.Direction.CW);
      line(cyan, 5 * d);
      ink.setAlpha(round(55 * p));
      c.drawPath(path, ink);
      line(0xffffe8ae, 1.4f * d);
      ink.setAlpha(round(232 * p));
      c.drawPath(path, ink);
    }
    if (menu.selected >= 0) {
      int i = menu.selected;
      line(cyan, 2 * d);
      ink.setAlpha(round(240 * max(0, 1 - menu.out * 3)));
      c.drawCircle(g.x[i], g.y[i], g.w[i] * (.15f + menu.out * 1.5f), ink);
    }
  }
}
