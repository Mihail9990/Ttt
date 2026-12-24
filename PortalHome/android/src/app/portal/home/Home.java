package app.portal.home;

import android.app.*;
import android.os.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.view.*;
import android.widget.*;
import java.util.*;
import static java.lang.Math.*;

public class Home extends Activity {
    final ArrayList<ComponentName> apps=new ArrayList<>();
    final ArrayList<String> names=new ArrayList<>();
    final HashMap<Integer,Bitmap> icons=new HashMap<>();
    final int[] slots=new int[42];
    SharedPreferences prefs;
    Room room;
    Dialog dialog;
    int plan,carpet;
    int dp(int v){return round(getResources().getDisplayMetrics().density*v);}
    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        prefs=getSharedPreferences("room",0);
        plan=prefs.getInt("layout",1);
        carpet=prefs.getInt("carpet",0);
        room=new Room();
        setContentView(room);
    }
    @Override public void onResume(){
        super.onResume();
        PackageManager pm=getPackageManager();
        List<ResolveInfo> list=pm.queryIntentActivities(new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER),0);
        list.sort(new ResolveInfo.DisplayNameComparator(pm));
        apps.clear();names.clear();icons.clear();
        for(ResolveInfo ri:list){
            ActivityInfo a=ri.activityInfo;
            if(a.packageName.equals(getPackageName()))continue;
            ComponentName key=new ComponentName(a.packageName,a.name);
            if(!apps.contains(key)){apps.add(key);names.add(ri.loadLabel(pm).toString());}
        }
        int[] order={0,1,2,3,4,5,6,7,8,9,10,11,12,13,27,28,17,18,32,33,22,23,37,38,14,15,16,19,20,21,24,25,26,29,30,31,34,35,36,39,40,41};
        Arrays.fill(slots,-1);
        SharedPreferences.Editor ed=prefs.edit();
        for(int j=0;j<42;j++){
            int i=order[j];String key=prefs.getString("app"+i,null);
            if(key!=null)slots[i]=apps.indexOf(ComponentName.unflattenFromString(key));
            else if(j<apps.size()&&!prefs.contains("setup")){
                slots[i]=j;ed.putString("app"+i,apps.get(j).flattenToString());
            }
        }
        if(!apps.isEmpty())ed.putBoolean("setup",true).apply();
        room.invalidate();
    }
    Bitmap icon(int n){
        if(n<0||n>=apps.size())return null;
        if(!icons.containsKey(n))try{
            Drawable d=getPackageManager().getActivityIcon(apps.get(n));
            Bitmap b=Bitmap.createBitmap(96,96,Bitmap.Config.ARGB_8888);
            d.setBounds(0,0,96,96);d.draw(new Canvas(b));icons.put(n,b);
        }catch(Exception ignored){}
        return icons.get(n);
    }
    void launch(int n){
        try{startActivity(Intent.makeMainActivity(apps.get(n)));}
        catch(RuntimeException ex){Toast.makeText(this,"Приложение недоступно",0).show();}
    }
    void set(int i,int n){
        slots[i]=n;
        prefs.edit().putString("app"+i,n<0?"":apps.get(n).flattenToString()).apply();
        room.invalidate();
    }
    void close(){if(dialog!=null)dialog.dismiss();}
    @Override protected void onNewIntent(Intent i){super.onNewIntent(i);close();}
    void drawer(int target){
        GridView grid=new ReturnGrid(this,this::close);
        grid.setNumColumns(4);grid.setPadding(dp(5),dp(10),dp(5),dp(10));
        grid.setAdapter(new BaseAdapter(){
            public int getCount(){return apps.size();}
            public Object getItem(int n){return apps.get(n);}
            public long getItemId(int n){return n;}
            public View getView(int n,View old,ViewGroup group){
                TextView t=new TextView(Home.this);
                t.setText(names.get(n));t.setGravity(Gravity.CENTER);t.setTextSize(12);
                t.setLines(2);t.setPadding(0,dp(10),0,dp(8));t.setCompoundDrawablePadding(dp(5));
                Bitmap b=icon(n);
                if(b!=null){Drawable d=new android.graphics.drawable.BitmapDrawable(getResources(),b);
                    d.setBounds(0,0,dp(46),dp(46));t.setCompoundDrawables(null,d,null,null);}
                return t;
            }
        });
        grid.setOnItemClickListener((a,v,n,id)->{close();if(target>=0)set(target,n);else launch(n);});
        dialog=new AlertDialog.Builder(this).setTitle(target<0?"Приложения":"Выбрать значок").setView(grid)
            .setNegativeButton("Закрыть",null).setPositiveButton("Комната",(d,n)->settings()).show();
    }
    void settings(){
        dialog=new AlertDialog.Builder(this).setTitle("Глубина комнаты")
            .setSingleChoiceItems(Lounge.NAMES,plan,(d,n)->{
                prefs.edit().putInt("layout",plan=n).apply();room.invalidate();d.dismiss();
            }).setNeutralButton("Ковёр",(d,j)->{
                dialog=new AlertDialog.Builder(this).setTitle("Ковёр").setSingleChoiceItems(Lounge.RUGS,carpet,(w,n)->{
                    prefs.edit().putInt("carpet",carpet=n).apply();room.invalidate();w.dismiss();
                }).show();
            }).setNegativeButton("Закрыть",null).show();
    }
    class Room extends View{
        final Lounge lounge=new Lounge();
        final Paint p=new Paint(3);
        final RectF[] hit=new RectF[42];
        final float[] turns=new float[6];
        final Bitmap sky=Bitmap.createBitmap(800,660,Bitmap.Config.ARGB_8888);
        float x,y,base;
        int down,ring;
        boolean moved,held;
        Room(){
            super(Home.this);
            for(int i=0;i<42;i++)hit[i]=new RectF();
            for(int j=0;j<6;j++)turns[j]=prefs.getInt("turn"+j,0);
            skyline();
        }
        void skyline(){
            Canvas c=new Canvas(sky);
            c.scale(2,2);
            boolean night=prefs.getBoolean("night",false);
            int[] colors=night?new int[]{0xff061330,0xff245589,0xff805989}:new int[]{0xff314274,0xffd47779,0xffffbd57};
            p.setShader(new LinearGradient(0,0,0,213,colors,null,Shader.TileMode.CLAMP));
            c.drawRect(0,0,400,216,p);p.setShader(null);
            p.setColor(0xfffffad1);c.drawCircle(85,160,14,p);
            Random r=new Random(290);
            for(int i=0;i<400;){
                int w=6+r.nextInt(15),top=214-r.nextInt(49);
                if(abs(i-238)<11)top=111;
                p.setColor(0xff14203a);c.drawRect(i,top,i+w,216,p);
                c.drawRect(i+w*.4f,top-8,i+w*.6f,top,p);
                p.setColor(0xfffbb36a);
                for(int j=top+3;j<213;j+=4)for(int k=i+2;k<i+w;k+=4)
                    if(r.nextBoolean())c.drawRect(k,j,k+1,j+1,p);
                i+=w+1;
            }
            p.setShader(new LinearGradient(0,216,0,330,colors[2],colors[0],Shader.TileMode.CLAMP));
            c.drawRect(0,216,400,330,p);p.setShader(null);
            for(int i=0;i<1800;i++){float a=r.nextFloat()*400,b=216+r.nextFloat()*115;
                p.setColor(abs(a-85)<r.nextFloat()*35?0x99fff4a5:0x50494576);c.drawLine(a,b,a+r.nextFloat()*15,b,p);}
            p.setColor(0xff25181c);for(int i=66;i<400;i+=133)c.drawRect(i,0,i+4,330,p);
            c.drawRect(0,0,400,32,p);p.setColor(0xffffc37a);c.drawRect(0,28,400,30,p);
        }
        void tile(Canvas c,int i,float a,float b,float radius){
            hit[i].set(a-radius,b-radius,a+radius,b+radius);
            Bitmap bm=icon(slots[i]);
            p.setColor(Color.WHITE);
            if(bm!=null)c.drawBitmap(bm,null,hit[i],p);
            else{
                p.setColor(0x99565968);c.drawCircle(a,b,radius*.8f,p);
                p.setColor(0xffffffff);p.setTextAlign(Paint.Align.CENTER);p.setTextSize(radius);
                c.drawText("+",a,b+radius*.32f,p);
            }
        }
        void stand(Canvas c,int side){
            float a=side==0?75:325;
            int[] brass={0xff5d310c,0xffffe08e,0xffb46624,0xffffd782,0xff613315};
            p.setShader(new LinearGradient(a-6,0,a+6,0,brass,null,Shader.TileMode.CLAMP));
            c.drawRoundRect(a-6,451,a+6,684,6,6,p);c.drawCircle(a,451,10,p);
            p.setShader(new LinearGradient(a-48,0,a+48,0,brass,null,Shader.TileMode.CLAMP));
            c.drawOval(a-48,675,a+48,696,p);p.setShader(null);
            for(int k=0;k<3;k++){
                int n=side*3+k;
                float b=Lounge.TRAY+72*k;
                p.setShader(new LinearGradient(a-63,0,a+63,0,brass,null,Shader.TileMode.CLAMP));
                c.drawOval(a-63,b-8,a+63,b+19,p);p.setShader(null);
                p.setColor(0xff8f5436);c.drawOval(a-61,b-13,a+61,b+10,p);
                for(int pass=0;pass<2;pass++)for(int j=0;j<5;j++){
                    int idx=12+n*5+j;
                    double angle=(j-.5+turns[n])*PI*2/5;
                    float depth=(float)cos(angle);
                    if(depth<-.6f){hit[idx].setEmpty();continue;}
                    if((depth>=0?1:0)==pass)
                        tile(c,idx,a+46*(float)sin(angle),b-25+10*depth,15+6*depth);
                }
            }
        }
        @Override protected void onDraw(Canvas c){
            c.save();c.scale(getWidth()/400f,getHeight()/800f);
            p.setColor(Color.WHITE);c.drawBitmap(sky,null,new RectF(0,0,400,330),p);
            lounge.draw(c,plan,carpet);
            for(int j=0;j<8;j++){
                float a=Lounge.x(plan,j),b=Lounge.y(plan,j);
                c.save();Lounge.tilt(c,j,a,b);
                tile(c,4+j,a,b,Lounge.radius(plan,j));c.restore();
            }
            stand(c,0);stand(c,1);
            p.setShader(new RadialGradient(200,546,25,new int[]{0xfff7e8ff,0xff7d2cea,0xff2b0d68},null,Shader.TileMode.CLAMP));
            c.drawRoundRect(175,521,225,571,11,11,p);p.setShader(null);
            p.setColor(0xffefbdff);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(1.4f);
            for(int j=0;j<4;j++)c.drawArc(181,527,219,565,j*90,74,false,p);
            p.setStyle(Paint.Style.FILL);
            for(int i=0;i<4;i++)tile(c,i,64+91*i,747,26);
            c.restore();
        }
        int find(float a,float b){
            for(int i=0;i<42;i++)if(hit[i].contains(a,b))return i;
            return -1;
        }
        final Runnable hold=()->{
            held=true;performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
            if(down<0)settings();
            else {int i=down;dialog=new AlertDialog.Builder(Home.this)
                .setItems(new String[]{"Заменить","Убрать","Настройки комнаты"},(d,n)->{
                    if(n==0)drawer(i);else if(n==1)set(i,-1);else settings();
                }).show();}
        };
        @Override public boolean onTouchEvent(MotionEvent e){
            float a=e.getX()*400/getWidth(),b=e.getY()*800/getHeight();
            float dx=a-x,dy=b-y;
            switch(e.getActionMasked()){
                case MotionEvent.ACTION_DOWN:
                    x=a;y=b;down=find(x,y);moved=held=false;
                    ring=down>=12?(down-12)/5:((x<145||x>255)&&y>=451&&y<680?
                        (x<200?0:3)+min(2,(int)((y-451)/72)):-1);
                    if(ring>=0)base=turns[ring];
                    postDelayed(hold,480);break;
                case MotionEvent.ACTION_MOVE:
                    if(hypot(dx,dy)>8){moved=true;removeCallbacks(hold);}
                    if(!held&&moved&&ring>=0&&abs(dx)>abs(dy)){turns[ring]=base+dx/54;invalidate();}
                    break;
                case MotionEvent.ACTION_CANCEL:
                    removeCallbacks(hold);if(ring>=0)turns[ring]=base;invalidate();break;
                case MotionEvent.ACTION_UP:
                    removeCallbacks(hold);
                    if(held)break;
                    if(ring>=0){
                        int step=round(turns[ring])%5;turns[ring]=step;
                        prefs.edit().putInt("turn"+ring,step).apply();invalidate();
                    }
                    if(-dy>46&&-dy>abs(dx))drawer(-1);
                    else if(!moved&&hypot(dx,dy)<10){
                        if(down>=0){if(slots[down]>=0)launch(slots[down]);else drawer(down);}
                        else if(abs(x-200)<34&&abs(y-546)<32){
                            prefs.edit().putBoolean("night",!prefs.getBoolean("night",false)).apply();skyline();invalidate();
                        }else if(y>670)drawer(-1);else settings();
                    }
            }
            return true;
        }
        @Override protected void onDetachedFromWindow(){removeCallbacks(hold);super.onDetachedFromWindow();}
    }
}
