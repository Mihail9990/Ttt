package ru.holocube;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import java.io.*;
import java.util.*;

public class TransferRunner extends Instrumentation {
  public void onCreate(Bundle b) { super.onCreate(b); start(); }
  Home h;
  Scene s;
  Canvas canvas;
  Bitmap bitmap;
  volatile Home resumed;
  public void callActivityOnResume(Activity a) {
    super.callActivityOnResume(a);
    if(a instanceof Home) resumed=(Home)a;
  }
  Throwable error;
  public void onStart() {
    Bundle result = new Bundle();
    try {
      Intent i = new Intent(getTargetContext(), Home.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      getTargetContext().startActivity(i);
      for (int j=0; j<240 && (resumed==null || resumed.scene.getWidth()==0); j++) SystemClock.sleep(500);
      h=resumed;
      check(h!=null && h.scene.getWidth()>0,"activity not laid out");
      s = h.scene;
      android.util.Log.i("HCQA","ready");
      runOnMainSync(() -> {
        SharedPreferences real = h.pref;
        try {
          h.pref = h.getSharedPreferences("qa", 0);
          h.pref.edit().clear().putBoolean("float",false).putBoolean("glow",false)
             .putBoolean("particles",false).putBoolean("rays",false).putInt("dockRows",4)
             .putInt("swap",1).putInt("rotationMode",5).apply();
          h.populate(true);
          s.resetPose(false);
          bitmap = Bitmap.createBitmap(s.getWidth(),s.getHeight(),Bitmap.Config.ARGB_8888);
          canvas = new Canvas(bitmap);
          s.onDraw(canvas);
          check(s.panel.count == 20 && s.B + s.R*.3f < s.panel.top,"panel");
          for(int k=0;k<20;k++) check(s.quickAt(s.quick[k].cx,s.quick[k].cy)==s.quick[k],"D"+k);
          transfer(0,s.pool.get(40),"cube");
          transfer(1,s.quick[19],"panel");
          checkEmptyAndCancel();
          allSlots();
          h.pref.edit().putInt("magnet",0).apply();
          check(!s.snapEnabled(),"zero magnet");
          h.pref.edit().putInt("magnet",100).apply();
          check(s.snapEnabled(),"full magnet");
        } catch(Throwable e) {error=e;}
        finally {h.pref=real;}
      });
      if(error!=null) throw error;
      result.putString("stream","PASS cube, dock, both menus, four neighbours, hover, return, magnet, cancel, empty, 834 cube and 50 dock hits");
      finish(Activity.RESULT_OK,result);
    } catch(Throwable e) {
      result.putString("stream",android.util.Log.getStackTraceString(e));
      finish(Activity.RESULT_CANCELED,result);
    }
  }
  void check(boolean ok,String label) { if(!ok) throw new AssertionError(label); }
  void event(int action,float x,float y) {
    MotionEvent e = MotionEvent.obtain(0,0,action,x,y,0);
    h.drawerGesture.touch(e);
    e.recycle();
  }
  void shot(String name) throws Exception {
    try(FileOutputStream out=new FileOutputStream(new File(h.getExternalFilesDir(null), name+".png"))) {
      bitmap.compress(Bitmap.CompressFormat.PNG,100,out);
    }
  }
  void checkEmptyAndCancel() throws Exception {
    Scene.Cell slot=s.quick[8];
    String old=h.slot(slot.key);
    String id=h.names.keySet().iterator().next();
    for(int action:new int[]{MotionEvent.ACTION_CANCEL,MotionEvent.ACTION_UP}){
      if(action==MotionEvent.ACTION_UP) h.put(slot.key,"");
      h.drawer(null);
      event(0,20,50);
      h.drawerGesture.begin(id);
      int[] pos=h.drawerGesture.origin;
      float x=slot.cx+pos[0],y=slot.cy+pos[1];
      event(2,x,y);
      event(action,x,y);
      if(action==MotionEvent.ACTION_CANCEL) check(h.slot(slot.key).equals(old),"cancelled");
      else {
        s.cube(canvas,320);
        check(h.slot(slot.key).equals(id),"empty");
      }
      check(s.tiles.idle(),"idle");
    }
  }

  void allSlots(){
    int total=0;
    for(int rows=1;rows<=4;rows++){
      s.panel.layout(s.W,s.H,s.d,rows,24);
      for(int i=0;i<rows*5;i++){
        check(s.hit(s.panel.x(i),s.panel.y(i)).equals("D"+i),"dock hit");
        total++;
      }
    }
    check(total==50,"dock count");
    total=0;
    for(int n=2;n<=7;n++){
      for(int f=0;f<6;f++){
        Rotation r=new Rotation();
        if(f<2) r.turn(0,f==0?-Math.PI/2:Math.PI/2,0);
        else if(f<4) r.turn(f==2?Math.PI/2:-Math.PI/2,0,0);
        else if(f==5) r.turn(0,Math.PI,0);
        float[][] axes=r.axes();
        s.cells.clear();
        for(int j=0;j<n*n;j++){
          int index=TileProjection.index(f,j,n);
          Scene.Cell tile=s.new Cell("C"+index);
          TileProjection.project(tile.q,axes,index,n,s.X,s.Y,s.S,.13f);
          TileProjection.project(tile.socket,axes,index,n,s.X,s.Y,s.S);
          s.cells.add(tile);
        }
        for(Scene.Cell tile:s.cells){
          float[] q=tile.q;
          String hit=s.hit((q[0]+q[4])*.5f,(q[1]+q[5])*.5f);
          check(hit.equals(tile.key),"hit "+tile.key);
          total++;
        }
      }
    }
    check(total==834,"cube count");
  }

  void transfer(int layout, Scene.Cell cell, String name) throws Exception {
    android.util.Log.i("HCQA",name);
    h.set("drawerLayout",layout);
    List<String> apps=new ArrayList<>(h.names.keySet());
    for(int i=0;i<20;i++) h.put("D"+i,apps.get(i%apps.size()));
    String old=h.slot(cell.key), id=apps.get(0).equals(old)?apps.get(1):apps.get(0);
    h.drawer(null);
    event(0,20,50);
    h.drawerGesture.begin(id);
    int[] pos=h.drawerGesture.origin;
    float x=cell.cx+pos[0], y=cell.cy+pos[1];
    event(2,x,y);
    s.cube(canvas,340);
    check(s.tiles.target==cell && cell.motion.lift==1 && cell.motion.travel==0,name+" target");
    for(Scene.Cell other:s.tiles.near)
      check(other!=null && other!=cell && other.motion.lift>0,name+" neighbours");
    event(1,x,y);
    check(s.tiles.dropping,name+" drop");
    for(int j=0;j<3;j++){
      bitmap.eraseColor(0xff16293a);
      s.cube(canvas,j==0?325:163);
      if(j<2) check(h.slot(cell.key).equals(old) && cell.motion.travel==0,name+" transfer");
      shot(name+j);
    }
    check(h.slot(cell.key).equals(id) && s.tiles.idle() && !h.pref.contains("M"),name+" finish");
  }
}
