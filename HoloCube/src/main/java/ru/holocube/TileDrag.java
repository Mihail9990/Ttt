package ru.holocube;

import static java.lang.Math.*;

import android.appwidget.AppWidgetProviderInfo;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.net.Uri;
import android.os.*;
import android.view.*;
import android.widget.*;
import java.util.*;

final class TileDrag {
  final Scene s;
  final Home h;
  Scene.Cell source, target;
  boolean dragging, dropping;
  String drawerId;
  final float[] footprint = new float[8];

  void fromDrawer(String id, float px, float py) {
    // This temporary tile has no slot. The drawer always keeps the original app.
    drawerId = id;
    source = s.new Cell("M");
    source.hue = h.tint();
    source.nz = 1;
    dragging = true;
    extract = 1;
    lean = 0;
    x = px;
    y = py;
    s.externalDrag = true;
    s.invalidate();
  }

  void dropDrawer(float cx, float cy, float radius) {
    source.cx = cx;
    source.cy = cy;
    for (int i = 0; i < 8; i += 2) {
      source.q[i] = cx + s.unit[i] * radius;
      source.q[i + 1] = cy + s.unit[i + 1] * radius;
    }
    dropping = true;
    elapsed = 0;
    duration = h.slot(target.key).isEmpty() ? 310 : 650;
    s.save();
    s.invalidate();
  }
  float x, y, lean, elapsed, duration, extract;

  LinearLayout menu;
  final Scene.Cell[] near = new Scene.Cell[4];
  final ArrayList<Scene.Cell> raised = new ArrayList<>();

  TileDrag(Scene scene) {
    s = scene;
    h = s.h;
  }

  boolean idle() {
    return source == null;
  }

  void begin(String key) {
    int index = Integer.parseInt(key.substring(1));
    source = key.startsWith("D") ? s.quick[index] : s.pool.get(index);
    x = s.x0;
    y = s.y0;
    extract = lean = 0;
    s.finishTurn();
    showMenu(key);
    s.invalidate();
  }

  void dismissMenu() {
    if (menu == null) return;
    menu = null;
    if (!dragging) source = null;
    s.invalidate();
  }

  void cancel() {
    if (menu != null) h.close();
    source = target = null;
    drawerId = null;
    dragging = dropping = false;
    s.endEdge();
    for (Scene.Cell shortcut : s.quick) shortcut.motion.travel = 0;
    for (Scene.Cell cell : s.pool) cell.motion.travel = 0;
    s.invalidate();
  }

  void hideMenu() {
    LinearLayout old = menu;
    menu = null;
    h.panel = null;
    old.setEnabled(false);
    old.animate()
        .alpha(0)
        .scaleX(.88f)
        .scaleY(.88f)
        .setDuration(115)
        .withEndAction(() -> h.root.removeView(old));
  }

  void option(LinearLayout list, String title, Runnable run) {
    TextView b = h.label(title, 15);
    b.setMinHeight(h.dp(44));
    b.setGravity(Gravity.CENTER_VERTICAL);
    b.setBackground(h.glass(0x163f8fae, 0x214d9abc));
    b.setOnClickListener(
        v -> {
          h.close();
          try {
            run.run();
          } catch (RuntimeException ex) {
            h.toast("Действие недоступно");
          }
        });
    list.addView(b, -1, -2);
  }

