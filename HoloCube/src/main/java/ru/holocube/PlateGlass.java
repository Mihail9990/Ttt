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
      new int[]{0xff418aba,0xff103e72,0xff061b38,0xff154577,0xff4296c4},
      new float[]{0,.16f,.53f,.86f,1}, Shader.TileMode.CLAMP);
  final LinearGradient glint = new LinearGradient(-1,0,1,0,
      new int[]{0x08d1ffff,0xffc7ffff,0x00afffff}, null, Shader.TileMode.CLAMP);

  PlateGlass(GlassMenu menu) {
    v = menu;
    ink = v.ink;
    d = v.d;
    depth = v.depth;
    light = v.light;
    opacity = 245 - v.menu.h.num("glassClear",60);
  }

  final Matrix perspective = new Matrix();
  final float[] corners = new float[8], projected = new float[8];

  void center(Canvas c, float p) {
    WaterMenu menu = v.menu;
    GlassLayout g = v.g;
    float x = WaterMotion.mix(menu.ax,g.cx,p), y = WaterMotion.mix(menu.ay,g.cy,p);
    float target = min(g.width*.144f,g.rowHeight*.37f);
    float r = WaterMotion.mix(menu.originSize,target,p);
    v.halo(c,x,y,r*1.65f,r*1.65f,round(180*p*light));
    Scene.Cell source = menu.s.tiles.source;
    if (source != null && menu.shortcut == null && !menu.demo && menu.originSize > 0) {
      c.save();
      c.translate(x,y);
      c.scale(r/menu.originSize,r/menu.originSize);
      c.translate(-source.cx,-source.cy);
      menu.s.tile(c,source,source.q);
      c.restore();
    } else if (v.icon != null) {
      v.oval.set(x-r,y-r,x+r,y+r);
      v.fill(-1);
      c.drawBitmap(v.icon,null,v.oval,ink);
    } else {
      v.fill(0xfff5a019);
      c.drawRoundRect(x-r,y-r,x+r,y+r,.24f*r,.24f*r,ink);
      v.fill(Color.WHITE);
      c.drawRoundRect(x-.55f*r,y-.3f*r,x+.55f*r,y+.38f*r,.08f*r,.08f*r,ink);
      c.drawRect(x-.55f*r,y-.42f*r,x-.1f*r,y,ink);
    }
  }

  void fold(Canvas c, int i, float w, float h) {
    GlassLayout g = v.g;
    for (int k=0; k<4; k++) {
      int sx = k==0 || k==3 ? -1 : 1, sy = k<2 ? -1 : 1;
      corners[2*k] = projected[2*k] = sx*w;
      corners[2*k+1] = sy*h;
      projected[2*k+1] = g.plateEdge(i,sx*signum(g.x[i]-g.cx),sy);
    }
    if (perspective.setPolyToPoly(corners,0,projected,0,4)) c.concat(perspective);
  }

  void draw(Canvas c, int i, float w, float h, boolean hot) {
    c.save();
    fold(c,i,w,h);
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
    v.line(0xff109fff,7*d);
    ink.setAlpha(round(44*light));
    c.drawPath(face,ink);
    v.line(0xff34beff,3*d);
    ink.setAlpha(round(113*light));
    c.drawPath(face,ink);
    v.line(hot ? Color.WHITE : 0xff80deff,1.04f*d);
    ink.setAlpha(round(77+156*light));
    c.drawPath(face,ink);
    streak(c,w*.26f,-h,w*.65f,0,1.25f);
    streak(c,-w*.17f,h,w*.8f,0,1.6f);
    c.restore();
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
