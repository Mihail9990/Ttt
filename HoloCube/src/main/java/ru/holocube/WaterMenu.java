package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.WaterMotion.*;

import android.appwidget.AppWidgetProviderInfo;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.net.Uri;
import android.os.SystemClock;
import android.view.*;
import android.widget.*;
import java.util.*;

/** One overlay per long press. The original touch stream stays with TileDrag. */
final class WaterMenu extends FrameLayout {
  final Home h;
  final Scene s;
  final View shortcut;
  final String key, id;
  final boolean demo;
  final ArrayList<String> titles = new ArrayList<>();
  final ArrayList<Runnable> actions = new ArrayList<>();
  final WaterMotion m;
  final WaterSurface surface;
  final WaterGL optics;
  final GlassMenu glass;
  final float speed, closeSpeed;
  final float[] liquid = new float[8], savedQuad = new float[8];
  float ax, ay, originSize, ix, iy, ms, out, pressX, pressY;
  long start, exit, impact, down;
  int pressed = -1, selected = -1;
  boolean closing, finished, drag, cancelled, aborted, departing;

  static void preview(Home h) {
    show(h, null, null);
  }

  static void show(Home h, String key, View shortcut) {
    if (h.water != null) return;
    WaterMenu w = new WaterMenu(h, key, shortcut);
    h.water = w;
    if (key != null && shortcut == null) h.scene.tiles.menu = w;
    h.root.addView(w, -1, -1);
    h.scene.invalidate();
    w.sound(0);
  }

  private WaterMenu(Home home, String slot, View app) {
    super(home);
    h = home;
    s = h.scene;
    key = slot;
    shortcut = app;
    demo = key == null;
    id = demo ? "" : h.slot(key);
    String name = demo ? "Предпросмотр" : h.names.get(id);
    options();
    speed = h.num("waterOpen", 100) * .01f;
    closeSpeed = h.num("waterClose", 100) * .01f;
    m = new WaterMotion(s.W, s.H, h.num("waterSize", 95), actions.size(), h.num("waterMotion", 80));
    anchor();
    int style = h.num("contextStyle", 0);
    glass = style == 0 ? null : new GlassMenu(this, style, name);
    surface = glass == null ? new WaterSurface(h, m, titles, name) : null;
    boolean gl =
        surface != null
            && surface.quality > 0
            && h.num("room", 0) != 7
            && h.getSystemService(android.app.ActivityManager.class)
                    .getDeviceConfigurationInfo()
                    .reqGlEsVersion
                >= 0x30000;
    optics = gl ? new WaterGL(this) : null;
    if (optics != null) addView(optics, -1, -1);
    setWillNotDraw(false);
    setClickable(true);
    setElevation(h.dp(15));
    setAccessibilityPane(name);
    start = SystemClock.uptimeMillis();
    impact = start - 2000;
  }

  private void setAccessibilityPane(String name) {
    if (android.os.Build.VERSION.SDK_INT >= 28) setAccessibilityPaneTitle(name);
    // Real focusable controls at the resting centres. Text and ink live on the surface.
    int diameter = round(m.pitch * 1.85f);
    for (int i = 0; i < titles.size(); i++) {
      final int index = i;
      View target = new View(h);
      target.setContentDescription(titles.get(i).replace('\n', ' '));
      target.setFocusable(true);
      target.setOnClickListener(v -> choose(index));
      FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(diameter, diameter);
      lp.leftMargin = round(m.px[i] - diameter * .5f);
      lp.topMargin = round(m.py[i] - diameter * .5f);
      if (glass != null) {
        GlassLayout g = glass.g;
        lp.width = round(g.w[i]);
        lp.height = round(g.h[i]);
        lp.leftMargin = round(g.x[i] - lp.width / 2f);
        lp.topMargin = round(g.y[i] - lp.height / 2f);
      }
      addView(target, lp);
    }
  }

  void positionTargets() {
    GlassLayout g = glass.g;
    for (int i = 0; i < g.n; i++) {
      View v = getChildAt(i);
      v.setX(g.x[i] - v.getWidth() / 2f);
      v.setY(g.y[i] - v.getHeight() / 2f);
    }
  }