  void showMenu(String key) {
    String id = h.slot(key), pkg = id.split("/")[0];
    LinearLayout l = h.box(false);
    menu = h.panel = h.box(false);
    menu.setBackground(h.glass(0xf0111b31, 0x888accec));
    menu.setElevation(h.dp(12));
    menu.setPadding(h.dp(7), h.dp(5), h.dp(7), h.dp(7));
    ScrollView scroll = new ScrollView(h);
    scroll.addView(l);
    menu.addView(scroll, -1, -2);
    TextView name = h.label(h.names.get(id), 17);
    name.setTextColor(0xff99e2ff);
    name.setSingleLine();
    l.addView(name);
    try {
      LauncherApps apps = h.getSystemService(LauncherApps.class);
      if (apps.hasShortcutHostPermission()) {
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
            option(l, "↗   " + item.getShortLabel(), () -> apps.startShortcut(item, null, null));
            if (++count == 3) break;
          }
      }
    } catch (SecurityException ignored) {
    }
    option(l, "ⓘ   О приложении", () -> h.goApp(id));
    for (AppWidgetProviderInfo info : h.manager.getInstalledProviders()) {
      if (info.provider.getPackageName().equals(pkg)) {
        option(l, "▦   Виджеты", () -> h.widget(pkg));
        break;
      }
    }
    option(
        l,
        "↗   Поделиться",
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
    option(
        l,
        "↔   Переместить по касанию",
        () -> {
          h.moving = key;
          h.toast("Коснитесь места на экране, кубе или панели. Назад — отмена.");
        });
    option(l, "⇄   Заменить", () -> h.drawer(key));
    option(l, "＋   На рабочий стол", () -> h.add(id, h.dp(48), h.dp(145)));
    option(
        l, key.startsWith("D") ? "−   Убрать с панели" : "−   Убрать с куба", () -> h.put(key, ""));
    option(
        l,
        "×   Удалить приложение",
        () -> h.startActivity(new Intent(Intent.ACTION_DELETE, Uri.parse("package:" + pkg))));
    int w = min(h.dp(226), (int) s.W - h.dp(16));
    int maxHeight = (int) max(y, s.H - y) - h.dp(38);
    menu.measure(
        View.MeasureSpec.makeMeasureSpec(w, View.MeasureSpec.EXACTLY),
        View.MeasureSpec.makeMeasureSpec(maxHeight, View.MeasureSpec.AT_MOST));
    int height = menu.getMeasuredHeight();
    FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(w, height);
    lp.leftMargin = (int) Scene.limit(x - w * .5f, h.dp(8), s.W - w - h.dp(8));
    lp.topMargin = (int) (y > s.H / 2 ? y - height - h.dp(30) : y + h.dp(30));
    h.root.addView(menu, lp);
    menu.setPivotY(y > s.H / 2 ? height : 0);
    menu.setScaleX(.86f);
    menu.setScaleY(.75f);
    menu.setAlpha(0);
    menu.animate().scaleX(1).scaleY(1).alpha(1).setDuration(180);
  }

  void touch(int a, float px, float py) {
    if (dropping) return;
    if (a == MotionEvent.ACTION_CANCEL || a == MotionEvent.ACTION_POINTER_DOWN) {
      cancel();
      return;
    }
    if (!dragging && a == MotionEvent.ACTION_MOVE && hypot(px - s.x0, py - s.y0) > 6 * s.d) {
      dragging = true;
      hideMenu();
    }
    if (!dragging) return;
    lean = Scene.limit(lean + (px - x) * .25f, -8, 8);
    x = px;
    y = py;
    updateTarget();
    if (a == MotionEvent.ACTION_UP) {
      dropping = true;
      elapsed = 0;
      duration = target != null && !h.slot(target.key).isEmpty() ? 380 : 300;
      s.save();
    }
    s.invalidate();
  }

  float radius() {
    return drawerId == null ? 1.16f * s.S / h.num("grid", 3) : h.dp(70) * .5f;
  }

  // The same four screen corners drive rendering, socket release and edge turns.
  void footprint() {
    float r = radius();
    double angle = drawerId == null ? toRadians(lean) : 0;
    float c = r * (float) cos(angle), sn = r * (float) sin(angle);
    for (int i = 0; i < 8; i += 2) {
      float u = s.unit[i], v = s.unit[i+1];
      footprint[i] = x + c * u - sn * v;
      footprint[i+1] = y + sn * u + c * v;
    }
  }

  void updateTarget() {
    footprint();
    if (extract >= 1) s.rotateAtEdge(x, y);
    target = find();
  }

