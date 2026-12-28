package ru.holocube;

import android.app.*;
import android.appwidget.*;
import android.content.*;
import android.content.pm.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.hardware.*;
import android.net.Uri;
import android.os.*;
import android.provider.Settings;
import android.text.*;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.io.*;
import java.util.*;

public class Home extends Activity implements SensorEventListener {
  float tilt;
  SensorManager sensor;
  String moving;
  SharedPreferences pref;
  float d;
  Scene scene;
  FrameLayout root;
  LinearLayout panel;
  AppWidgetHost host;
  AppWidgetManager manager;
  boolean active;
  Bitmap atlas, photo;
  final TileArtwork artwork = new TileArtwork();
  HashMap<String, Bitmap> icons = new HashMap<>();
  LinkedHashMap<String, String> names = new LinkedHashMap<>();

  int dp(float n) {
    return Math.round(n * d);
  }

  int num(String k, int def) {
    return pref.getInt(k, def);
  }

  float f(String k, float def) {
    return pref.getFloat(k, def);
  }

  boolean on(String k) {
    return pref.getBoolean(k, !k.equals("rays"));
  }

  private static final Spin.Mode[] ROTATION_MODES = Spin.Mode.values();

  Spin.Mode rotationMode() {
    return ROTATION_MODES[num("rotationMode", 0)];
  }

  void set(String key, int n) {
    pref.edit().putInt(key, n).apply();
    if (key.equals("rotationMode")) {
      scene.finishTurn();
      if (side.preview != null) side.preview.finishTurn();
      if (scene.snapEnabled() && rotationMode().locks()) scene.settle(android.os.SystemClock.uptimeMillis());
    }
    if (key.equals("room")) updateWall();
    if (side != null
        && (key.equals("room") || key.equals("dim") || key.equals("zoom") || key.equals("pan")))
      side.background();
    scene.invalidate();
  }

  String slot(String key) {
    return pref.getString(key, "");
  }

  void put(String key, String value) {
    pref.edit().putString(key, value).apply();
    scene.invalidate();
  }

  void toast(String msg) {
    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
  }

  int tint() {
    if (num("theme", 0) == 8) return Color.rgb(num("red", 75), num("green", 220), num("blue", 255));
    if (num("theme", 0) == 9)
      return new int[] {
            0xff56deff,
            0xffffbb58,
            0xfff366ff,
            0xff65aaff,
            0xffffdbad,
            0xffff8741,
            0xffc19aff,
            0xff56deff
          }
          [num("room", 0)];
    return new int[] {
          0xff4deaff,
          0xff45cfff,
          0xffffbc58,
          0xfff1ffff,
          0xff8992be,
          0xffcb7aff,
          0xffff6089,
          0xff52ffd2
        }
        [num("theme", 0)];
  }

  WaterAssets waterAssets;
  WaterMenu water;

  protected void onDestroy() {
    if (water != null) water.dismiss();
    waterAssets.release();
    super.onDestroy();
  }

  protected void onCreate(Bundle state) {
    super.onCreate(state);
    pref = getSharedPreferences("home", 0);
    d = getResources().getDisplayMetrics().density;
    root = new FrameLayout(this);
    root.setOnApplyWindowInsetsListener(
        (v, i) -> {
          v.setPadding(
              i.getSystemWindowInsetLeft(),
              i.getSystemWindowInsetTop(),
              i.getSystemWindowInsetRight(),
              i.getSystemWindowInsetBottom());
          return i;
        });
    sensor = getSystemService(SensorManager.class);
    if (!pref.contains("autoSpin"))
      pref.edit()
          .putBoolean("autoSpin", !on("manual") && !pref.getBoolean("aligned", false))
          .remove("aligned")
          .apply();
    waterAssets = new WaterAssets(this);
    scene = new Scene(this);
    side = new SettingsPage(this);
    root.addView(scene);
    setContentView(root);
    try (InputStream in = getAssets().open("rooms.png")) {
      atlas = BitmapFactory.decodeStream(in);
    } catch (Exception ignored) {
    }
    photo = BitmapFactory.decodeFile(new File(getFilesDir(), "photo").getPath());
    host = new AppWidgetHost(this, 313);
    manager = AppWidgetManager.getInstance(this);

    scene.post(this::desktop);
    if (on("intro")) {
      pref.edit().putBoolean("intro", false).apply();
      toast(
          "Для настроек проведите вправо от левого края. Свайп вверх по фону откроет"
              + " приложения.");
    }
  }

