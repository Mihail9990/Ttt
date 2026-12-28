package ru.holocube;

import android.graphics.*;
import static java.lang.Math.*;
import static ru.holocube.WaterMotion.*;

/** One animated ribbon with a screen-space occlusion mask for its far side. */
final class ArcMenu {
  final GlassMenu v;
  final WaterMenu m;
  final GlassLayout g;
  final boolean particles;
  final int tint;
  final float beam, scatter, wave, lift, hover, d, half;
  final Path shape = new Path();
  final Paint ink;
  float phase, width, height, drift, activation, flash;

  ArcMenu(GlassMenu view) {
    v = view;
    m = v.menu;
    g = v.g;
    d = v.d;
    ink = v.ink;
    Home h = m.h;
    tint = 250 - h.num("glassClear", 60) * 3 / 4;
    particles = h.num("arcBuild", 0) == 1;
    beam = h.num("arcBeam", 75) * .01f;
    scatter = h.num("arcScatter", 55) * .01f;
    wave = h.num("arcWave", 70) * .01f;
    lift = h.num("arcLift", 6) * .01f;
    hover = h.num("arcFloat", 35) * .01f;
    half = g.rows * g.rowHeight / 2;
  }

  void advance() {
    // Reverse only the portion already revealed, including an interrupted opening.
    float exit = m.selected < 0 ? m.out : max(0, (m.out - .28f) / .72f);
    phase = min(1, m.ms / 660) * (1 - exit);
    activation = ease(phase / .22f);
    width = ease((phase - .29f) / .40f);
    height = ease((phase - .46f) / .36f);
    height += .045f * (float)sin(PI * ease((phase - .81f) / .19f));
    drift = hover * d * 3 * (float)sin(m.m.time * 1.8f) * ease((phase - .82f) / .18f);
    flash = m.selected < 0 ? 0 : ease(m.out / .31f);
    m.m.stage = ease(phase / .46f);
  }

  float scale() {
    return 1 + lift * activation;
  }

  float reveal(float x) {
    return ease((phase - .64f - .17f * abs(x - g.cx) * 2 / g.width) / .18f);
  }

  void transform(Canvas c) {
    c.translate(g.cx, g.cy + drift);
    c.scale(width, max(.006f, height));
    c.translate(-g.cx, -g.cy);
  }

  // The two rims have different apparent depths at the near and far edges.
  void band(float top, float bottom) {
    float left = g.cx - g.width / 2, right = left + g.width;
    float depth = abs(g.curve), tilt = g.edgeInset();
    float y = g.cy + g.curve;
    float a = y + top * (1 - tilt / half), b = y + bottom * (1 - tilt / half);
    float ra = depth - signum(g.curve) * top * tilt / half;
    float rb = depth - signum(g.curve) * bottom * tilt / half;
    float sweep = g.down ? -180 : 180;
    shape.rewind();
    shape.arcTo(left, a - ra, right, a + ra, 180, sweep, true);
    shape.arcTo(left, b - rb, right, b + rb, 0, -sweep, false);
    shape.close();
  }

  void rim(Canvas c, float strength) {
    for (int i = 4; i >= 0; i--) {
      v.line(i == 0 ? 0xffa8faff : 0xff19cbff, d * (1.55f + i * i * .84f));
      ink.setAlpha(round(strength * (i == 0 ? 245 : 104f / i)));
      c.drawPath(shape, ink);
    }
  }

  private final float[] outline = new float[48];
  private final Path mask = new Path();

