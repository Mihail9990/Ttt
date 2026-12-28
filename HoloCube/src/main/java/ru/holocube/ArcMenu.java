package ru.holocube;

import android.graphics.*;
import static java.lang.Math.*;
import static ru.holocube.WaterMotion.*;

/** Two passes: distant ends under the cube and the touchable ribbon above it. */
final class ArcMenu {
  final GlassMenu v;
  final WaterMenu m;
  final GlassLayout g;
  final boolean particles;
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

  void rear(Canvas c) {
    if (width <= 0 || height < .02f) return;
    c.save();
    transform(c);
    float y = g.cy + g.curve;
    float reach = g.curve * (1.1f + v.depth);
    for (int side = -1; side <= 1; side += 2) {
      float edge = g.cx + side * g.width * .5f;
      float end = g.cx + side * g.width * .17f;
      shape.rewind();
      shape.moveTo(edge, y - half);
      shape.quadTo(edge, y - half + reach * .8f, end, y - half + reach);
      shape.lineTo(end, y + half + reach);
      shape.quadTo(edge, y + half + reach * .8f, edge, y + half);
      shape.close();
      v.fill(v.cyan);
      ink.setAlpha(round(30 * height));
      c.drawPath(shape, ink);
      v.line(v.cyan, d);
      ink.setAlpha(round(142 * v.light * height));
      c.drawPath(shape, ink);
      c.save();
      c.clipPath(shape);
      ink.setAlpha(round(42 * height));
      for (int j = 1; j < 14; j++) {
        float x = mix(edge, end, j * j / 196f);
        c.drawLine(x, y - half - abs(reach), x, y + half + abs(reach), ink);
      }
      c.restore();
    }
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
    v.halo(c, x, y, r * 1.7f, r * 1.65f, round(128 * glow));
    if (p <= 0) return;
    float time = m.m.time * v.rate;
    float len = abs(ty - y);
    float spread = r * (1.35f + scatter) + len * .13f;
    for (int j = 0; j < 18; j++) {
      float t = j / 17f;
      float strength = glow * (.52f + v.fog * v.haze * 2) * (1 - .52f * t);
      float cx = mix(x, tx, t) + r * .07f * (float)sin(3 * time + t * 6);
      v.halo(c, cx, mix(y, ty, t), mix(r * 1.26f, spread, t), r * .6f + len * .09f,
          min(120, round(46 * strength * ease((p - t * .84f) / .16f))));
    }
    v.halo(c, x, y + dir * r * .89f, r * 1.13f, r * .35f, round(180 * glow * p));
    for (int j = 0; j < 13; j++) {
      float f = (j - 6) / 6f + .04f * (float)sin(time * 4 + j * 23);
      float sx = x + r * f * .83f, sy = y + dir * r * .38f;
      float ex = mix(sx, tx + f * spread * .71f, p), ey = mix(sy, ty, p);
      for (int k = 1; k <= 3; k++) {
        v.line(v.cyan, d * k * (.62f + scatter * k));
        ink.setAlpha(round(46 * glow * p * (1 - .88f * scatter) / k));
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
    if (m.demo) rear(c);
    c.save();
    transform(c);
    v.band(left, right, g.cy - half, g.cy + half);
    if (particles) c.saveLayerAlpha(null, round(255 * ease((phase - .48f) / .32f)));
    v.pane(c, g.cx, g.cy, half, false);
    if (particles) c.restore();
    c.clipPath(v.path);
    if (height > .08f) {
      float sweep = phase < 1 ? (phase - .46f) * 2 : (m.m.time / 6) % 1 * 2 - .6f;
      v.halo(c, left + g.width * sweep, g.cy, g.width * .12f, half * 2,
          round(110 * wave * height));
      v.line(0x225cd9ef, d * .45f);
      for (int k = 1; k < 30; k++) {
        float x = left + k * g.width / 30;
        c.drawLine(x, g.cy - half + g.bend(x), x, g.cy + half + g.bend(x), ink);
      }
      if (g.rows == 2) {
        v.band(left, right, g.cy - .4f * d, g.cy + .4f * d);
        v.fill(0x896bf7ff);
        c.drawPath(v.path, ink);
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
    float slope = 8 * g.curve * (x - g.cx) / (g.width * g.width);
    c.rotate((float)toDegrees(atan(slope)), x, y);
    float side = abs(x - g.cx) * 2 / g.width;
    c.scale(1 - .13f * side * side, active ? .94f : 1, x, y);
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
