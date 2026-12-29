package ru.holocube;

import android.graphics.*;
import static java.lang.Math.*;

/** Cut glass drawn in local plate coordinates. The label stays on the flat centre. */
final class PlateGlass {
  final GlassMenu v;
  final Paint ink;
  final Path face = new Path(), facet = new Path();
  final Matrix matrix = new Matrix();
  final float d, depth, light;
  final int opacity;
  final LinearGradient body = new LinearGradient(0,-1,0,1,
      new int[]{0xff7ea1b6,0xff355576,0xff142d4e,0xff32557b,0xff749db9},
      new float[]{0,.16f,.53f,.86f,1}, Shader.TileMode.CLAMP);
  final LinearGradient glint = new LinearGradient(-1,0,1,0,
      new int[]{0x08d1ffff,0xffc7ffff,0x00afffff}, null, Shader.TileMode.CLAMP);

  PlateGlass(GlassMenu menu) {
    v = menu;
    ink = v.ink;
    d = v.d;
    depth = v.depth;
    light = v.light;
    opacity = 237 - v.menu.h.num("glassClear",60) * 14 / 10;
  }

  void project(Canvas c, float p) {
    WaterMenu m = v.menu;
    if (m.demo) return;
    float sign = v.g.cy < m.ay ? -1 : 1;
    float y = m.ay + sign * m.originSize;
    float r = m.originSize;
    v.halo(c,m.ax,y,2.1f*r,1.4f*r,round(155*p*light));
    for (int i=-6; i<=6; i++) {
      float dx = r*i/6;
      v.line(0xff72faff, d * (i%3 == 0 ? 2 : 1));
      ink.setAlpha(round(28*p*light));
      c.drawLine(m.ax + dx*.8f,y,m.ax + dx*1.8f,y + sign*r*1.35f*p,ink);
    }
  }

  void draw(Canvas c, int i, float w, float h, boolean hot) {
    float z = min(h*.13f, d*(hot ? 6 : 3.4f))*depth;
    float corner = min(3*d,h*.08f);
    face.rewind();
    face.addRoundRect(-w,-h,w,h,corner,corner,Path.Direction.CW);
    // Offset lower lip with a dark underside and a bright refracting edge.
    c.save();
    c.translate(0,z);
    v.line(0x99031226,max(.5f,z));
    c.drawPath(face,ink);
    v.line(0xff6ab9de,d*.95f);
    ink.setAlpha(round(185*light));
    c.drawPath(face,ink);
    c.restore();

    c.save();
    c.clipPath(face);
    matrix.setScale(w,h);
    body.setLocalMatrix(matrix);
    v.fill(-1);
    ink.setShader(body);
    ink.setAlpha(opacity);
    c.drawPath(face,ink);
    ink.setShader(null);
    if (hot) {
      v.fill(0x5944caff);
      c.drawPath(face,ink);
    }

    float bx = w*(.18f+.15f*depth), by = h*(.23f+.17f*depth);
    for (int sx=-1;sx<=1;sx+=2) {
      for (int sy=-1;sy<=1;sy+=2) {
        c.save();
        c.scale(sx,sy);
        float x = w-bx, y = h-by;
        boolean lit = (sx*sy > 0) == (i%2==0);
        // Two bevel facets meet at an inset vertex, with a long diagonal reflection.
        facet.rewind();
        facet.moveTo(w,h);
        facet.lineTo(w,-h*.05f);
        facet.lineTo(x,y);
        facet.close();
        v.fill(lit ? 0xff96e4ff : 0xffa8cce6);
        ink.setAlpha(round((lit ? 92 : 33)*depth));
        c.drawPath(facet,ink);
        facet.rewind();
        facet.moveTo(w,h);
        facet.lineTo(x,y);
        facet.lineTo(-w*.13f,h);
        facet.close();
        ink.setAlpha(round((lit ? 62 : 24)*depth));
        c.drawPath(facet,ink);
        v.line(0xffabf8ff,.65f*d);
        ink.setAlpha(round((lit ? 120 : 46)*light));
        c.drawLine(x,y,-w*.13f,h,ink);
        c.drawLine(x,y,w,-h*.05f,ink);
        if (lit) {
          v.halo(c,x,y,bx*1.24f,by*1.19f,round(102*light));
          streak(c,x,y,bx*1.21f,by*1.21f,1.15f);
          streak(c,x,y,bx*1.04f,-by*.55f,.74f);
        } else {
          c.drawLine(w,h,x,y,ink);
        }
        c.restore();
      }
    }
    c.restore();
    v.line(0xff9ddfff,3*d);
    ink.setAlpha(round(57*light));
    c.drawPath(face,ink);
    v.line(hot ? Color.WHITE : 0xffc1edff,1.04f*d);
    ink.setAlpha(round(77+156*light));
    c.drawPath(face,ink);
    streak(c,w*.26f,-h,w*.65f,0,1.25f);
    streak(c,-w*.17f,h,w*.8f,0,1.6f);
  }

  void streak(Canvas c,float x,float y,float dx,float dy,float size) {
    matrix.setScale((float)hypot(dx,dy),1);
    matrix.postRotate((float)toDegrees(atan2(dy,dx)));
    matrix.postTranslate(x,y);
    glint.setLocalMatrix(matrix);
    v.line(-1,d*size);
    ink.setShader(glint);
    ink.setAlpha(round(252*light));
    c.drawLine(x-dx,y-dy,x+dx,y+dy,ink);
    ink.setShader(null);
  }
}
