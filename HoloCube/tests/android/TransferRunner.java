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
          checkCaptureSlider();
          checkTargets();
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
      result.putString("stream","PASS capture slider, overlap release, full exit, repeat zone, cube, dock, both menus, four neighbours, hover, return, magnet, cancel, empty, 834 cube and 50 dock hits");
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

  void point(Scene.Cell expected, float x, float y) {
    TileDrag drag = s.tiles;
    drag.x = x;
    drag.y = y;
    drag.footprint();
    drag.target = drag.find();
    check(drag.target == expected, "target at " + x + "," + y);
  }

  void checkCaptureSlider() {
    android.widget.LinearLayout controls = h.box(false);
    h.category(controls, 4);
    android.widget.SeekBar slider = null;
    for (int i = 1; i < controls.getChildCount(); i++) {
      View label = controls.getChildAt(i - 1);
      if (label instanceof android.widget.TextView &&
          ((android.widget.TextView) label).getText().toString().startsWith("Зона переключения")) {
        slider = (android.widget.SeekBar) controls.getChildAt(i);
        break;
      }
    }
    check(slider != null && slider.getMax() == 30 && slider.getProgress() == 0, "default 70%");
    for (int percent : new int[]{71, 80, 90, 95, 100, 70}) {
      slider.setProgress(percent - 70);
      check(h.num(TileMotion.CAPTURE_KEY, -1) == percent, "saved capture area");
      for (Scene.Cell[] pair : new Scene.Cell[][] {
          {s.quick[1], s.quick[2]}, {s.pool.get(40), s.pool.get(41)}}) {
        Scene.Cell a = pair[0], b = pair[1];
        point(a, a.cx, a.cy);
        float radius = b.cx - b.q[0];
        float fraction = (float) Math.sqrt(percent / 100.0);
        if (percent < 100) point(a, b.cx - radius * (fraction + .02f), b.cy);
        point(b, b.cx - radius * (fraction - .02f), b.cy);
      }
    }
    s.tiles.target = null;
  }

  void checkTargets() {
    TileDrag drag = s.tiles;
    Scene.Cell a = s.quick[1], b = s.quick[2], above = s.quick[6];
    Scene.Cell top = s.quick[16];
    h.put(top.key, h.slot(a.key));
    for (int style = 0; style <= 1; style++) {
      h.set("swap", style);
      drag.source = s.pool.get(40);
      drag.dragging = true;
      point(a, a.cx, a.cy);
      drag.prepare(a, 400, 70);
      check(a.motion.lift == 1 && a.motion.travel == style, "dock swap");
      point(a, (a.cx+b.cx)/2 + 1, a.cy);
      point(a, b.cx - s.panel.radius * .9f, b.cy);
      point(b, b.cx - s.panel.radius * .8f, b.cy);
      point(a, a.cx, a.cy);
      point(a, a.cx, (a.cy+above.cy)/2 - 1);
      point(above, above.cx, above.cy);
      point(top, top.cx, top.cy);
      float topClear = top.cy - s.panel.radius - drag.radius();
      point(top, top.cx, topClear + 2);
      point(null, top.cx, topClear - 1);
      drag.prepare(a, 500, 70);
      check(a.motion.lift == 0 && a.motion.travel == 0, "return");
      drag.cancel();
    }
    Scene.Cell center = s.pool.get(40), right = s.pool.get(41);
    point(center, center.cx, center.cy);
    point(center, (center.cx+right.cx)/2 + 1, center.cy);
    point(right, right.cx, right.cy);
    float edge = right.q[2];
    float clear = edge + drag.radius();
    point(right, clear - 2, right.cy);
    h.set("releaseArea", 70);
    point(null, clear - 2, right.cy);
    h.set("releaseArea", 100);
    point(right, right.cx, right.cy);
    point(null, clear + 1, right.cy);

    float outer = s.X + (1 + 2 * s.thickness / 3) * s.S * 8 / 7;
    float out = outer + drag.radius();
    s.enteredCube = true;
    drag.extract = 1;
    drag.x = out - 2;
    drag.y = s.Y;
    drag.updateTarget();
    check(s.boundary.active == 0, "still overlaps");
    drag.x = out + 6;
    drag.updateTarget();
    check(s.boundary.active == 1, "missed full exit");
    s.boundary.advance(s.rot, s.boundary.duration);
    drag.y += s.S * .4f;
    drag.updateTarget();
    check(s.boundary.active == 0, "side drift");
    drag.x = out - 2;
    drag.updateTarget();
    drag.x = out + 1;
    drag.updateTarget();
    check(s.boundary.active == 1, "re-entry at different position");
    s.rot.copy(new Rotation());
    s.boundary.reset();
    s.turned = s.enteredCube = false;
  }

  void allSlots(){
    int total=0;
    for(int rows=1;rows<=4;rows++){
      s.panel.layout(s.W,s.H,s.d,rows,24);
      s.drawBar(canvas);
      for(int i=0;i<rows*5;i++){
        point(s.quick[i], s.panel.x(i), s.panel.y(i));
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
          tile.cx = (tile.q[0]+tile.q[4])/2;
          tile.cy = (tile.q[1]+tile.q[5])/2;
          s.cells.add(tile);
        }
        for(Scene.Cell tile:s.cells){
          float[] q=tile.q;
          String hit=s.hit((q[0]+q[4])*.5f,(q[1]+q[5])*.5f);
          check(hit.equals(tile.key),"hit "+tile.key);
          point(tile, tile.cx, tile.cy);
          point(tile, tile.cx + .95f*(q[0]-tile.cx), tile.cy);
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
    // Release just inside the neighbouring slot, outside its capture zone.
    if (layout == 0) x = (cell.cx+s.pool.get(41).cx)/2 + pos[0] + 1;
    else x = (cell.cx+s.quick[18].cx)/2 + pos[0] - 1;
    event(1,x,y);
    check(s.tiles.target == cell,"retained on release");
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