  // The cube stays fixed in screen space while the entire ribbon moves.
  // Map its silhouette back into the shared local coordinates of both surfaces.
  private void rear(Canvas c) {
    if (height < .02f || width <= .0001f) return;
    c.save();
    if (!m.demo) {
      int n = m.s.boundary.copyOutline(outline);
      if (n < 6) {
        c.restore();
        return;
      }
      mask.rewind();
      for (int i = 0; i < n; i += 2) {
        float x = g.cx + (outline[i] - g.cx) / width;
        float y = g.cy + (outline[i + 1] - g.cy - drift) / height;
        if (i == 0) mask.moveTo(x, y);
        else mask.lineTo(x, y);
      }
      mask.close();
      c.clipOutPath(mask);
    }
    float y = g.cy + g.curve, h = half - g.edgeInset();
    float reach = g.curve * (.46f + v.depth * .37f);
    for (int side = -1; side <= 1; side += 2) {
      float edge = g.cx + side * g.width * .5f;
      float end = g.cx + side * g.width * .17f;
      shape.rewind();
      shape.moveTo(edge, y - h);
      shape.quadTo(edge, y - h + reach * .8f, end, y - h + reach);
      shape.lineTo(end, y + h + reach);
      shape.quadTo(edge, y + h + reach * .8f, edge, y + h);
      shape.close();
      v.fill(0xff004869);
      ink.setAlpha(round(95 * height));
      c.drawPath(shape, ink);
      shape.rewind();
      float outer = y + (g.down ? -h : h);
      shape.moveTo(edge, outer);
      shape.quadTo(edge, outer + reach * .8f, end, outer + reach);
      rim(c, height * (.25f + .53f * v.light));
    }
    c.restore();
  }

  void glass(Canvas c) {
    band(-half, half);
    float a = particles ? ease((phase - .48f) / .32f) : 1;
    v.fill(0xff02182c);
    ink.setAlpha(round(a * tint));
    c.drawPath(shape, ink);
    v.matrix.setScale(1, half);
    v.matrix.postTranslate(0, g.cy);
    v.glass.setLocalMatrix(v.matrix);
    v.fill(-1);
    ink.setAlpha(round(105 * a));
    ink.setShader(v.glass);
    c.drawPath(shape, ink);
    ink.setShader(null);
    rim(c, a * (.32f + .68f * v.light));
    c.clipPath(shape);
    // A rounded inner bevel catches the cyan edge light; leave the centre dark.
    for (int i = 1; i <= 5; i++) {
      v.line(0xff37caff, min(half * .52f, d * (2 + i * 3)));
      ink.setAlpha(round(a * v.light * 62 / i));
      c.drawPath(shape, ink);
    }
    for (int side = -1; side <= 1; side += 2)
      v.halo(c, g.cx + side * g.width * .51f, g.cy + g.curve,
          g.width * .115f, half * 2, round(104 * a * v.light));
  }

  void symbol(Canvas c, int i, float x, float y, float r) {
    v.halo(c, x, y, r * 1.8f, r * 1.8f, round(85 * v.light));
    c.save();
    c.translate(x, y);
    c.scale(r / 10, r / 10);
    int color = v.active(i) ? Color.WHITE : 0xff91f5ff;
    v.fill(color);
    Path p = v.path;
    p.rewind();
    switch (i) {
      case 0:
      case 4:
        v.line(color, 1.55f);
        c.drawCircle(0, 0, 8.8f, ink);
        if (i == 4) c.drawLine(-5, 0, 5, 0, ink);
        else {
          v.fill(color);
          c.drawCircle(.6f, -4.5f, 1.35f, ink);
          v.line(color, 1.8f);
          p.moveTo(-1.5f, -1);
          p.lineTo(.6f, -1);
          p.lineTo(-.6f, 5);
          p.lineTo(1.2f, 5);
        }
        break;
      case 1:
        p.moveTo(0,-10);
        p.lineTo(-4,-5);
        p.lineTo(4,-5);
        p.close();
        for (int j = 0; j < 4; j++) {
          c.rotate(90);
          c.drawRect(-1.25f,-6,1.25f,0,ink);
          c.drawPath(p,ink);
        }
        p.rewind();
        break;
      case 2:
        for (int k = -1; k <= 1; k += 2) {
          v.line(color, 2.25f);
          c.drawLine(-6,0,6,k*7,ink);
          v.fill(color);
          c.drawCircle(6,k*7,2.9f,ink);
        }
        c.drawCircle(-6,0,2.9f,ink);
        break;
      case 3:
        p.moveTo(-10,0);
        p.lineTo(0,-9);
        p.lineTo(10,0);
        p.lineTo(7,0);
        p.lineTo(7,1);
        p.lineTo(2,1);
        p.lineTo(2,8);
        p.lineTo(-7,8);
        p.lineTo(-7,0);
        p.close();
        p.addCircle(-1,-1,2.5f,Path.Direction.CW);
        p.setFillType(Path.FillType.EVEN_ODD);
        c.drawRect(5,2,7,10,ink);
        c.drawRect(2,5,10,7,ink);
        break;
      case 5:
        p.moveTo(-10,0);
        p.quadTo(-9,-6,-5,-6);
        p.lineTo(5,-6);
        p.lineTo(5,-9);
        p.lineTo(10,-4.5f);
        p.lineTo(5,0);
        p.lineTo(5,-3);
        p.lineTo(-5,-3);
        p.close();
        c.drawPath(p,ink);
        c.rotate(180);
        break;
      case 6:
        c.drawRoundRect(-9,-7,9,-5,1,1,ink);
        v.line(color,1.4f);
        c.drawRoundRect(-3,-9,3,-6,1,1,ink);
        v.fill(color);
        c.drawRoundRect(-7,-3.8f,7,9,1.6f,1.6f,ink);
        v.line(0xff084260,1.8f);
        c.drawLine(-3,0,3,6,ink);
        c.drawLine(3,0,-3,6,ink);
    }
    c.drawPath(p,ink);
    p.setFillType(Path.FillType.WINDING);
    c.restore();
  }