  private void add(String title, Runnable action) {
    titles.add(title);
    actions.add(action);
  }

  private void options() {
    String pkg = id.split("/")[0];
    add("О приложении", () -> h.goApp(id));
    add(
        "Переместить\nпо касанию",
        () -> {
          h.moving = key;
          h.toast("Коснитесь места на экране, кубе или панели. Назад — отмена.");
        });
    add(
        "Поделиться",
        () ->
            h.startActivity(
                Intent.createChooser(
                    new Intent(Intent.ACTION_SEND)
                        .setType("text/plain")
                        .putExtra(
                            Intent.EXTRA_TEXT,
                            h.names.get(id)
                                + "\nhttps://play.google.com/store/apps/details?id="
                                + pkg),
                    "Поделиться")));
    add("На рабочий\nстол", () -> h.add(id, h.dp(48), h.dp(145)));
    add(
        shortcut != null
            ? "Убрать\nярлык"
            : !demo && key.startsWith("D") ? "Убрать\nс панели" : "Убрать\nс куба",
        () -> {
          h.put(key, "");
          if (shortcut != null) h.desktop();
        });
    add("Заменить", () -> h.drawer(key));
    add(
        "Удалить\nприложение",
        () -> h.startActivity(new Intent(Intent.ACTION_DELETE, Uri.parse("package:" + pkg))));
    if (demo) return;
    for (AppWidgetProviderInfo info : h.manager.getInstalledProviders()) {
      if (info.provider.getPackageName().equals(pkg)) {
        add("Виджеты", () -> h.widget(pkg));
        break;
      }
    }
    try {
      LauncherApps apps = h.getSystemService(LauncherApps.class);
      if (!apps.hasShortcutHostPermission()) return;
      List<ShortcutInfo> shortcuts =
          apps.getShortcuts(
              new LauncherApps.ShortcutQuery()
                  .setPackage(pkg)
                  .setQueryFlags(
                      LauncherApps.ShortcutQuery.FLAG_MATCH_DYNAMIC
                          | LauncherApps.ShortcutQuery.FLAG_MATCH_MANIFEST),
              android.os.Process.myUserHandle());
      int count = 0;
      if (shortcuts != null)
        for (ShortcutInfo item : shortcuts) {
          if (!item.isEnabled()) continue;
          add(item.getShortLabel().toString(), () -> apps.startShortcut(item, null, null));
          if (++count == 3) break;
        }
    } catch (SecurityException ignored) {
      /* The default HOME app can change mid-query. */
    }
  }

  void anchor() {
    if (demo) {
      ax = s.W * .5f;
      ay = s.H * .835f;
      originSize = h.dp(33);
    } else if (shortcut != null) {
      ax = shortcut.getX() - s.getX() + shortcut.getWidth() / 2f;
      ay = shortcut.getY() - s.getY() + shortcut.getHeight() / 2f;
      originSize = shortcut.getWidth() / 2f;
    } else {
      Scene.Cell cell = s.tiles.source;
      if (cell == null) return;
      ax = cell.cx;
      ay = cell.cy;
      originSize = 0;
      for (int i = 0; i < 8; i += 2)
        originSize = max(originSize, max(abs(cell.q[i] - ax), abs(cell.q[i + 1] - ay)));
    }
  }

  void sound(int index) {
    if (glass == null && h.on("waterSound")) h.waterAssets.play(index);
  }

  boolean arc() {
    return glass != null && glass.arc != null;
  }

  void advance(long now) {
    if (!closing) ms = max(0, (now - start) * speed);
    else if (departing) out = min(1, (now - exit) / 155f);
    else out = min(1, (now - exit) * closeSpeed / (arc() ? (selected >= 0 ? 560f : 400f) : (selected >= 0 ? 440f : 495f)));
    anchor();
    if (departing) {
      ax = mix(ax, s.tiles.x, ease(out));
      ay = mix(ay, s.tiles.y, ease(out));
    }
    if (glass != null) {
      m.stage = ease(ms / 495) * (1 - ease(out));
      m.time = ms * .001f;
    } else m.frame(ms, out, selected, ax, ay, ix, iy, now - impact);
    if (closing) m.time += (now - exit) * .001f;
    if (arc()) glass.arc.advance();
  }