  Scene.Cell find() {
    if (drawerId != null && h.folderTarget("", x, y) != null) return null;
    boolean dock = s.panel.containsDrag(x, y);
    Scene.Cell candidate = dock ? s.quickAt(x, y) : s.pick(x, y);
    if (candidate != null && candidate.captures(x, y))
      return candidate == source ? null : candidate;
    if (target == null) return null;
    boolean wasDock = target.key.startsWith("D");
    if (!wasDock && !s.cells.contains(target)) return null;
    if (h.slot(target.key).isEmpty())
      return candidate != null && dock == wasDock ? target : null;
    return s.boundary.holds(target.q, footprint, h.num("releaseArea", 100)) ? target : null;
  }

  void frame(float ms) {
    raised.clear();
    Arrays.fill(near, null);
    if (!dragging) return;
    lean *= exp(-ms / 90);
    extract = min(1, extract + ms / 165);
    if (dropping) {
      elapsed += ms;
      return;
    }
    updateTarget();
    if (target == null) return;
    if (target.key.startsWith("D")) {
      for (int i = 0; i < s.panel.count; i++) consider(s.quick[i]);
    } else {
      for (Scene.Cell cell : s.cells) consider(cell);
    }
  }

  private final float[] distances = new float[4];

  private void consider(Scene.Cell cell) {
    if (cell == source || cell == target || h.slot(cell.key).isEmpty()) return;
    cell.distance = (float) hypot(cell.cx - x, cell.cy - y);
    TileMotion.consider(near, distances, cell, cell.distance);
  }

  float progress() {
    return dropping ? min(1, elapsed / duration) : 0;
  }

  void prepare(Scene.Cell cell, float ms, float pitch) {
    float goal = 0;
    boolean fly = false;
    if (cell == source) goal = dragging ? 1 : .5f;
    else if (cell == target && !h.slot(cell.key).isEmpty()) {
      goal = 1;
      fly = TileMotion.preSwap(drawerId != null, dropping, h.num("swap", 0));
    } else {
      for (Scene.Cell other : near) {
        if (cell != other) continue;
        goal = TileMotion.wave(cell.distance, cell.key.startsWith("D") ? s.panel.step : pitch);
        if (drawerId != null && target != null) goal = max(.2f, goal);
      }
    }
    cell.motion.update(ms, goal, fly);
    if (cell.motion.lift > 0 || cell.motion.travel > 0 || cell == source) raised.add(cell);
  }

  final float[] swapping = new float[8];