  // The whole tile emits light. Overlapping soft ellipses avoid a hard cone silhouette.
  void project(Canvas c) {
    float x = m.ax, y = m.ay, r = m.originSize * scale();
    float dir = g.down ? 1 : -1;
    float tx = max(g.cx - g.width * .39f, min(g.cx + g.width * .39f, x));
    float ty = mix(g.cy, g.cy - dir * half + g.bend(tx), height) + drift;
    float p = ease((phase - .09f) / .28f);
    float glow = activation * beam;
    if (m.demo) v.halo(c, x, y, r, r, round(195 * activation));
    v.halo(c, x, y, r * 1.7f, r * 1.65f, round(84 * glow));
    if (p <= 0) return;
    float time = m.m.time * v.rate;
    float len = abs(ty - y);
    float spread = r * (1.35f + scatter) + len * .13f;
    for (int j = 0; j < 18; j++) {
      float t = j / 17f;
      float strength = glow * (.52f + v.fog * v.haze * 2) * (1 - .52f * t);
      float cx = mix(x, tx, t) + r * .07f * (float)sin(3 * time + t * 6);
      v.halo(c, cx, mix(y, ty, t), mix(r * 1.26f, spread, t), r * .6f + len * .09f,
          min(120, round(57 * strength * ease((p - t * .84f) / .16f))));
    }
    v.halo(c, x, y + dir * r * .89f, r * 1.13f, r * .35f, round(180 * glow * p));
    for (int j = 0; j < 13; j++) {
      float f = (j - 6) / 6f + .04f * (float)sin(time * 4 + j * 23);
      float sx = x + r * f * .83f, sy = y + dir * r * .76f;
      float ex = mix(sx, tx + f * spread * .71f, p), ey = mix(sy, ty, p);
      for (int k = 1; k <= 3; k++) {
        v.line(v.cyan, d * k * (.62f + scatter * k));
        ink.setAlpha(round(60 * glow * p * (1 - .88f * scatter) / k));
        c.drawLine(sx, sy, ex, ey, ink);
      }
    }
    for (int j = 0; j < v.dust * 1.25f; j++) {
      float t = (j * .618034f + time * (.42f + .15f * (float)cos(j))) % 1;
      float f = (float)sin(j * 3.74f + time * .4f);
      float z = t * p;
      v.fill(0xffbbffff);
      ink.setAlpha(round(230 * glow * p * 4 * t * (1 - t)));
      c.drawCircle(mix(x, tx, z) + f * mix(r * .9f, spread, z),
          mix(y - dir * r * .65f, ty, z), d * (.4f + j % 4 * .23f), ink);
    }
  }

  void assemble(Canvas c) {
    if (!particles || phase < .1f || phase >= .89f) return;
    for (int i = 0; i < 150 + v.dust * 2; i++) {
      float f = (i * .618034f) % 1 - .5f;
      float x = g.cx + g.width * f;
      float y = g.cy + g.bend(x) + half * (2 * ((i * .414213f) % 1) - 1);
      float t = ease((phase - .1f - .28f * abs(f) - .13f * (i % 11) / 10) / .5f);
      if (t <= 0) continue;
      float a = 6.28f * i / 19 + t * 3;
      float r = (1 - t) * m.originSize;
      v.fill(i % 4 == 0 ? Color.WHITE : v.cyan);
      ink.setAlpha(round(220 * ease(t * 4) * (1 - ease((phase - .62f) / .27f))));
      c.drawCircle(mix(m.ax, x, t) + r * (float)sin(a),
          mix(m.ay, y, t) + r * (float)cos(a), d * (.48f + i % 5 * .21f), ink);
    }
  }