  boolean animatingStage() {
    return closing || ms < 1070;
  }

  // Scene computes its normal coordinates each frame. No saved pose or position changes.
  void stage(Scene scene) {
    if (demo) return;
    if (glass != null) {
      if (arc()) {
        scene.Y += glass.g.shiftY * m.stage;
        scene.S *= mix(1, glass.g.cubeScale, m.stage);
        if (shortcut != null) {
          shortcut.setScaleX(glass.arc.scale());
          shortcut.setScaleY(glass.arc.scale());
        }
      }
      if (glass.g.style == GlassLayout.WHEEL && shortcut != null) {
        shortcut.setScaleX(1 - m.stage);
        shortcut.setScaleY(1 - m.stage);
      }
      return;
    }
    DockLayout dock = scene.panel;
    int rows = dock.count / DockLayout.COLUMNS;
    // Fit even a four-row dock without moving saved shortcuts or the base.
    dock.step = mix(dock.step, min(dock.step, scene.H * .15f / rows), m.stage);
    dock.top = dock.bottom - rows * dock.step;
    dock.lastY = dock.bottom - .5f * dock.step;
    dock.radius = min(dock.radius, .445f * dock.step);
    float bottom = dock.top - h.dp(6);
    float span = scene.B - scene.Y + 1.36f * scene.S + .36f * scene.R;
    float space = bottom - (m.cy + m.radius * m.aspect);
    float scale = mix(1, Scene.limit(space / span, .35f, .79f), m.stage);
    float lift = (scene.B - scene.Y) * scale;
    scene.S *= scale;
    scene.R *= scale;
    scene.X = mix(scene.X, m.cx, m.stage);
    scene.B = mix(scene.B, bottom - .36f * scene.R, m.stage);
    scene.Y = scene.B - lift;
  }

  void liquidTile(Canvas c, Scene.Cell cell) {
    if (glass != null) {
      if (glass.g.style == GlassLayout.WHEEL && m.stage >= .99f) return;
      c.save();
      float scale = arc() ? glass.arc.scale() : glass.g.style == GlassLayout.WHEEL ? 1 - m.stage : 1 + .06f * m.stage;
      c.scale(scale, scale, cell.cx, cell.cy);
      s.tile(c, cell, cell.q);
      c.restore();
      return;
    }
    float w = m.icon * (.035f + .105f * (1 - m.open));
    for (int i = 0; i < 8; i += 2) {
      float dx = cell.q[i] - cell.cx, dy = cell.q[i + 1] - cell.cy;
      liquid[i] = cell.cx + dx * (1 + w * (float) sin(ms * .011 + i)) - w * dy;
      liquid[i + 1] = cell.cy + dy * (1 + w * (float) cos(ms * .016 + i)) - w * abs(dy);
    }
    // Keep the real back face and tile finish when returning to the exact pose.
    float[] q = cell.q;
    System.arraycopy(q, 0, savedQuad, 0, 8);
    System.arraycopy(liquid, 0, q, 0, 8);
    s.tile(c, cell, q);
    System.arraycopy(savedQuad, 0, q, 0, 8);
  }

  @Override
  protected void dispatchDraw(Canvas c) {
    long now = SystemClock.uptimeMillis();
    advance(now);
    if (out >= 1) {
      if (!finished) {
        finished = true;
        post(this::complete);
      }
      return;
    }
    if (glass != null) {
      glass.draw(c, now);
      if (animatingStage() || glass.g.moving && !glass.held) postInvalidateOnAnimation();
      else if (arc()) postInvalidateDelayed(32);
      return;
    }
    if (optics != null) optics.update();
    surface.draw(c, this, now);
    if (!animatingStage() && pressed < 0 && now - impact > 900) {
      if (m.movement > 0) postInvalidateDelayed(surface.quality == 0 ? 50 : 24);
    } else postInvalidateOnAnimation();
  }

