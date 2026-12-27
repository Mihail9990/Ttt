package ru.holocube;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import java.io.*;

public class WaterRunner extends TransferRunner {
  boolean movie;
  File dir;

  public void onCreate(Bundle b) {
    movie = b != null && "1".equals(b.getString("movie"));
    super.onCreate(b);
  }

  public void onStart() {
    Bundle result = new Bundle();
    try {
      getTargetContext()
          .startActivity(
              new Intent(getTargetContext(), Home.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
      for (int i = 0;
          i < 300
              && (resumed == null
                  || resumed.scene.getWidth() == 0
                  || resumed.waterAssets.get(8) == null);
          i++) SystemClock.sleep(500);
      h = resumed;
      check(h != null && h.waterAssets.get(8) != null, "assets");
      s = h.scene;
      dir = new File(h.getExternalFilesDir(null), "water");
      dir.mkdirs();
      runOnMainSync(
          () -> {
            SharedPreferences real = h.pref;
            try {
              h.pref = h.getSharedPreferences("qa_water", 0);
              h.pref
                  .edit()
                  .clear()
                  .putBoolean("float", false)
                  .putBoolean("waterSound", false)
                  .putBoolean("autoSpin", false)
                  .putInt("iconFit", 1)
                  .apply();
              h.populate(true);
              s.resetPose(false);
              bitmap = Bitmap.createBitmap(s.getWidth(), s.getHeight(), Bitmap.Config.ARGB_8888);
              canvas = new Canvas(bitmap);
              s.onDraw(canvas);
              float scale = s.S, base = s.B;
              Scene.Cell cell = s.pool.get(37);
              String slot = cell.key;
              check(s.cells.contains(cell), "front face");
              String original = h.slot(slot);
              for (String id : h.names.keySet()) if (id.contains("documentsui")) h.put(slot, id);
              String id = h.slot(slot);
              s.onDraw(canvas);
              s.x0 = cell.cx;
              s.y0 = cell.cy;
              s.mode = slot;
              s.moved = false;
              s.hold.run();
              WaterMenu menu = h.water;
              check(menu != null && menu == s.tiles.menu, "hold");
              check(h.getWindow().getDecorView().isHardwareAccelerated(), "accelerated window");
              s.tiles.touch(1, s.x0, s.y0);
              capture(menu, "open", 1420, 0, -1);
              capture(menu, "splash", 525, 0, -1);
              capture(menu, "forming", 713, 0, -1);
              capture(menu, "contract", 866, 0, -1);
              capture(menu, "start", 128, 0, -1);
              capture(menu, "flow", 311, 0, -1);
              capture(menu, "pop", 1540, 75, 6);
              capture(menu, "ripple", 1540, 156, 6);
              capture(menu, "return", 1540, 270, -1);
              capture(menu, "end", 1540, 409, -1);
              if (movie) {
                for (int i = 0; i < 44; i++) {
                  int local = i * 50;
                  capture(
                      menu,
                      String.format(java.util.Locale.US, "frame%03d", i),
                      Math.min(local, 1550),
                      Math.max(0, local - 1550),
                      6);
                  if (local >= 1550)
                    capture(
                        menu,
                        String.format(java.util.Locale.US, "cancel%03d", i),
                        1550,
                        local - 1550,
                        -1);
                }
              }
              menu.closing = false;
              menu.selected = -1;
              menu.advance(menu.start + 1650);
              tap(menu, 1, 1);
              check(menu.closing && menu.selected < 0, "outside");
              menu.complete();
              s.onDraw(canvas);
              check(
                  s.tiles.idle()
                      && h.water == null
                      && h.slot(slot).equals(id)
                      && s.S == scale
                      && s.B == base,
                  "restore");
              write("restored");
              for (int i = 0; i < 7; i++) {
                s.tiles.begin(slot);
                WaterMenu w = h.water;
                w.advance(w.start + 1650);
                final int[] called = {0};
                w.actions.set(i, () -> called[0]++);
                tap(w, w.m.x[i], w.m.y[i]);
                check(w.selected == i && called[0] == 0, "deferred " + i);
                w.complete();
                w.complete();
                check(called[0] == 1 && s.tiles.idle(), "once " + i);
              }
              s.tiles.begin(slot);
              h.onBackPressed();
              check(h.water.closing && h.water.selected < 0, "back");
              h.water.complete();
              s.tiles.begin(slot);
              h.water.advance(h.water.start + 1100);
              s.tiles.touch(2, s.x0 + 40, s.y0 + 40);
              check(h.water.departing && s.tiles.dragging, "drag");
              h.water.complete();
              check(h.water == null && s.tiles.dragging && s.tiles.source == cell, "drag retained");
              s.tiles.cancel();
              s.tiles.begin(slot);
              WaterMenu interrupted = h.water;
              interrupted.advance(interrupted.start + 1400);
              interrupted.choose(4);
              h.onBackPressed();
              interrupted.complete();
              check(h.slot(slot).equals(id), "Back during pop");
              for (int action : new int[] {1, 3, 5, 4}) {
                s.tiles.begin(slot);
                WaterMenu realMenu = h.water;
                realMenu.advance(realMenu.start + 1400);
                realMenu.choose(action);
                realMenu.complete();
                if (action == 1) {
                  check(slot.equals(h.moving), "move");
                  h.moving = null;
                } else if (action == 3) {
                  View shortcut = h.root.getChildAt(1);
                  check(
                      shortcut != null && h.slot((String) shortcut.getTag()).equals(id),
                      "desktop add");
                  shortcut.performLongClick();
                  check(h.water != null && h.water.shortcut == shortcut, "desktop hold");
                  h.water.advance(h.water.start + 1450);
                  h.water.choose(4);
                  h.water.complete();
                  check(h.slot((String) shortcut.getTag()).isEmpty(), "desktop remove");
                } else if (action == 5) {
                  check(h.panel != null, "replace");
                  h.close();
                } else check(h.slot(slot).isEmpty(), "remove");
              }
              h.put(slot, original);
              h.set("dockRows", 4);
              h.set("waterQuality", 1);
              h.set("waterSize", 75);
              s.onDraw(canvas);
              s.tiles.begin("D0");
              WaterMenu dock = h.water;
              check(dock.titles.get(4).contains("панели"), "dock actions");
              capture(dock, "dock", 1400, 0, -1);
              dock.closing = false;
              dock.choose(4);
              s.cancelGesture();
              dock.complete();
              check(!h.slot("D0").isEmpty(), "cancelled action");
              h.set("waterQuality", 3);
              h.set("waterSize", 100);
              h.side.create();
              h.side.slide(1);
              h.side.section = 9;
              h.side.refresh();
              WaterMenu.preview(h);
              WaterMenu demo = h.water;
              demo.advance(demo.start + 1200);
              capture(demo, "preview", 1450, 0, -1);
              demo.choose(4);
              demo.complete();
              check(h.water == null && h.side.page != null, "preview");
              h.close();
            } catch (Throwable e) {
              error = e;
            } finally {
              h.pref = real;
            }
          });
      if (error != null) throw error;
      result.putString(
          "stream",
          "PASS accelerated window, water hold, 7 targets, move, add, replace, remove, desktop"
              + " shortcut, restore, interruption, dock, back, preview, drag");
      finish(Activity.RESULT_OK, result);
    } catch (Throwable e) {
      result.putString("stream", android.util.Log.getStackTraceString(e));
      finish(Activity.RESULT_CANCELED, result);
    }
  }

  void tap(WaterMenu w, float x, float y) {
    for (int action : new int[] {0, 1}) {
      MotionEvent e = MotionEvent.obtain(0, 0, action, x, y, 0);
      w.dispatchTouchEvent(e);
      e.recycle();
    }
  }

  void capture(WaterMenu w, String file, int ms, int elapsed, int choice) throws Exception {
    long now = SystemClock.uptimeMillis();
    w.closing = elapsed > 0;
    w.ms = ms;
    w.out = 0;
    w.selected = w.closing ? choice : -1;
    w.ix = choice < 0 ? w.m.cx : w.m.px[choice];
    w.iy = choice < 0 ? w.m.cy : w.m.py[choice];
    w.start = now - ms;
    w.exit = now - elapsed;
    w.impact = w.closing ? w.exit : now - 2000;
    s.onDraw(canvas);
    w.advance(now);
    w.surface.draw(canvas, w, now);
    write(file);
  }

  void write(String file) throws Exception {
    try (FileOutputStream stream = new FileOutputStream(new File(dir, file + ".jpg"))) {
      bitmap.compress(Bitmap.CompressFormat.JPEG, 96, stream);
    }
  }
}
