package app.portal.home;

import android.graphics.*;
import java.util.Random;

/** Static upholstery and floor cached at twice the 400 x 800 design resolution. */
final class Lounge {
    static final String[] NAMES = {"1  Просторно", "2  Ближе", "3  Компактно"};
    static final String[] RUGS = {"Белый", "Кремовый", "Серебристый", "Розовый"};
    static final int[] COLORS = {0xfff9f6f2,0xffffdbad,0xffc6c9d1,0xffffc9d6};
    static final float TRAY = 507;
    final Bitmap scene = Bitmap.createBitmap(800,1600,Bitmap.Config.ARGB_8888);
    private final Canvas c = new Canvas(scene);
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private int plan=-1, rug=-1;

    static float x(int plan,int j) {return 200+(j%4-1.5f)*(54+plan*3);}
    static float y(int plan,int j) {return j<4?356:433+plan*3-Math.abs(j%4-1.5f)*3;}
    static float radius(int plan,int j) {return (j<4?21:22)+plan;}
    static void tilt(Canvas canvas,int j,float x,float y) {
        if(j<4)return;
        canvas.translate(x,y);
        canvas.rotate((j%4-1.5f)*3);
        Matrix perspective = new Matrix();
        perspective.setValues(new float[]{1,0,0,0,.80f,0,0,-.0026f,1});
        canvas.concat(perspective);
        canvas.translate(-x,-y);
    }
    private void shade(float top,float bottom,int... colors) {
        p.setShader(new LinearGradient(0,top,0,bottom,colors,null,Shader.TileMode.CLAMP));
    }
    private void color(int col) {p.setShader(null);p.setColor(col);}
    private void wood(float left,float right) {
        p.setShader(new LinearGradient(left,0,right,0,new int[]{0xff351914,0xff925334,0xff55281a,0xff2f1715},null,Shader.TileMode.CLAMP));
    }
    void draw(Canvas target,int layout,int carpet) {
        if(plan!=layout || rug!=carpet) {
            plan=layout; rug=carpet;
            scene.eraseColor(0);
            c.save(); c.scale(2,2);
            build();
            c.restore();
        }
        color(Color.WHITE);
        target.drawBitmap(scene,null,new RectF(0,0,400,800),p);
    }
    private void build(){
        int floor=COLORS[rug];
        color(floor); c.drawRect(0,400,400,800,p);
        Random r=new Random(411);
        p.setStrokeWidth(.6f);
        for(int k=0;k<21000;k++){
            float x=r.nextFloat()*405,y=480+r.nextFloat()*330;
            float dx=(float)Math.sin(x*.1+y*.07)*4+r.nextFloat()*4-2;
            color(k%3==0?0x211e101a:0x66ffffff);
            c.drawLine(x,y,x+dx,y-2-r.nextFloat()*7,p);
        }
        float foot=new float[]{516,604,659}[plan], seat=433+plan*3;
        for(int i=0;i<12;i++){
            color(0x150c0713);c.drawRoundRect(-15,foot-26,415,foot+23-i*1.6f,28,28,p);
        }
        shade(310,foot,0xff304c7e,0xff111f40,0xff050d20);
        c.drawRoundRect(-26,311,426,foot,65,65,p);
        for(int j=-4;j<=4;j++){
            float x=200+j*51;
            float sag=j*j*.93f;
            shade(311+sag,seat,0xff304870,0xff11234a,0xff0b142c,0xff060b1d);
            c.drawRoundRect(x-25.3f,311+sag,x+25.3f,seat+18,14,14,p);
        }
        float front=seat+34+plan*17;
        for(int side=0;side<2;side++){
            shade(seat-23,front,0xff101932,0xff2d4871,0xff192e54,0xff0a142c);
            c.drawRoundRect(side*200+.4f,seat-23,side*200+199.6f,front,17,17,p);
            shade(front-4,foot,0xff040b19,0xff152747,0xff091328,0xff050919);
            c.drawRoundRect(side*200+.4f,front-3,side*200+199.6f,foot,12,12,p);
            c.save();
            if(side==1){c.translate(400,0);c.scale(-1,1);}
            shade(354,foot+8,0xff38557e,0xff0f2446,0xff071329);
            c.drawRoundRect(-24,354,39+plan*3,foot+8,28,28,p);
            c.rotate(-12,46,386);
            shade(346,426,0xff293f6b,0xff09172f);
            c.drawRoundRect(10,348,76,413,13,13,p);
            c.restore();
        }
        for(int i=0;i<8;i++){
            float a=x(plan,i), b=y(plan,i);
            color(0x90030a18); c.drawOval(a-22,b+12,a+22,b+23,p);
        }
        color(0x610c0506); c.drawOval(144,667,256,697,p);
        wood(160,240);c.drawRect(160,575,240,676,p);
        c.drawOval(160,663,240,687,p);
        color(0xffb6783f); c.drawOval(150,560,250,590,p);
        shade(555,584,0xffc27c53,0xff6a3725);
        c.drawOval(150,555,250,583,p);
    }
}