  // The child texture is clipped to the exact same contour as the moving rim.
  // During EGL startup and for software previews the original mesh fills the gap.
  boolean drawRefraction(Canvas c) {
    if (optics == null || !c.isHardwareAccelerated()) return false;
    boolean use = optics.ready;
    optics.setAlpha(use ? m.open * .9f * m.icon : .001f);
    super.dispatchDraw(c);
    return use;
  }

  @Override
  protected void onSizeChanged(int w, int hgt, int oldW, int oldH) {
    if (oldW > 0 && (oldW != w || oldH != hgt)) post(this::dismiss);
  }

  @Override
  public boolean onInterceptTouchEvent(MotionEvent event) {
    return true;
  }

  @Override
  public boolean onTouchEvent(MotionEvent e) {
    if (closing || h.water != this) return true;
    float x = e.getX(), y = e.getY();
    int a = e.getActionMasked();
    if (a == MotionEvent.ACTION_DOWN) {
      cancelled = drag = false;
      down = SystemClock.uptimeMillis();
      pressX = ix = x;
      pressY = iy = y;
      impact = down;
      if (glass != null) glass.down(x, y, down);
      pressed = hit(x, y);
    } else if (a == MotionEvent.ACTION_CANCEL || a == MotionEvent.ACTION_POINTER_DOWN) {
      pressed = -1;
      cancelled = true;
      back();
    } else if (a == MotionEvent.ACTION_MOVE) {
      if (hypot(x - pressX, y - pressY) > h.dp(9)) drag = true;
      if (glass != null && drag) {
        glass.move(x, y, SystemClock.uptimeMillis());
        positionTargets();
        pressed = -1;
        cancelled = true;
      }
      if (pressed >= 0 && hit(x, y) != pressed) {
        pressed = -1;
        cancelled = true;
      }
      if (drag && pressed < 0) {
        ix = x;
        iy = y;
        impact = SystemClock.uptimeMillis() - 48;
      }
    } else if (a == MotionEvent.ACTION_UP) {
      if (glass != null) glass.release(SystemClock.uptimeMillis());
      if (pressed >= 0 && hit(x, y) == pressed) choose(pressed);
      else if (!cancelled && !drag && pressed < 0) close(-1, x, y);
      pressed = -1;
    }
    invalidate();
    return true;
  }

  int hit(float x, float y) {
    return glass == null ? m.hit(x, y) : glass.g.hit(x, arc() ? y - glass.arc.drift : y);
  }

  void choose(int which) {
    if (closing || h.water != this || (glass == null ? m.size[which] < m.pitch * .88f : ms < (arc() ? 650 : 450)))
      return;
    if (h.on("waterHaptic")) performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
    if (glass == null) close(which, m.x[which], m.y[which]);
    else close(which, glass.g.x[which], glass.g.y[which]);
  }

  void startDrag() {
    if (ms < 65) {
      dismiss();
      return;
    }
    departing = aborted = closing = true;
    exit = SystemClock.uptimeMillis();
    s.invalidate();
    invalidate();
  }

  void back() {
    if (!closing) close(-1, m.cx, m.cy);
    else aborted = true;
  }

  private void close(int choice, float x, float y) {
    selected = choice;
    pressed = -1;
    closing = true;
    exit = impact = SystemClock.uptimeMillis();
    ix = x;
    iy = y;
    sound(choice < 0 ? 2 : 1);
    s.invalidate();
    invalidate();
  }

  void complete() {
    if (h.water != this) return;
    int action = selected;
    dismiss();
    if (aborted || demo || action < 0 || !h.active || !id.equals(h.slot(key))) return;
    try {
      actions.get(action).run();
    } catch (RuntimeException unavailable) {
      h.toast("Действие недоступно");
    }
  }

  void dismiss() {
    if (h.water != this) return;
    h.water = null;
    if (s.tiles.menu == this) {
      s.tiles.menu = null;
      if (!s.tiles.dragging) s.tiles.source = null;
    }
    if (shortcut != null) {
      shortcut.setScaleX(1);
      shortcut.setScaleY(1);
    }
    h.root.removeView(this);
    s.invalidate();
  }
}
