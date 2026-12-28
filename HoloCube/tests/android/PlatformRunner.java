package ru.holocube;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.os.*;
import android.view.*;
import android.widget.*;

public class PlatformRunner extends TransferRunner {
  SharedPreferences previous;
  volatile boolean glReady;

  public void onStart() {
    Bundle result = new Bundle();
    try {
      getTargetContext()
          .startActivity(
              new Intent(getTargetContext(), Home.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
      for (int i = 0;
          i < 600
              && (resumed == null
                  || resumed.scene.getWidth() == 0
                  || resumed.waterAssets.get(8) == null);
          i++) SystemClock.sleep(500);
      h = resumed;
      check(h != null && h.scene.getWidth() > 0, "home");
      s = h.scene;
      runOnMainSync(
          () -> {
            previous = h.pref;
            try {
              h.pref = h.getSharedPreferences("qa_lights", 0);
              h.pref
                  .edit()
                  .clear()
                  .putBoolean("waterSound", false)
                  .putBoolean("autoSpin", false)
                  .putBoolean("float", false)
                  .putInt("iconFit", 1)
                  .putInt("dockRows", 2)
                  .putInt("base", 78)
                  .apply();
              h.populate(true);
              s.resetPose(false);
              bitmap = Bitmap.createBitmap(s.getWidth(), s.getHeight(), Bitmap.Config.ARGB_8888);
              canvas = new Canvas(bitmap);
              check(
                  !h.on("rays")
                      && h.on("particles")
                      && h.on("basePulse")
                      && h.on("mist") && h.on("mistTwist")
                      && h.on("lightTwist")
                      && h.on("cubeReflection"),
                  "defaults");
              LinearLayout lights = h.box(false);
              h.category(lights, 3);
              int sliders = 0;
              boolean foundCone = false;
              for (int i = 0; i < lights.getChildCount(); i++) {
                View child = lights.getChildAt(i);
                if (child instanceof SeekBar) sliders++;
                if (child instanceof Switch
                    && ((Switch) child).getText().toString().equals("Световой конус")) {
                  Switch control = (Switch) child;
                  foundCone = true;
                  check(!control.isChecked(), "default off");
                  control.performClick();
                  check(h.on("rays"), "cone on");
                  control.performClick();
                  check(!h.on("rays"), "cone off");
                }
              }
              check(foundCone, "cone switch");
              check(sliders >= 10, "sliders");
              s.onDraw(canvas);
              shot("platform_default");
              h.pref.edit().putBoolean("particles", false).putInt("mistDensity", 65)
                  .putInt("mistColor", 2).apply();
              s.onDraw(canvas);
              shot("platform_mist");
              h.pref.edit().remove("particles").remove("mistDensity").remove("mistColor").apply();
              h.pref.edit().putBoolean("rays", true).apply();
              s.onDraw(canvas);
              shot("platform_cone");
              h.pref
                  .edit()
                  .putBoolean("rays", false)
                  .putInt("lightCount", 80)
                  .putInt("lightTrail", 70)
                  .putInt("lightSize", 50)
                  .apply();
              for (int i = 0; i < 12; i++) {
                s.rot.turn(.012, .05, 0);
                s.platform.flow.advance(s.rot, .025f, 40, true, true);
              }
              s.onDraw(canvas);
              check(s.platform.flow.twist > .2, "twist");
              shot("platform_turn");
              for (int rows = 1; rows <= 4; rows++) {
                h.set("dockRows", rows);
                s.onDraw(canvas);
                check(s.B + .30f * s.R < s.panel.top, "dock overlap " + rows);
              }
              h.pref
                  .edit()
                  .putBoolean("particles", false)
                  .putBoolean("lightTwist", false)
                  .putBoolean("basePulse", false)
                  .putBoolean("mist", false)
                  .putBoolean("cubeReflection", false)
                  .apply();
              s.onDraw(canvas);
              check(s.platform.flow.twist == 0 && s.platform.flow.pulse == 0, "effects disabled");
              shot("platform_quiet");
              h.set("waterQuality", 4);
              WaterMenu.preview(h);
              check(h.water.optics == null && h.water.surface.quality == 0, "eco");
              h.water.dismiss();
              h.set("waterQuality", 2);
              WaterMenu.preview(h);
              check(h.water.optics != null, "ES3");
            } catch (Throwable ex) {
              error = ex;
            }
          });
      if (error != null) throw error;
      for (int i = 0; i < 90 && !glReady; i++) {
        SystemClock.sleep(1000);
        runOnMainSync(() -> glReady = h.water != null && h.water.optics.ready);
      }
      check(glReady, "shader startup");
      SystemClock.sleep(5000);
      runOnMainSync(
          () -> {
            h.water.dismiss();
            h.pref = previous;
            s.invalidate();
          });
      result.putString(
          "stream",
          "PASS platform, cone, swirl, pulse, reflection, 4 dock sizes, eco, OpenGL ES 3");
      finish(Activity.RESULT_OK, result);
    } catch (Throwable e) {
      if (h != null && previous != null)
        runOnMainSync(
            () -> {
              h.close();
              h.pref = previous;
            });
      result.putString("stream", android.util.Log.getStackTraceString(e));
      finish(Activity.RESULT_CANCELED, result);
    }
  }
}