  void load() {
    PackageManager pm = getPackageManager();
    Intent intent = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);
    List<ResolveInfo> list = pm.queryIntentActivities(intent, 0);
    list.sort(new ResolveInfo.DisplayNameComparator(pm));
    names.clear();
    for (ResolveInfo r : list) {
      ActivityInfo a = r.activityInfo;
      if (a.packageName.equals(getPackageName())) continue;
      String key = new ComponentName(a.packageName, a.name).flattenToString();
      names.put(key, r.loadLabel(pm).toString());
      if (!icons.containsKey(key)) {
        Drawable dr = r.loadIcon(pm);
        Bitmap b = Bitmap.createBitmap(112, 112, Bitmap.Config.ARGB_8888);
        dr.setBounds(0, 0, 112, 112);
        dr.draw(new Canvas(b));
        icons.put(key, b);
      }
    }
    icons.keySet().retainAll(names.keySet());
    if (!names.isEmpty() && on("first")) {
      populate(true);
    }
  }

  void populate(boolean initial) {
    if (names.isEmpty()) {
      toast("Нет доступных приложений");
      return;
    }
    int n = num("grid", 3);
    String[] slots = LayoutOrder.fill(names.keySet(), n);
    SharedPreferences.Editor edit = pref.edit();
    for (int i = 0; i < slots.length; i++) edit.putString("C" + i, slots[i]);
    if (initial) {
      for (int i = 0; i < 5; i++) edit.putString("D" + i, slots[4 * n * n + i % (n * n)]);
      edit.putBoolean("first", false);
    }
    edit.apply();
    if (initial) scene.defaultAngle();
    scene.save();
    scene.invalidate();
  }

  protected void onStart() {
    super.onStart();
    try {
      host.startListening();
    } catch (Exception ignored) {
    }
  }

  protected void onStop() {
    host.stopListening();
    super.onStop();
  }

  protected void onResume() {
    super.onResume();
    active = true;
    load();
    if (paged()) ((PagedDrawer) panel.getTag()).filter();
    updateWall();
    scene.invalidate();
  }

  protected void onPause() {
    drawerGesture.cancel();
    active = false;
    scene.tiles.complete();
    scene.cancelGesture();
    if (water != null || side.page != null) close();
    sensor.unregisterListener(this);
    scene.finishTurn();
    scene.save();
    super.onPause();
  }

  protected void onNewIntent(Intent i) {
    drawerGesture.cancel();
    super.onNewIntent(i);
    scene.tiles.complete();
    scene.cancelGesture();
    close();
  }

  public void onBackPressed() {
    if (water != null && !water.departing) {
      water.back();
      return;
    }
    if (drawerGesture.cancel()) return;
    if (paged() && ((PagedDrawer) panel.getTag()).back()) return;
    if (side.page != null) {
      side.back();
      return;
    }
    if (!scene.tiles.idle()) {
      scene.tiles.complete();
      scene.cancelGesture();
      return;
    }
    moving = null;

    if (panel != null && panel.getTag() instanceof GridView && num("menu", 0) != 1) {
      LinearLayout old = panel;
      GridView grid = (GridView) panel.getTag();
      if (num("menu", 0) == 0)
        for (int i = 0; i < grid.getChildCount(); i++) {
          View v = grid.getChildAt(i);
          v.animate()
              .translationX(scene.X - v.getLeft() - v.getWidth() / 2)
              .translationY(scene.Y - grid.getTop() - v.getTop() - v.getHeight() / 2)
              .scaleX(.2f)
              .scaleY(.2f)
              .setDuration(240);
        }
      else old.animate().scaleY(.05f);
      old.animate()
          .alpha(0)
          .setDuration(270)
          .withEndAction(
              () -> {
                if (panel == old) close();
              });
    } else close();
  }

  void launchSlot(String key) {
    String id = slot(key);
    if (id.contains("|")) {
      folder(key);
      return;
    }
    if (names.containsKey(id)) launch(id);
    else drawer(key);
  }

  void launch(String id) {
    try {
      startActivity(
          Intent.makeMainActivity(ComponentName.unflattenFromString(id))
              .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED));
      close();
    } catch (Exception e) {
      toast("Приложение недоступно");
      load();
    }
  }

  void go(String action) {
    try {
      startActivity(new Intent(action));
    } catch (Exception e) {
      toast("Недоступно на устройстве");
    }
  }

  void shade() {
    try {
      Object s = getSystemService("statusbar");
      s.getClass().getMethod("expandNotificationsPanel").invoke(s);
    } catch (Exception e) {
      toast("Потяните от верхнего края экрана");
    }
  }

  Rect source(int i) {
    int w = atlas.getWidth() / 3, h = atlas.getHeight() / 2;
    return new Rect(i % 3 * w + 3, i / 3 * h + 3, (i % 3 + 1) * w - 3, (i / 3 + 1) * h - 3);
  }

  public void onAccuracyChanged(Sensor s, int accuracy) {}

  public void onSensorChanged(SensorEvent e) {
    tilt = .87f * tilt + .13f * Scene.limit(e.values[0] * .016f, -.13f, .13f);
  }

  void updateWall() {
    if (num("room", 0) == 7) {
      getWindow().setBackgroundDrawable(new ColorDrawable(0));
      getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WALLPAPER);
    } else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SHOW_WALLPAPER);
    sensor.unregisterListener(this);
    tilt = 0;
    Sensor acc = sensor.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
    if (acc != null && active && !on("static"))
      sensor.registerListener(this, acc, SensorManager.SENSOR_DELAY_UI);
  }

  void wall(Canvas c, float w, float h, Paint p) {
    int i = num("room", 0);
    if (i == 7) {
      c.drawColor(Color.argb(num("dim", 75), 3, 6, 25));
      return;
    }
    Bitmap b = i == 6 ? photo : atlas;
    if (b == null) {
      c.drawColor(0xff080f23);
      return;
    }
    Rect r = i == 6 ? new Rect(0, 0, b.getWidth(), b.getHeight()) : source(i);
    float k = Math.max(w / r.width(), h / r.height()) * num("zoom", 100) / 100;
    float x = (w - r.width() * k) * Scene.limit(num("pan", 50) / 100f + tilt, 0, 1),
        y = (h - r.height() * k) / 2;
    p.setShader(null);
    p.setColor(-1);
    c.drawBitmap(b, r, new RectF(x, y, x + r.width() * k, y + r.height() * k), p);
    c.drawColor(Color.argb(num("dim", 75), 3, 6, 25));
  }

  GradientDrawable glass(int bg, int edge) {
    GradientDrawable g = new GradientDrawable();
    g.setColor(bg);
    g.setCornerRadius(dp(19));
    g.setStroke(dp(1), edge);
    return g;
  }

  LinearLayout box(boolean horizontal) {
    LinearLayout l = new LinearLayout(this);
    l.setOrientation(horizontal ? 0 : 1);
    l.setGravity(Gravity.CENTER_VERTICAL);
    return l;
  }

  TextView label(String s, int size) {
    TextView v = new TextView(this);
    v.setText(s);
    v.setTextSize(size);
    v.setTextColor(-1);
    v.setPadding(dp(12), dp(10), dp(12), dp(10));
    return v;
  }

  void action(LinearLayout l, String s, Runnable run) {
    TextView b = label(s, 16);
    b.setMinHeight(dp(49));
    b.setGravity(Gravity.CENTER_VERTICAL);
    b.setBackground(Prism.glass(this, 0x453d5b83, 0x60111934, 0x445a9ac4, 14));
    b.setOnClickListener(v -> run.run());
    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
    lp.bottomMargin = dp(6);
    l.addView(b, lp);
  }

  void slider(LinearLayout l, String title, String key, int def, int low, int high) {
    boolean timing = key.equals(HoldTime.APP) || key.equals(HoldTime.STAND);
    TextView t =
        label(timing ? HoldTime.label(key, num(key, def)) : title + "   " + num(key, def), 14);
    l.addView(t);
    SeekBar s = new SeekBar(this);
    s.setMax(high - low);
    if (timing) s.setContentDescription(HoldTime.label(key, num(key, def)));
    if (side.page != null) {
      s.setThumbTintList(android.content.res.ColorStateList.valueOf(side.accent()));
      s.setProgressTintList(android.content.res.ColorStateList.valueOf(side.accent()));
    }
    s.setProgress(num(key, def) - low);
    s.setOnSeekBarChangeListener(
        new SeekBar.OnSeekBarChangeListener() {
          public void onProgressChanged(SeekBar b, int n, boolean user) {
            set(key, n + low);
            t.setText(timing ? HoldTime.label(key, n + low) : title + "   " + (n + low));
            if (timing) b.setContentDescription(t.getText());
          }

          public void onStartTrackingTouch(SeekBar b) {}

          public void onStopTrackingTouch(SeekBar b) {}
        });
    l.addView(s, -1, dp(34));
  }

  void toggle(LinearLayout l, String name, String key) {
    Switch s = new Switch(this);
    if (side.page != null) {
      android.content.res.ColorStateList tint =
          new android.content.res.ColorStateList(
              new int[][] {{android.R.attr.state_checked}, {}},
              new int[] {side.accent(), 0xff8392ac});
      s.setThumbTintList(tint);
    }
    s.setText(name);
    s.setChecked(
        (key.equals("autoSpin") || key.equals("snapFaces"))
            ? pref.getBoolean(key, false)
            : on(key));
    s.setPadding(dp(10), 0, dp(10), 0);
    s.setOnCheckedChangeListener(
        (v, b) -> {
          pref.edit().putBoolean(key, b).apply();
          if (key.equals("static")) updateWall();
          scene.invalidate();
        });
    l.addView(s, -1, dp(48));
  }

  void choose(LinearLayout l, String title, String key, String... options) {
    action(
        l,
        title + "   ·   " + options[num(key, 0)],
        () ->
            new AlertDialog.Builder(this)
                .setTitle(title)
                .setSingleChoiceItems(
                    options,
                    num(key, 0),
                    (dialog, i) -> {
                      set(key, i);
                      dialog.dismiss();
                      if (side.page != null) side.refresh();
                      else close();
                    })
                .show());
  }

  SettingsPage side;

  final DrawerGesture drawerGesture = new DrawerGesture(this);

  public boolean dispatchTouchEvent(MotionEvent e) {
    if (water != null) return super.dispatchTouchEvent(e);
    if (drawerGesture.touch(e)) return true;
    return (side != null && side.touch(e)) || super.dispatchTouchEvent(e);
  }

  void cancelTouch(MotionEvent e) {
    MotionEvent cancel = MotionEvent.obtain(e);
    cancel.setAction(MotionEvent.ACTION_CANCEL);
    super.dispatchTouchEvent(cancel);
    cancel.recycle();
  }

  boolean paged() {
    return panel != null && panel.getTag() instanceof PagedDrawer;
  }

  void close() {
    if (water != null) water.dismiss();
    side.reset();
    if (panel != null) {
      getSystemService(InputMethodManager.class).hideSoftInputFromWindow(panel.getWindowToken(), 0);
      root.removeView(panel);
      panel = null;
    }
    scene.setVisibility(View.VISIBLE);
  }

  LinearLayout sheet(String title, boolean full) {
    close();
    moving = null;
    panel = box(false);
    panel.setPadding(dp(12), dp(8), dp(12), dp(10));
    panel.setBackground(glass(0xf5081022, 0x883acdff));
    panel.setClickable(true);
    LinearLayout bar = box(true);
    bar.addView(new Prism(this), dp(40), dp(40));
    TextView heading = label(title, 20);
    heading.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
    heading.setLetterSpacing(.015f);
    bar.addView(heading, new LinearLayout.LayoutParams(0, -2, 1));
    TextView exit = label("✕", 20);
    exit.setOnClickListener(v -> onBackPressed());
    bar.addView(exit);
    panel.addView(bar);
    View rule = new View(this);
    rule.setBackground(
        new GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT, new int[] {0x0031caff, tint(), 0x0031caff}));
    panel.addView(rule, -1, dp(1));
    int height = full ? -1 : Math.max(dp(180), (int) (scene.getHeight() * .48));
    root.addView(panel, new FrameLayout.LayoutParams(-1, height, Gravity.BOTTOM));
    if (full) return panel;
    ScrollView scroll = new ScrollView(this);
    LinearLayout body = box(false);
    scroll.addView(body);
    panel.addView(scroll, -1, -1);
    return body;
  }

  void cubeControls(LinearLayout l, int page) {
    if (page == 0) {
      choose(l, "Стиль куба", "material", "Голографический", "Графитовый");
      choose(l, "Иконки на кубе", "iconFit", "На подложке", "На всю плитку");
      slider(l, "Толщина плиток, %", "tileDepth", 13, 0, 22);
      slider(l, "Размер куба, %", "size", 86, 35, 100);
      slider(l, "Высота парения", "lift", 32, 0, 75);
      slider(l, "Иконок в ряду", "grid", 3, 2, 7);
      action(
          l,
          "Заполнить куб",
          () ->
              new AlertDialog.Builder(this)
                  .setTitle("Заполнить все шесть граней?")
                  .setMessage(
                      "Расстановка на кубе будет заменена. Если приложений мало, список повторится."
                          + " Панель и рабочий стол сохранятся.")
                  .setNegativeButton("Отмена", null)
                  .setPositiveButton(
                      "Заполнить",
                      (dialog, which) -> {
                        populate(false);
                        side.refresh();
                      })
                  .show());
      slider(l, "Скругление", "round", 29, 0, 65);
      slider(l, "Зазор", "gap", 6, 2, 22);
      slider(l, "Плотность стекла", "solid", 235, 60, 255);
    } else if (page == 1) {
      standTiming(l);
      slider(l, "Размер платформы", "base", 95, 40, 125);
      toggle(l, "Левитация", "float");
      toggle(l, "Перспектива при переносе", "depth");
      toggle(l, "Показывать платформу", "showBase");
      l.addView(label("Включите «Показывать платформу», чтобы вернуть скрытую стойку.", 13));
    } else if (page == 2) {
      choose(
          l,
          "Подсветка",
          "theme",
          "Neon RGB",
          "Cyber Blue",
          "Gold",
          "Crystal",
          "Titanium",
          "Сирень",
          "Роза",
          "Мята",
          "Свой цвет",
          "По интерьеру");
      if (num("theme", 0) == 8) {
        slider(l, "Красный", "red", 75, 0, 255);
        slider(l, "Зелёный", "green", 220, 0, 255);
        slider(l, "Синий", "blue", 255, 0, 255);
      }
      slider(l, "Яркость контуров", "brightness", 100, 0, 100);
      toggle(l, "Свечение плиток", "glow");
      toggle(l, "Световой конус", "rays");
      toggle(l, "Свечение платформы", "baseGlow");
      toggle(l, "Пульсация платформы", "basePulse");
      toggle(l, "Отражение куба на полу", "cubeReflection");
      toggle(l, "Частицы", "particles");
      slider(l, "Количество частиц, %", "lightCount", 25, 0, 100);
      slider(l, "Скорость частиц, %", "lightSpeed", 40, 1, 100);
      slider(l, "Размер частиц, %", "lightSize", 30, 1, 100);
      slider(l, "Длина светового следа, %", "lightTrail", 15, 0, 100);
      toggle(l, "Реакция на вращение", "lightTwist");
      l.addView(label("Туманность", 18));
      toggle(l, "Дымка и световая пыль", "mist");
      choose(l, "Вид дымки", "mistStyle", "Спираль", "Облака");
      slider(l, "Плотность дымки, %", "mistDensity", 20, 0, 100);
      slider(l, "Яркость туманности, %", "mistBrightness", 30, 0, 100);
      slider(l, "Скорость движения, %", "mistSpeed", 25, 0, 100);
      slider(l, "Интенсивность завихрений, %", "mistSwirl", 20, 0, 100);
      slider(l, "Количество световой пыли, %", "mistDust", 25, 0, 100);
      toggle(l, "Реакция дымки на вращение", "mistTwist");
      choose(l, "Цвет дымки", "mistColor", "Цвет платформы", "Голубой", "Сиреневый",
          "Мятный", "Золотой", "Белый");
    } else {
      String[] modes = new String[ROTATION_MODES.length];
      for (Spin.Mode style : ROTATION_MODES) modes[style.ordinal()] = style.title;
      choose(l, "Режим вращения", "rotationMode", modes);
      Spin.Mode style = rotationMode();
      l.addView(label(style.hint, 13));
      if (style.magnetic()) {
        slider(l, "Сила притяжения, %", "magnet", 50, 0, 100);
        l.addView(label("При 0% куб остаётся под выбранным углом. Чем выше сила, тем раньше грань притягивается.", 13));
      }
      if (style == Spin.Mode.MECHANICAL) toggle(l, "Звук фиксации", "gearSound");
      if (!style.locks()) toggle(l, "Автовыравнивание граней", "snapFaces");
      slider(l, "Скорость доводки", "snapSpeed", 50, 0, 100);
      slider(l, "Плавность", "snapSmooth", 60, 0, 100);
      slider(l, "Чувствительность", "speed", 65, 20, 125);
      if (style != Spin.Mode.STEP) {
        slider(l, "Сила инерции", "power", on("inertia") ? 80 : 0, 0, 150);
        slider(l, "Замедление", "brake", 35, 0, 100);
      }
      toggle(l, "Поворот при переносе", "edgeTurns");
      slider(l, "Скорость поворота, %", "turnRate", 100, 50, 200);
      slider(l, "Повторное движение, dp", "repeatDp", 12, 4, 40);
      l.addView(
          label(
              "Куб повернётся, когда плитка полностью выйдет за его край. Для повтора потяните дальше за грань или верните плитку на куб и снова выведите за любой край.",
              13));
      toggle(l, "Автовращение", "autoSpin");
      slider(l, "Скорость автовращения", "autoSpeed", 20, 5, 100);
      action(
          l,
          "Выровнять куб",
          () -> {
            scene.resetPose(false);
            side.preview.finishTurn();
            side.preview.pose.copy(scene.rot);
            side.refresh();
          });
      action(
          l,
          "Исходное положение",
          () -> {
            scene.resetPose(true);
            side.preview.finishTurn();
            side.preview.pose.copy(scene.rot);
            side.refresh();
          });
    }
  }

  int appDelay() {
    return HoldTime.millis(num(HoldTime.APP, 10));
  }

  int standDelay() {
    return HoldTime.millis(num(HoldTime.STAND, 5));
  }

  void standTiming(LinearLayout l) {
    slider(l, "", HoldTime.STAND, 5, 1, 10);
    l.addView(label("Удерживайте нижнюю стойку до вибрации и потяните.", 13));
  }

  void category(LinearLayout l, int id) {
    switch (id) {
      case 0:
        cubeControls(l, 0);
        break;
      case 1:
        cubeControls(l, 3);
        break;
      case 2:
        cubeControls(l, 1);
        break;
      case 3:
        cubeControls(l, 2);
        break;
      case 4:
        action(l, "Все приложения", () -> drawer(null));
        choose(l, "Форма меню", "drawerLayout", "Стандарт", "Сетка 4 × 5");
        if (num("drawerLayout", 0) == 0) {
          choose(l, "Иконки в меню", "drawerFit", "Как на кубе", "На подложке", "На всю плитку");
          choose(l, "Анимация меню", "menu", "Сборка куба", "Стекло", "Проекция");
        }
        choose(l, "Обмен плиток", "swap", "А · Парение", "Б · Предварительный обмен");
        slider(l, "Зона переключения, %", TileMotion.CAPTURE_KEY, TileMotion.DEFAULT_CAPTURE, TileMotion.DEFAULT_CAPTURE, 100);
        l.addView(label("Чем меньше зона, тем ближе к центру соседней плитки нужно подвести палец. Действует на кубе и панели. Диапазон от 70 до 100%. По умолчанию 70%.", 13));
        slider(l, "Освобождение гнезда, %", "releaseArea", 100, 70, 100);
        l.addView(label("При 100% прежняя плитка возвращается, когда гнездо полностью свободно. Выбор другой ячейки переключает цель сразу.", 13));
        toggle(l, "Подсветка гнезда при переносе", "socketLight");
        slider(l, "Скорость анимаций, %", "motion", 100, 50, 180);
        slider(l, "", HoldTime.APP, 10, 1, 10);
        break;
      case 5:
        choose(l, "Свайп от левого края", "pageStyle", "Соседняя страница", "Поверх экрана");
        slider(l, "", HoldTime.APP, 10, 1, 10);
        standTiming(l);
        break;
      case 6:
        gallery(l);
        break;
      case 7:
        slider(l, "Рядов по 5 мест", "dockRows", 1, 1, DockLayout.MAX_ROWS);
        l.addView(label("Новые ряды добавляются сверху. Ярлыки скрытых рядов сохраняются.", 13));
        choose(l, "Иконки панели", "dockFit", "Как на кубе", "На подложке", "На всю плитку");
        slider(l, "Плотность стекла панели", "dockAlpha", 181, 0, 255);
        slider(l, "Размер значков панели", "dock", 24, 15, 29);
        toggle(l, "Часы и дата", "clock");
        action(l, "Добавить виджет", this::widget);
        break;
      case 9:
        choose(l, "Стиль", "contextStyle", "Водяное меню", "Голографическая дуга", "Радиальное меню", "Стеклянные пластины");
        action(l, "Посмотреть анимацию", () -> WaterMenu.preview(this));
        slider(l, "Размер меню, %", "waterSize", 95, 75, 100);
        slider(l, "Скорость открытия, %", "waterOpen", 100, 50, 200);
        slider(l, "Скорость закрытия, %", "waterClose", 100, 50, 200);
        toggle(l, "Вибрация при выборе", "waterHaptic");
        int style = num("contextStyle",0);
        if(style!=0){
          slider(l,"Прозрачность стекла, %","glassClear",60,0,100);
          slider(l,"Яркость подсветки, %","glassLight",75,0,100);
          slider(l,"Глубина, %","glassDepth",65,0,100);
          if(style!=3) {
            slider(l,"Инерция, %","glassInertia",55,0,100);
            slider(l,"Притяжение, %","glassMagnet",65,0,100);
          }
          if(style==1){
            choose(l, "Открытие дуги", "arcBuild", "Развёртывание", "Сборка из частиц");
            slider(l,"Яркость проекции, %","arcBeam",75,0,100);
            slider(l,"Рассеивание лучей, %","arcScatter",55,0,100);
            slider(l,"Парение дуги, %","arcFloat",35,0,100);
            slider(l,"Световая волна, %","arcWave",70,0,100);
            slider(l,"Выдвижение плитки, %","arcLift",6,0,12);
            slider(l,"Плотность туманности, %","arcMist",30,0,100);
            slider(l,"Яркость дымки, %","arcBrightness",45,0,100);
            slider(l,"Скорость частиц, %","arcSpeed",30,0,100);
            slider(l,"Световая пыль, %","arcDust",35,0,100);
          }
          break;
        }
        slider(l, "Прозрачность воды, %", "waterClear", 65, 0, 100);
        slider(l, "Преломление, %", "waterBend", 80, 0, 100);
        slider(l, "Блики и отражения, %", "waterLight", 95, 0, 100);
        slider(l, "Движение и волны, %", "waterMotion", 80, 0, 100);
        slider(l, "Количество капель, %", "waterDrops", 75, 0, 100);
        toggle(l, "Звуки воды", "waterSound");
        choose(
            l,
            "Качество воды",
            "waterQuality",
            "Авто",
            "Среднее",
            "Высокое",
            "Ультра",
            "Экономичный");
        break;
      case 8:
        action(l, "Выбрать домашний экран", () -> go(Settings.ACTION_HOME_SETTINGS));
        action(l, "Настройки Android", () -> go(Settings.ACTION_SETTINGS));
        break;
    }
  }

  void gallery(LinearLayout l) {
    String[] titles = {
      "Luxury Night", "Golden Palace", "Cyberpunk", "Space Station", "Modern Minimal", "Fireplace"
    };
    LinearLayout row = null;
    for (int j = 0; j < 6; j++) {
      int i = j;
      if (i % 2 == 0) {
        row = box(true);
        l.addView(row);
      }
      LinearLayout item = box(false);
      row.addView(item, new LinearLayout.LayoutParams(0, -2, 1));
      Rect r = source(i);
      ImageView v = new ImageView(this);
      v.setImageBitmap(Bitmap.createBitmap(atlas, r.left, r.top, r.width(), r.height()));
      v.setScaleType(ImageView.ScaleType.CENTER_CROP);
      item.setPadding(dp(4), 0, dp(4), 0);
      item.addView(v, -1, dp(100));
      item.addView(label(titles[i], 14));
      item.setOnClickListener(b -> set("room", i));
    }
    action(
        l,
        "Выбрать изображение",
        () ->
            startActivityForResult(new Intent(Intent.ACTION_OPEN_DOCUMENT).setType("image/*"), 9));
    action(l, "Системные обои", () -> set("room", 7));
    toggle(l, "Фиксировать фон при наклоне", "static");
    slider(l, "Затемнение", "dim", 75, 0, 210);
    slider(l, "Масштаб, %", "zoom", 100, 100, 180);
    slider(l, "Смещение", "pan", 50, 0, 100);
  }

  // Use the same delay as the cube while allowing GridView to intercept scrolling.
  void timedPress(View v, Runnable action) {
    v.setOnLongClickListener(
        view -> {
          action.run();
          return true;
        });
    v.setOnTouchListener(
        new View.OnTouchListener() {
          float startX, startY;
          boolean pending;
          final Runnable fire =
              () -> {
                if (!pending || !v.isShown() || !v.isAttachedToWindow()) return;
                pending = false;
                v.setPressed(false);
                v.performLongClick();
              };

          public boolean onTouch(View view, MotionEvent e) {
            int a = e.getActionMasked();
            if (a == MotionEvent.ACTION_DOWN) {
              startX = e.getX();
              startY = e.getY();
              pending = true;
              view.setPressed(true);
              view.postDelayed(fire, appDelay());
            } else if (a != MotionEvent.ACTION_MOVE
                || Math.hypot(e.getX() - startX, e.getY() - startY) > dp(7)) {
              boolean click = pending && a == MotionEvent.ACTION_UP;
              pending = false;
              view.removeCallbacks(fire);
              view.setPressed(false);
              if (click) view.performClick();
            }
            return true;
          }
        });
  }

  void drawer(String target) {
    if (num("drawerLayout", 0) == 1) {
      LinearLayout body = sheet("", true);
      body.removeAllViews();
      body.setPadding(dp(10), dp(8), dp(10), dp(4));
      body.setBackground(
          new GradientDrawable(
              GradientDrawable.Orientation.TL_BR,
              new int[] {0xff202124, 0xff0c091b, 0xff110d22, 0xff18220f}));
      PagedDrawer grid = new PagedDrawer(this, target);
      body.setTag(grid);
      grid.attach(body);
      body.setAlpha(0);
      body.animate().alpha(1).setDuration(180);
      return;
    }
    LinearLayout l = sheet(target == null ? "Приложения" : "Выберите приложение", true);
    EditText query = new EditText(this);
    panel.setBackground(Prism.glass(this, 0xeb172b47, 0xf3070c20, 0x6658bcec, 24));
    query.setHint("Поиск приложений");
    query.setHintTextColor(0xff9eb8d6);
    query.setTextColor(Color.WHITE);
    query.setTextSize(16);
    query.setBackground(glass(0x80101b33, 0x5076d8fa));
    query.setPadding(dp(18), 0, dp(14), 0);
    query.setSingleLine();
    LinearLayout.LayoutParams search = new LinearLayout.LayoutParams(-1, dp(47));
    search.topMargin = dp(14);
    search.bottomMargin = dp(17);
    l.addView(query, search);
    GridView grid = new GridView(this);
    panel.setTag(grid);
    grid.setNumColumns(4);
    grid.setVerticalSpacing(dp(10));
    grid.setHorizontalSpacing(dp(8));
    grid.setVerticalScrollBarEnabled(false);
    l.addView(grid, -1, -1);
    ArrayList<String> ids = new ArrayList<>(names.keySet());
    int style = num("menu", 0);
    panel.setAlpha(0);
    panel.animate().alpha(1).setDuration(210);
    if (style == 2) {
      panel.setPivotX(scene.X);
      panel.setPivotY(scene.B);
      panel.setScaleY(.05f);
      panel.animate().scaleY(1).setDuration(350);
    }
    android.util.LruCache<String, Bitmap> rendered = new android.util.LruCache<>(48);
    BaseAdapter adapter =
        new BaseAdapter() {
          public int getCount() {
            return ids.size();
          }

          public String getItem(int i) {
            return ids.get(i);
          }

          public long getItemId(int i) {
            return i;
          }

          public View getView(int i, View old, ViewGroup parent) {
            String id = ids.get(i);
            TextView v = label(names.get(id), 12);
            v.setPadding(dp(3), dp(10), dp(3), dp(9));

            v.setTextColor(0xffebf6ff);
            v.setGravity(Gravity.CENTER);
            v.setSingleLine();
            v.setEllipsize(TextUtils.TruncateAt.END);
            int size = Math.min(dp(64), Math.max(dp(30), grid.getColumnWidth() - dp(6)));
            Bitmap image = rendered.get(id);
            if (image == null || image.getWidth() != size) {
              image = scene.menuTile(id, size);
              rendered.put(id, image);
            }
            BitmapDrawable icon = new BitmapDrawable(getResources(), image);
            icon.setBounds(0, 0, size, size);
            v.setCompoundDrawables(null, icon, null, null);
            v.setCompoundDrawablePadding(dp(5));
            if (style == 0 && old == null && query.length() == 0) {
              v.post(
                  () -> {
                    v.setTranslationX(scene.X - v.getX() - v.getWidth() / 2);
                    v.setTranslationY(scene.Y - grid.getTop() - v.getY() - v.getHeight() / 2);
                    v.setScaleX(.3f);
                    v.setScaleY(.3f);
                    v.animate()
                        .translationX(0)
                        .translationY(0)
                        .scaleX(1)
                        .scaleY(1)
                        .setDuration(330 + i % 4 * 25);
                  });
            }
            v.setOnClickListener(view -> grid.performItemClick(view, i, i));
            if (target == null) timedPress(v, () -> drawerGesture.begin(id));
            return v;
          }
        };
    grid.setAdapter(adapter);
    grid.setOnItemClickListener(
        (parent, v, i, n) -> {
          String id = ids.get(i);
          if (target == null) launch(id);
          else {
            put(target, id);
            close();
            desktop();
          }
        });
    query.addTextChangedListener(
        new TextWatcher() {
          public void afterTextChanged(Editable e) {
            ids.clear();
            for (String k : names.keySet())
              if (names.get(k).toLowerCase().contains(e.toString().toLowerCase())) ids.add(k);
            adapter.notifyDataSetChanged();
          }

          public void beforeTextChanged(CharSequence s, int i, int n, int a) {}

          public void onTextChanged(CharSequence s, int i, int n, int a) {}
        });
  }

  void edit(String k) {
    LinearLayout l = sheet("Ярлык", false);
    String id = slot(k);
    action(l, "Заменить", () -> drawer(k));
    if (names.containsKey(id)) {
      action(
          l,
          "Переместить или поменять местами",
          () -> {
            close();
            moving = k;
            toast("Коснитесь места на экране, кубе или панели. Назад — отмена.");
          });
      action(
          l,
          "Добавить на рабочий стол",
          () -> {
            add(id, dp(48), dp(145));
            close();
          });
      action(l, "О приложении", () -> goApp(id));
    }
    action(
        l,
        "Убрать ярлык",
        () -> {
          put(k, "");
          close();
          desktop();
        });
  }

  void goApp(String id) {
    startActivity(
        new Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.parse("package:" + id.split("/")[0])));
  }

  void add(String id, float x, float y) {
    String key = "A" + System.nanoTime();
    put(key, id);
    position(key, x, y);
    desktop();
  }

  void position(String k, float x, float y) {
    pref.edit()
        .putFloat("left" + k, x / scene.getWidth())
        .putFloat("top" + k, y / scene.getHeight())
        .apply();
  }

  View folderTarget(String from, float x, float y) {
    for (int i = 1; i < root.getChildCount(); i++) {
      View v = root.getChildAt(i);
      if (v.getTag() == null) continue;
      String key = v.getTag().toString();
      if (key.startsWith("A")
          && !key.equals(from)
          && Math.abs(v.getX() + v.getWidth() / 2 - scene.getX() - x) < dp(34)
          && Math.abs(v.getY() + v.getHeight() / 2 - scene.getY() - y) < dp(34)) {
        return v;
      }
    }
    return null;
  }

  boolean place(String id, String from, float x, float y) {
    String k = scene.hit(x, y);
    View folder = folderTarget(from, x, y);
    if (folder != null) {
      String key = folder.getTag().toString();
      put(key, slot(key) + "|" + id);
      if (!from.isEmpty()) put(from, "");
      desktop();
      return true;
    }
    if (k.isEmpty() || k.equals("base")) {
      if (from.startsWith("A")) position(from, x, y);
      else {
        if (!from.isEmpty()) put(from, "");
        add(id, x, y);
      }
    } else {
      if (!from.isEmpty()) put(from, slot(k));
      put(k, id);
    }
    desktop();
    return true;
  }

  void folder(String key) {
    LinearLayout l = sheet("Папка", false);
    for (String id : slot(key).split("[|]"))
      if (names.containsKey(id)) {
        action(l, names.get(id), () -> launch(id));
        l.getChildAt(l.getChildCount() - 1)
            .setOnLongClickListener(
                v -> {
                  ArrayList<String> ids = new ArrayList<>(Arrays.asList(slot(key).split("[|]")));
                  ids.remove(id);
                  put(key, TextUtils.join("|", ids));
                  close();
                  desktop();
                  return true;
                });
      }
  }

  void desktop() {
    if (scene.getWidth() == 0) return;
    for (int i = root.getChildCount() - 1; i > 0; i--)
      if (root.getChildAt(i) != panel && root.getChildAt(i) != water) root.removeViewAt(i);
    for (String k : pref.getAll().keySet()) {
      if (!k.startsWith("A") && !k.startsWith("W")) continue;
      String id = slot(k);
      if (id.isEmpty()) continue;
      int w = dp(58), height = w;
      View view;
      if (k.startsWith("A")) {
        if (id.contains("|")) {
          TextView b = label("▦", 29);
          b.setGravity(Gravity.CENTER);
          b.setBackground(glass(0xee252646, tint()));
          view = b;
        } else {
          if (!icons.containsKey(id)) continue;
          ImageView b = new ImageView(this);
          b.setImageBitmap(icons.get(id));
          b.setContentDescription(names.get(id));
          view = b;
        }
        view.setOnClickListener(
            v -> {
              if (moving != null) {
                String from = moving;
                moving = null;
                if (!from.equals(k)) {
                  put(k, slot(k) + "|" + slot(from));
                  put(from, "");
                  desktop();
                }
              } else launchSlot(k);
            });
        View shortcut = view;
        timedPress(view, () -> {
          if (names.containsKey(id)) WaterMenu.show(this, k, shortcut);
          else edit(k);
        });
      } else {
        int n = Integer.parseInt(id);
        AppWidgetProviderInfo info = manager.getAppWidgetInfo(n);
        if (info == null) continue;
        FrameLayout shell = new FrameLayout(this);
        w = Math.min(scene.getWidth(), dp(num("width" + k, 270)));
        height = dp(num("height" + k, 140));
        AppWidgetHostView widget = host.createView(this, n, info);
        widget.updateAppWidgetSize(
            null, (int) (w / d), (int) (height / d), (int) (w / d), (int) (height / d));
        shell.addView(widget, -1, -1);
        TextView handle = label("⠿", 20);
        handle.setBackground(glass(0xbb121632, 0));
        handle.setOnClickListener(v -> widgetSettings(k, n));
        handle.setOnTouchListener(
            new View.OnTouchListener() {
              float a, b, x, y;

              public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == 0) {
                  a = e.getRawX();
                  b = e.getRawY();
                  x = shell.getX();
                  y = shell.getY();
                }
                if (e.getAction() == 2) {
                  shell.setX(
                      Scene.limit(
                          x + e.getRawX() - a,
                          scene.getX(),
                          scene.getX() + scene.getWidth() - shell.getWidth()));
                  shell.setY(
                      Scene.limit(
                          y + e.getRawY() - b,
                          scene.getY(),
                          scene.getY() + scene.getHeight() - shell.getHeight()));
                }
                if (e.getAction() == 1) {
                  position(
                      k,
                      shell.getX() - scene.getX() + shell.getWidth() / 2,
                      shell.getY() - scene.getY() + shell.getHeight() / 2);
                  if (Math.hypot(e.getRawX() - a, e.getRawY() - b) < dp(6)) v.performClick();
                }
                return true;
              }
            });
        shell.addView(handle, new FrameLayout.LayoutParams(-2, -2, Gravity.RIGHT));
        view = shell;
      }
      view.setTag(k);
      FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(w, height);
      lp.leftMargin =
          (int) Scene.limit(f("left" + k, .5f) * scene.getWidth() - w / 2, 0, scene.getWidth() - w);
      lp.topMargin =
          (int)
              Scene.limit(
                  f("top" + k, .17f) * scene.getHeight() - height / 2,
                  0,
                  scene.getHeight() - height - dp(83));
      root.addView(view, 1, lp);
    }
  }

  void widgetSettings(String k, int n) {
    LinearLayout l = sheet("Виджет", false);
    slider(l, "Ширина", "width" + k, 270, 90, 420);
    slider(l, "Высота", "height" + k, 140, 70, 350);
    action(
        l,
        "Применить",
        () -> {
          close();
          desktop();
        });
    action(
        l,
        "Убрать виджет",
        () -> {
          host.deleteAppWidgetId(n);
          put(k, "");
          close();
          desktop();
        });
  }

  void widget() {
    widget(null);
  }

  void widget(String pkg) {
    LinearLayout l = sheet("Добавить виджет", false);
    PackageManager pm = getPackageManager();
    List<AppWidgetProviderInfo> list = new ArrayList<>(manager.getInstalledProviders());
    list.sort(
        (a, b) ->
            String.valueOf(a.loadLabel(pm)).compareToIgnoreCase(String.valueOf(b.loadLabel(pm))));
    for (AppWidgetProviderInfo info : list) {
      if (pkg != null && !info.provider.getPackageName().equals(pkg)) continue;
      action(
          l,
          info.loadLabel(pm)
              + "   ·   "
              + Math.round(info.minWidth / d)
              + " × "
              + Math.round(info.minHeight / d),
          () -> {
            close();
            int n = host.allocateAppWidgetId();
            set("pending", n);
            try {
              if (manager.bindAppWidgetIdIfAllowed(n, info.provider))
                onActivityResult(7, RESULT_OK, null);
              else
                startActivityForResult(
                    new Intent(AppWidgetManager.ACTION_APPWIDGET_BIND)
                        .putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, n)
                        .putExtra(AppWidgetManager.EXTRA_APPWIDGET_PROVIDER, info.provider),
                    7);
            } catch (Exception e) {
              host.deleteAppWidgetId(n);
              toast("Не удалось подключить виджет");
            }
          });
    }
    if (list.isEmpty()) l.addView(label("Нет доступных виджетов", 16));
  }

  protected void onActivityResult(int request, int result, Intent data) {
    super.onActivityResult(request, result, data);
    if (request == 9) {
      if (result != RESULT_OK || data == null) return;
      try {
        Uri uri = data.getData();
        BitmapFactory.Options opt = new BitmapFactory.Options();
        opt.inJustDecodeBounds = true;
        try (InputStream in = getContentResolver().openInputStream(uri)) {
          BitmapFactory.decodeStream(in, null, opt);
        }
        opt.inJustDecodeBounds = false;
        opt.inSampleSize = 1;
        while (Math.max(opt.outWidth, opt.outHeight) / opt.inSampleSize > 2500)
          opt.inSampleSize *= 2;
        try (InputStream in = getContentResolver().openInputStream(uri)) {
          photo = BitmapFactory.decodeStream(in, null, opt);
        }
        try (OutputStream out = openFileOutput("photo", 0)) {
          photo.compress(Bitmap.CompressFormat.JPEG, 94, out);
        }
        set("room", 6);
        close();
      } catch (Exception e) {
        toast("Не удалось открыть изображение");
      }
    } else if (request == 7 || request == 8) {
      int n = num("pending", -1);
      if (n < 0) return;
      AppWidgetProviderInfo info = manager.getAppWidgetInfo(n);
      if (result != RESULT_OK || info == null) {
        host.deleteAppWidgetId(n);
        return;
      }
      if (request == 7 && info.configure != null) {
        try {
          host.startAppWidgetConfigureActivityForResult(this, n, 0, 8, null);
          return;
        } catch (Exception ignored) {
        }
      }
      put("W" + n, "" + n);
      set("pending", -1);
      desktop();
    }
  }
}