  void raisedTile(Canvas c, Scene.Cell cell, float pitch) {
    if (cell.key.startsWith("D")) pitch = s.panel.radius * 2;
    float z = TileMotion.smooth(cell.motion.lift);
    float flight = TileMotion.smooth(cell.motion.travel);
    float dx = cell.nx * pitch * .52f * z, dy = (cell.ny * .52f - .09f) * pitch * z;
    float scale = 1 + z * .09f;
    // Keep the hovering tile clear of the one under the pointer.
    float hover = TileMotion.smooth(max(0, cell.motion.lift * 2 - 1));
    if (cell.key.startsWith("D")) dy = -pitch * .4f * z;
    if (cell != source && hover > 0) {
      float side = cell.cx < s.X ? -1 : 1;
      if (cell.cx + side * pitch * 1.6f > s.W || cell.cx + side * pitch * 1.6f < 0) side = -side;
      dx += (side * pitch * 1.05f - dx) * hover;
      dy -= pitch * .32f * hover;
    }
    if (drawerId != null && cell == target) {
      // Keep the lifted tile fully on screen, even at the top edge.
      float margin = min(.75f * pitch, min(s.W, s.H) * .5f);
      dx = Scene.limit(cell.cx + dx, margin, s.W - margin) - cell.cx;
      dy = Scene.limit(cell.cy + dy, margin, s.H - margin) - cell.cy;
    }
    if (flight > 0 && source != null) {
      dx += (source.cx - cell.cx - dx) * flight;
      dy +=
          (source.cy - cell.cy - dy - pitch * .25f) * flight
              - pitch * .65f * (float) sin(PI * flight);
    }
    if (dropping && cell == target && drawerId != null) {
      float exit = TileMotion.drawerExit(progress());
      dx += (s.W * .5f - cell.cx - dx) * exit;
      dy += (s.H + pitch - cell.cy - dy) * exit;
      scale *= 1 - .9f * exit;
    } else if (dropping && cell == target) {
      float t = TileMotion.landing(progress());
      dx += (source.cx - cell.cx - dx) * t;
      dy += (source.cy - cell.cy - dy) * t;
      scale += (1 - scale) * t;
    }
    float[] quad = cell.q;
    if (flight > 0 && source != null) {
      float morph =
          dropping && cell == target
              ? flight + (1 - flight) * TileMotion.smooth(progress())
              : flight;
      quad = swapping;
      for (int i = 0; i < 8; i += 2) {
        int a = TileMotion.corner(cell.q, i), b = TileMotion.corner(source.q, i);
        quad[i] = cell.q[a] + morph * (source.q[b] - source.cx - cell.q[a] + cell.cx);
        quad[i + 1] =
            cell.q[a + 1] + morph * (source.q[b + 1] - source.cy - cell.q[a + 1] + cell.cy);
      }
    }
    c.save();
    c.translate(dx, dy);
    c.scale(scale, scale, cell.cx, cell.cy);
    s.tile(c, cell, quad);
    c.restore();
  }

  void top(Canvas c, float pitch) {
    if (!dragging) return;
    if (drawerId != null) {
      if (!dropping) return; // The drawer overlay follows the finger until release.
      float t = h.slot(target.key).isEmpty() ? TileMotion.smooth(progress())
          : TileMotion.drawerSeat(progress());
      TileMotion.drawerQuad(s.floating, source.q, target.q, t);
      boolean dock = target.key.startsWith("D");
      s.paintTile(c, target, t == 1 ? target.q : s.floating, drawerId,
          dock ? s.fit("dockFit") : s.cover, dock);
      if (progress() >= 1) complete();
      return;
    }
    Scene.Cell dest = target == null ? source : target;
    float t = TileMotion.landing(progress()), f = TileMotion.smooth(extract);
    if (!dropping && extract >= 1) {
      s.tile(c, source, footprint);
      return;
    }
    float px = x, py = y;
    float startX = source.cx + source.nx * pitch * .26f;
    float startY = source.cy + (source.ny * .26f - .045f) * pitch;
    px = startX + (px - startX) * f;
    py = startY + (py - startY) * f;
    px += (dest.cx - px) * t;
    py += (dest.cy - py) * t - pitch * .18f * (float) sin(PI * progress());
    float r = radius();
    float[] quad = s.floating;
    for (int i = 0; i < 8; i += 2) {
      int from = TileMotion.corner(source.q, i), to = TileMotion.corner(dest.q, i);
      float vx = source.q[from] - source.cx, vy = source.q[from + 1] - source.cy;
      vx += (s.unit[i] * r - vx) * f;
      vy += (s.unit[i + 1] * r - vy) * f;
      quad[i] = px + vx + (dest.q[to] - dest.cx - vx) * t;
      quad[i + 1] = py + vy + (dest.q[to + 1] - dest.cy - vy) * t;
    }
    c.save();
    c.rotate(lean, px, py);
    s.tile(c, source, quad);
    c.restore();
    if (progress() >= 1) complete();
  }

  void complete() {
    if (!dropping) return;
    if (target != null) {
      SharedPreferences.Editor edit = h.pref.edit();
      if (drawerId == null) edit.putString(source.key, h.slot(target.key));
      edit.putString(target.key, drawerId == null ? h.slot(source.key) : drawerId).apply();
      s.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
      target.motion.lift = target.motion.travel = 0;
    }
    source.motion.lift = 0;
    cancel();
  }
}