  void draw(Canvas c, long now) {
    project(c);
    assemble(c);
    if (width <= 0) return;
    float left = g.cx - g.width / 2, right = g.cx + g.width / 2;
    c.save();
    transform(c);
    // Draw both halves on every menu frame, even when Scene is cached.
    rear(c);
    glass(c);
    if (height > .08f) {
      float sweep = phase < 1 ? (phase - .46f) * 2 : (m.m.time / 6) % 1 * 2 - .6f;
      v.halo(c, left + g.width * sweep, g.cy, g.width * .12f, half * 2,
          round(110 * wave * height));
      if (g.rows == 2) {
        band(-.4f * d, .4f * d);
        v.fill(0x896bf7ff);
        c.drawPath(shape, ink);
      }
      for (int i = 0; i < g.n; i++) {
        float x = g.x[i];
        cell(c, i, x);
        if (x - g.w[i] / 2 < left) cell(c, i, x + g.width);
        if (x + g.w[i] / 2 > right) cell(c, i, x - g.width);
      }
      float ripple = m.selected >= 0 ? flash : ease((now - m.impact) / 360f);
      if ((m.pressed >= 0 || m.selected >= 0) && ripple < 1) {
        v.line(v.cyan, d * 2);
        ink.setAlpha(round(210 * wave * (1 - ripple)));
        c.drawCircle(m.ix, m.iy, ripple * g.width * .7f, ink);
      }
    }
    c.restore();
    if (!particles && height < 1) {
      v.line(v.cyan, 2 * d);
      ink.setAlpha(round(255 * width * (1 - min(1, height))));
      c.drawLine(g.cx - width * g.width / 2, g.cy, g.cx + width * g.width / 2, g.cy, ink);
    }
    if (m.selected >= 0 && flash < 1) burst(c);
  }

  void cell(Canvas c, int i, float x) {
    float y = g.y[i] + g.bend(x) - g.bend(g.x[i]);
    boolean active = v.active(i);
    float opacity = (1 - flash) * (active ? 1 : 1 - ease((m.out - .04f) / .18f));
    if (opacity <= 0 || reveal(x) <= 0) return;
    if (opacity < 1) c.saveLayerAlpha(x - g.w[i], y - g.h[i], x + g.w[i], y + g.h[i],
        round(255 * opacity));
    c.save();
    float f = (x - g.cx) * 2 / g.width;
    float slope = 2 * g.curve * f / (g.width * (float)sqrt(max(.28f, 1 - f * f)));
    // Keep vertical strokes upright while the baseline follows the glass.
    c.translate(x, y);
    c.skew(0, slope * .82f);
    c.translate(-x, -y);
    float side = abs(x - g.cx) * 2 / g.width;
    float perspective = 1 - .16f * side * side;
    c.scale(perspective, (active ? .94f : 1) * (1 - .09f * side * side), x, y);
    if (active) {
      v.halo(c, x, y, g.w[i], g.h[i] * .68f, 98);
      c.translate(0, d * 1.5f);
    }
    v.content(c, i, x, y, g.w[i], g.h[i]);
    c.restore();
    if (opacity < 1) c.restore();
  }

  void burst(Canvas c) {
    v.halo(c, m.ix, m.iy, g.w[0], g.rowHeight, round(170 * (float)sin(PI * flash)));
    for (int i = 0; i < 42; i++) {
      float r = g.w[0] * (.2f + flash * (i % 7 + 2) * .16f);
      v.fill(i % 3 == 0 ? Color.WHITE : v.cyan);
      ink.setAlpha(round(255 * (1 - flash)));
      c.drawCircle(m.ix + r * (float)cos(i * 2.4), m.iy + r * (float)sin(i * 2.4),
          d * (1.2f - flash), ink);
    }
  }
}
