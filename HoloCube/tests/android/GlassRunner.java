package ru.holocube;

import android.app.Activity;
import android.content.*;
import android.graphics.*;
import android.os.*;

public class GlassRunner extends WaterRunner {
  public void onStart() {
    Bundle result = new Bundle();
    try {
      getTargetContext()
          .startActivity(
              new Intent(getTargetContext(), Home.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
      for (int i = 0; i < 600 && (resumed == null || resumed.scene.getWidth() == 0); i++)
        SystemClock.sleep(500);
      h = resumed;
      s = h.scene;
      runOnMainSync(
          () -> {
            SharedPreferences real = h.pref;
            try {
              h.pref = h.getSharedPreferences("qa_glass", 0);
              h.pref
                  .edit()
                  .clear()
                  .putBoolean("float", false)
                  .putBoolean("autoSpin", false)
                  .putBoolean("waterHaptic", false)
                  .putInt("iconFit", 1)
                  .apply();
              h.populate(true);
              s.resetPose(false);
              bitmap = Bitmap.createBitmap(s.getWidth(), s.getHeight(), Bitmap.Config.ARGB_8888);
              canvas = new Canvas(bitmap);
              s.onDraw(canvas);
              Scene.Cell cell = s.pool.get(37);
              check(s.cells.contains(cell), "front");
              for (String id : h.names.keySet())
                if (id.contains("documentsui")) h.put(cell.key, id);
              s.onDraw(canvas);
              shot("spiral");
              float base = s.B, scale = s.S;
              for (int style = 1; style <= 3; style++) {
                h.set("contextStyle", style);
                s.mode = cell.key;
                s.x0 = cell.cx;
                s.y0 = cell.cy;
                s.moved = false;
                s.hold.run();
                WaterMenu w = h.water;
                check(w != null && w.glass != null, "open");
                s.tiles.touch(1, s.x0, s.y0);
                w.start = SystemClock.uptimeMillis() - 1500;
                s.onDraw(canvas);
                w.advance(SystemClock.uptimeMillis());
                w.glass.draw(canvas, SystemClock.uptimeMillis());
                shot("glass" + style);
                GlassLayout g = w.glass.g;
                for (int i = 0; i < g.n; i++) check(w.hit(g.x[i], g.y[i]) == i, "hit");
                int[] hits = {0};
                w.actions.set(5, () -> hits[0]++);
                tap(w, g.x[5], g.y[5]);
                check(w.selected == 5, "swap");
                w.complete();
                w.complete();
                check(hits[0] == 1, "once");
                s.onDraw(canvas);
                check(Math.abs(s.S - scale) < .1 && Math.abs(s.B - base) < .1, "pose restored");
                WaterMenu.preview(h);
                w = h.water;
                w.back();
                w.complete();
                check(h.water == null, "back");
              }
            } catch (Throwable e) {
              error = e;
            } finally {
              if (h.water != null) h.water.dismiss();
              h.pref = real;
            }
          });
      if (error != null) throw error;
      result.putString(
          "stream", "PASS spiral, arc, wheel, plates, touch, one action, back and restore");
      finish(Activity.RESULT_OK, result);
    } catch (Throwable e) {
      result.putString("stream", android.util.Log.getStackTraceString(e));
      finish(Activity.RESULT_CANCELED, result);
    }
  }
}
