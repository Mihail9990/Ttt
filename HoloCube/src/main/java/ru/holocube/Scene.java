package ru.holocube;

import static java.lang.Math.*;

import android.graphics.*;
import android.os.*;
import android.view.*;
import java.util.*;

class Scene extends View {
  Home h;
  TileDrag tiles;
  final Spin spin = new Spin();
  boolean autoTurning;
  boolean preview;
  final Rotation rot = new Rotation();
  final Paint p = new Paint(7);
  final Matrix mat = new Matrix();
  final ArrayList<Cell> cells = new ArrayList<>(), pool = new ArrayList<>();
  final float[] unit = TileProjection.UNIT;
  String time = "", date = "";
  long minute = -1;
  float W, H, X, Y, B, S, R, d, t;
  long last;
  int color;

  Scene(Home a) {
    super(a);
    h = a;
    tiles = new TileDrag(this);
    for (int i = 0; i < quick.length; i++) quick[i] = new Cell("D" + i);
    d = h.d;
    defaultAngle();

    if (h.pref.contains("qw")) {
      rot.w = h.f("qw", 1);
      rot.x = h.f("qx", 0);
      rot.y = h.f("qy", 0);
      rot.z = h.f("qz", 0);
    }
  }

  void defaultAngle() {
    spin.stop();
    rot.w = 1;
    rot.x = rot.y = rot.z = 0;
    rot.turn(0, -.745, 0);
    rot.turn(-.50, 0, 0);
  }

  void resetPose(boolean initial) {
    finishTurn();
    if (initial) defaultAngle();
    else rot.copy(new Rotation());
    h.pref.edit().putBoolean("autoSpin", false).apply();
    save();
    invalidate();
  }

  FaceAlignment alignment;

  boolean snapEnabled() {
    if (h.rotationMode().magnetic()) return h.num("magnet", 50) > 0;
    return h.rotationMode().locks() || h.pref.getBoolean("snapFaces", false);
  }

  void beginSpin(Rotation pose, float x, float y, long now) {
    alignment = null;
    spin.mode = h.rotationMode();
    spin.magnet = h.num("magnet", 50);
    spin.begin(pose, x - X, y - Y, S, h.num("speed", 65) * .015, now);
  }

  void releaseSpin(Rotation pose, long now) {
    spin.release(now, h.num("power", h.on("inertia") ? 80 : 0), h.num("brake", 35), snapEnabled());
    if (!spin.active())
      settle(pose, now, spin.mode == Spin.Mode.STEP ? spin.stepTarget() : null);
  }

  void settle(long now) {
    settle(rot, now, null);
  }

  void settle(Rotation pose, long now, Rotation target) {
    spin.stop();
    if (snapEnabled()) {
      int speed = h.num("snapSpeed", 50);
      if (h.rotationMode().magnetic()) speed += (h.num("magnet", 50) - 50) / 2;
      alignment = new FaceAlignment(pose, now, speed, h.num("snapSmooth", 60),
          target, h.rotationMode().magnetic());
      postInvalidateOnAnimation();
    } else if (!preview) save();
  }

  void advanceSpin(Rotation pose, long now) {
    if (alignment != null) {
      if (alignment.advance(pose, now)) {
        alignment = null;
        if (!preview) save();
        Spin.Mode style = h.rotationMode();
        if (style.magnetic() || style == Spin.Mode.MECHANICAL)
          performHapticFeedback(style.magnetic() ? HapticFeedbackConstants.CLOCK_TICK
              : HapticFeedbackConstants.KEYBOARD_TAP);
        if (style == Spin.Mode.MECHANICAL && h.on("gearSound"))
          playSoundEffect(SoundEffectConstants.CLICK);
      }
    } else if (spin.active()) {
      spin.advance(pose, now);
      if (!spin.active() || (snapEnabled() && spin.slowing())) settle(pose, now, null);
    }
  }

  void finishTurn() {
    if (boundary.active != 0) {
      boundary.advance(rot, boundary.duration);
      boundary.reset();
      turned = false;
      save();
    }
    alignment = null;
    spin.stop();
    autoTurning = false;
  }

  final DragEdge boundary = new DragEdge();
  boolean externalDrag, turned, enteredCube;

  void rotateAtEdge(float x, float y) {
    if (boundary.active != 0) {
      // Anchor the repeat at the actual position when the animation finishes.
      boundary.begin(X, Y, x, y, tiles.footprint);
      return;
    }
    if (y >= panel.top - panel.gap) {
      return;
    }
    // A drag arriving from the dock or drawer must enter the cube first.
    if (!enteredCube) {
      if (tiles.source != null && tiles.source.key.startsWith("C")) enteredCube = true;
      else
        for (Cell cell : cells)
          if (cell.contains(x, y)) {
            enteredCube = true;
            break;
          }
      if (!enteredCube) return;
    }
    boundary.begin(X, Y, x, y, tiles.footprint);
    boundary.repeatDistance = h.num("repeatDp", 12) * d;
    boundary.duration = 50000f / h.num("turnRate", 100);
    boundary.enabled = h.on("edgeTurns");
    if (boundary.advance(rot, 0)) turned = true;
    postInvalidateOnAnimation();
  }

  void endEdge() {
    externalDrag = enteredCube = false;
    if (boundary.active != 0) {
      postInvalidateOnAnimation();
      return;
    }
    boundary.reset();
    if (turned) settle(SystemClock.uptimeMillis());
    turned = false;
    invalidate();
  }

  final DockLayout panel = new DockLayout();
  final Cell[] quick = new Cell[DockLayout.MAX_ROWS * DockLayout.COLUMNS];

  Cell quickAt(float x, float y) {
    int i = panel.hit(x, y);
    return panel.count == 0 || i < 0 ? null : quick[i];
  }

  void save() {
    h.pref
        .edit()
        .putFloat("qw", (float) rot.w)
        .putFloat("qx", (float) rot.x)
        .putFloat("qy", (float) rot.y)
        .putFloat("qz", (float) rot.z)
        .apply();
  }

  static float limit(float x, float a, float b) {
    return max(a, min(b, x));
  }

  int alpha(int c, int a) {
    return (c & 0xffffff) | (a << 24);
  }

  void fill(int c) {
    p.setShader(null);
    p.setStyle(Paint.Style.FILL);
    p.setColor(c);
  }

  void line(int c, float width) {
    fill(c);
    p.setStyle(Paint.Style.STROKE);
    p.setStrokeWidth(width);
  }

  private boolean showPlateClock(WaterMenu menu) {
    return menu != null && !menu.demo && menu.glass != null && menu.glass.plates != null
        && menu.glass.g.clockRoom >= 25 * d;
  }

  void text(Canvas c, String s, float x, float y, float size) {
    fill(Color.WHITE);
    if (h.water != null && !h.water.arc() && !showPlateClock(h.water)) p.setAlpha((int) (255 * (1 - h.water.m.stage)));
    p.setTextAlign(Paint.Align.CENTER);
    p.setTextSize(size);
    p.setShadowLayer(4 * d, 0, d, 0xaa000000);
    c.drawText(s, x, y, p);
    p.clearShadowLayer();
  }

  void light(Canvas c, float x, float y, float r, int rgb) {
    fill(-1);
    p.setShader(new RadialGradient(x, y, r, rgb, alpha(rgb, 0), Shader.TileMode.CLAMP));
    c.drawCircle(x, y, r, p);
  }

  void drawBar(Canvas c) {
    float left = 12 * d, right = W - left, top = panel.top, bottom = panel.bottom;
    int a = h.num("dockAlpha", 181);
    fill(-1);
    p.setShader(
        new LinearGradient(
            0,
            top,
            0,
            bottom,
            new int[] {alpha(0x374761, a), alpha(0x0c162c, a), alpha(0x102441, a)},
            null,
            Shader.TileMode.CLAMP));
    c.drawRoundRect(left, top, right, bottom, 33 * d, 33 * d, p);
    line(-1, 1.2f * d);
    p.setShader(
        new LinearGradient(
            left,
            top,
            right,
            bottom,
            new int[] {0xafffffff, alpha(color, 195), 0x667391aa, alpha(color, 215), 0xafffffff},
            null,
            Shader.TileMode.CLAMP));
    c.drawRoundRect(left, top, right, bottom, 33 * d, 33 * d, p);
    for (int i = 0; i < panel.count; i++) {
      Cell cell = quick[i];
      float r = panel.radius;
      cell.cx = panel.x(i);
      cell.cy = panel.y(i);
      for (int j = 0; j < 8; j += 2) {
        cell.q[j] = cell.cx + r * unit[j];
        cell.q[j + 1] = cell.cy + r * unit[j + 1];
      }
      cell.nz = 1;
      cell.hue = color;
      if (h.on("glow")) {
        Bitmap icon = h.icons.get(h.slot(cell.key));
        int tint = icon == null ? color : icon.getPixel(icon.getWidth() / 3, icon.getHeight() / 3);
        c.save();
        c.translate(cell.cx, cell.cy + panel.step / 2);
        c.scale(1, .34f);
        light(c, 0, 0, r * 1.42f, alpha(tint, 116));
        c.restore();
      }
    }
  }

  void beam(Canvas c, float r) {
    float top = Y + .12f * S, lower = B - .04f * r;
    float width = 1.42f * S;
    Path cone = new Path();
    cone.moveTo(X - width, top);
    cone.lineTo(X + width, top);
    cone.lineTo(X + .43f * r, lower);
    cone.quadTo(X, lower + .15f * r, X - .43f * r, lower);
    cone.close();
    fill(-1);
    p.setShader(
        new LinearGradient(
            X,
            top,
            X,
            B,
            new int[] {alpha(color, 0), alpha(color, 46), alpha(color, 99), 0xb8b8faff},
            new float[] {0, .48f, .9f, 1},
            Shader.TileMode.CLAMP));
    c.drawPath(cone, p);
    c.save();
    c.clipPath(cone);
    for (int i = -15; i <= 15; i++) {
      float k = i / 15f;
      int strength = abs(i) == 15 ? 210 : i % 5 == 0 ? 94 : 34;
      line(-1, d * (abs(i) == 15 ? 2 : .65f));
      p.setShader(
          new LinearGradient(
              X, top, X, B, alpha(color, 0), alpha(color, strength), Shader.TileMode.CLAMP));
      c.drawLine(X + k * width, top, X + k * r * .43f, lower, p);
    }
    for (int i = 0; i < 4; i++) {
      float phase = (i + t * .48f) % 4 / 4, rad = .43f * r + (width - .43f * r) * phase;
      line(alpha(color, (int) (64 * (1 - phase))), .7f * d);
      c.drawOval(
          X - rad,
          lower - (lower - top) * phase - rad * .16f,
          X + rad,
          lower - (lower - top) * phase + rad * .16f,
          p);
    }
    c.restore();
  }

  final PlatformLight platform = new PlatformLight();
  private PlatformMist mist;

  void base(Canvas c) {
    float r = R;
    float pulse = platform.flow.pulse;
    if (h.on("cubeReflection")) platform.floor(c, this);
    if (h.on("baseGlow")) {
      c.save();
      c.translate(X, B + .18f * r);
      c.scale(1, .34f);
      light(c, 0, 0, 1.40f * r, alpha(color, 119));
      c.restore();
    }
    if (h.on("rays")) beam(c, r);
    if (h.on("baseGlow")) {
      c.save();
      c.translate(X, B + r * .29f);
      c.scale(1, .19f);
      light(c, 0, 0, 1.20f * r, alpha(color, 102));
      c.restore();
      c.save();
      c.translate(X, B + r * .26f);
      c.scale(.35f, 1);
      light(c, 0, 0, .55f * r, alpha(color, 74));
      c.restore();
    }
    c.save();
    c.translate(X, B);
    c.scale(r, r * .20f);
    fill(-1);
    p.setShader(
        new LinearGradient(
            -1,
            0,
            1,
            0,
            new int[] {0xff121735, 0xff879abe, 0xff121128, 0xff05071b, 0xff606880, 0xff141a29},
            null,
            Shader.TileMode.CLAMP));
    c.drawCircle(0, .40f, 1, p);
    c.drawRect(-1, 0, 1, .4f, p);
    line(0xff040a17, .042f);
    c.drawArc(-.98f, -.68f, .98f, 1.32f, 0, 180, false, p);
    line(color, .034f);
    for (int i = 0; i < 3; i++) c.drawArc(-1, -.68f, 1, 1.32f, 23 + 60 * i, 14, false, p);
    line(color, .025f);
    c.drawArc(-1, -.6f, 1, 1.4f, 0, 180, false, p);
    fill(0xff09112b);
    c.drawCircle(0, 0, 1, p);
    for (float a : new float[] {1, .93f, .76f, .61f, .55f, .31f}) {
      line(alpha(color, 85), .056f);
      c.drawCircle(0, 0, a, p);
      line(a > .95f ? 0xffe6efff : color, .013f);
      c.drawCircle(0, 0, a, p);
    }
    for (int j = 0; j < 72; j++) {
      line(alpha(color, j % 6 == 0 ? 220 : 123), j % 6 == 0 ? .052f : .023f);
      c.drawArc(-.845f, -.845f, .845f, .845f, 5 * j, j % 6 == 0 ? 2 : .65f, false, p);
    }
    line(0xafddffff, .019f);
    for (int j = 0; j < 3; j++) c.drawArc(-.65f, -.65f, .65f, .65f, j * 120 - t * 18, 54, false, p);
    line(-1, .018f);
    c.drawArc(-.84f, -.84f, .84f, .84f, t * 42, 89, false, p);
    light(c, 0, 0, .77f + .055f * pulse, color);
    light(c, 0, 0, .35f + .052f * pulse, -1);
    c.restore();
    c.save();
    c.translate(X, B);
    c.scale(1, .23f);
    light(c, 0, 0, .84f * r, alpha(color, 170));
    light(c, 0, 0, (.31f+.06f*pulse) * r, 0xffefffff);
    c.restore();

    if (h.on("baseGlow")) {
      light(c, X, B, (.22f + .036f * pulse) * r, alpha(color, 104));
      for (float k : new float[] {-.84f, .84f}) {
        light(c, X + k * r, B + .11f * r, .18f * r, alpha(color, 205));
        light(c, X + k * r, B + .11f * r, .055f * r, 0xeeffffff);
      }
    }
    if(h.on("particles")) platform.particles(c,this);
  }

  class Cell {
    final String key;
    int hue;
    float cx, cy, nx, ny, distance;
    final TileMotion motion = new TileMotion();
    final float[] q = new float[8], socket = new float[8];
    float z, nz;

    Cell(String k) {
      key = k;
    }

    boolean captures(float x, float y) {
      float scale = TileMotion.captureScale(h.num(TileMotion.CAPTURE_KEY, TileMotion.DEFAULT_CAPTURE));
      return contains(q, cx + (x - cx) * scale, cy + (y - cy) * scale);
    }

    boolean contains(float x, float y) {
      return contains(q, x, y);
    }

    boolean contains(float[] q, float x, float y) {
      boolean pos = false, neg = false;
      for (int i = 0; i < 8; i += 2) {
        int j = (i + 2) % 8;
        float z = (q[j] - q[i]) * (y - q[i + 1]) - (q[j + 1] - q[i + 1]) * (x - q[i]);
        pos |= z > 0;
        neg |= z < 0;
      }
      return !(pos && neg);
    }
  }

  Cell pick(float x, float y) {
    for (int i = cells.size() - 1; i >= 0; i--)
      if (cells.get(i).contains(x, y)) return cells.get(i);
    for (int i = cells.size() - 1; i >= 0; i--) {
      Cell cell = cells.get(i);
      if (cell.contains(cell.socket, x, y)) return cell;
    }
    return null;
  }

  String hit(float x, float y) {
    Cell shortcut = quickAt(x, y);
    if (shortcut != null) return shortcut.key;
    Cell picked = pick(x, y);
    if (picked != null) return picked.key;
    if (h.on("showBase") && HoldTime.onBase(x - X, y - B, R)) return "base";
    return "";
  }

  void cube(Canvas c, float delta) {

    cells.clear();
    int n = h.num("grid", 3);
    thickness = h.num("tileDepth", 13) * .01f;
    float[][] axes = rot.axes();
    float gap = 1 - h.num("gap", 6) * .01f, radius = h.num("round", 29) * .01f;
    cover = h.num("iconFit", 0) == 1;
    // Draw edge-on slabs before the cube body, so it hides their far ends.
    // Only front-facing cells participate in hit testing.

    for (int face = 0; face < 6; face++) {
      int axis = face / 2, sg = face % 2 == 0 ? 1 : -1;
      float[] normal = axes[axis];
      boolean visible = normal[2] * sg > (1 + 2 * thickness / n) / 8 + .0001f;
      for (int i = 0; i < n * n; i++) {
        int index = TileProjection.index(face, i, n);
        if (!visible
            && thickness > 0
            && TileProjection.rim(axes, face, i, n)
            && !(tiles.dragging && index < pool.size() && pool.get(index) == tiles.source)
            && !h.slot("C" + index).isEmpty()) {
          finish.rim(c, axes, index, n, this, gap, radius);
        }
        if (!visible
            && (tiles.source == null || index >= pool.size() || pool.get(index) != tiles.source))
          continue;
        while (pool.size() <= index) pool.add(new Cell("C" + pool.size()));
        Cell cell = pool.get(index);
        if (visible) cells.add(cell);
        float[] q = cell.q;
        TileProjection.project(cell.socket, axes, index, n, X, Y, S);
        cell.z = TileProjection.project(q, axes, index, n, X, Y, S, thickness);
        cell.nz = normal[2] * sg;
        cell.cx = (q[0] + q[2] + q[4] + q[6]) / 4;
        cell.cy = (q[1] + q[3] + q[5] + q[7]) / 4;
        cell.nx = normal[0] * sg;
        cell.ny = normal[1] * sg;
        cell.hue =
            h.num("theme", 0) == 0
                ? Color.HSVToColor(new float[] {(face * 39 + i * 14 + 180) % 360, .68f, 1})
                : color;
      }
    }
    float ms = delta * h.num("motion", 100) / 100f, pitch = 2 * S / n;
    graphite = h.num("material", 0) == 1;
    cells.sort(BY_DEPTH);
    boundary.project(axes, X, Y, S, thickness / n);
    if (h.on("showBase")) {
      platform.flow.advance(
          rot, delta * .001f, h.num("lightSpeed", 40), h.on("lightTwist"), h.on("basePulse"));
      if (h.on("mist")) {
        if (mist == null) mist = new PlatformMist();
        mist.draw(c, this, delta * .001f);
      }
      base(c);
    }
    if (!preview) drawBar(c);
    tiles.frame(ms);
    if (!preview)
      for (int i = 0; i < panel.count; i++) {
        Cell shortcut = quick[i];
        tiles.prepare(shortcut, ms, pitch);
        if (!tiles.raised.contains(shortcut) && !(shortcut == tiles.target && tiles.dropping))
          tile(c, shortcut, shortcut.q);
        else {
          if (shortcut == tiles.target && h.on("socketLight")) {
            line(alpha(color, 100), 5 * d);
            c.drawCircle(shortcut.cx, shortcut.cy, panel.radius, p);
          }
          line(alpha(color, 190), 1.4f * d);
          c.drawCircle(shortcut.cx, shortcut.cy, panel.radius, p);
        }
      }
    for (Cell cell : cells) {
      tiles.prepare(cell, ms, pitch);
      if (!mat.setPolyToPoly(unit, 0, cell.socket, 0, 4)) continue;
      c.save();
      c.concat(mat);
      fill(graphite ? 0xff070a14 : alpha(0x091029, h.num("solid", 235)));
      c.drawRect(-1, -1, 1, 1, p);
      if (tiles.raised.contains(cell) || h.slot(cell.key).isEmpty()) {
        fill(0xff0e1626);
        c.drawRoundRect(-.91f, -.91f, .91f, .91f, .18f, .18f, p);
        for (int j = 0; j < 4; j++) {
          float a = (j % 2 == 0 ? -.4f : .4f), b = (j < 2 ? -.4f : .4f);
          fill(0xff030916);
          c.drawCircle(a, b + .08f, .19f, p);
          fill(0xff334561);
          c.drawCircle(a, b, .18f, p);
          line(0x9082aada, .025f);
          c.drawCircle(a, b, .17f, p);
          fill(0xff162339);
          c.drawCircle(a, b, .105f, p);
        }
        if (h.on("socketLight") && (cell == tiles.target || cell == tiles.source)) {
          line(alpha(color, 75), .14f);
          c.drawRoundRect(-.91f, -.91f, .91f, .91f, .18f, .18f, p);
          line(color, .032f);
          c.drawRoundRect(-.91f, -.91f, .91f, .91f, .18f, .18f, p);
        }
      }
      c.restore();
    }
    for (Cell cell : cells)
      if (!tiles.raised.contains(cell) && !(cell == tiles.target && tiles.dropping))
        tile(c, cell, cell.q);
    for (Cell cell : tiles.raised) {
      if (cell == tiles.source && tiles.dragging || cell == tiles.target) continue;
      tiles.raisedTile(c, cell, pitch);
    }
    Cell target = tiles.target;
    if (target != null && !h.slot(target.key).isEmpty()) {
      tiles.raisedTile(c, target, pitch);
    }
    tiles.top(c, pitch);
    if (tiles.dragging
        || !tiles.raised.isEmpty() && tiles.idle())
      postInvalidateOnAnimation();
  }

  final float[] floating = new float[8];
  boolean graphite, cover;
  final TileFinish finish = new TileFinish();
  float thickness;
  static final Comparator<Cell> BY_DEPTH = (a, b) -> Float.compare(a.z, b.z);

  void tile(Canvas c, Cell cell, float[] q) {
    boolean dockTile = cell.key.startsWith("D");
    paintTile(c, cell, q, h.slot(cell.key), dockTile ? fit("dockFit") : cover, dockTile);
  }

  boolean fit(String key) {
    int value = h.num(key, 0);
    return value == 0 ? h.num("iconFit", 0) == 1 : value == 2;
  }

  Bitmap menuTile(String id, int size) {
    Bitmap b = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
    Cell cell = new Cell("M");
    cell.hue = h.tint();
    cell.nz = 1;
    float r = size / (2.08f + thickness * .5f);
    for (int i = 0; i < 8; i += 2) {
      cell.q[i] = size * .5f + r * unit[i];
      cell.q[i + 1] = r * (1.02f + unit[i + 1]);
    }
    paintTile(new Canvas(b), cell, cell.q, id, fit("drawerFit"), true);
    return b;
  }

  void paintTile(Canvas c, Cell cell, float[] q, String id, boolean fullMode, boolean flat) {
    if (!mat.setPolyToPoly(unit, 0, q, 0, 4)) return;
    int hue = cell.hue;
    float r = h.num("round", 29) * .01f, g = 1 - h.num("gap", 6) * .01f;
    if (id.isEmpty()) {
      c.save();
      c.concat(mat);
      icon(c, "", 0, 0, .68f);
      c.restore();
      return;
    }
    float[] rear = cell.socket;
    if (flat || q != cell.q) {
      rear = finish.floatingBack;
      float offset = (flat ? abs(q[2] - q[0]) * .65f : 2 * S / h.num("grid", 3)) * thickness;
      for (int i = 0; i < 8; i += 2) {
        rear[i] = q[i] - offset * cell.nx * .4f;
        rear[i + 1] = q[i + 1] + offset * (.67f - cell.ny * .3f);
      }
    }
    if (thickness > 0) {
      c.save();
      if (finish.backMatrix.setPolyToPoly(unit, 0, rear, 0, 4)) {
        c.concat(finish.backMatrix);
        fill(0xb5000310);
        c.drawRoundRect(-g - .025f, -g, g + .044f, g + .07f, r, r, p);
      }
      c.restore();
      finish.walls(c, mat, rear, g, r);
    }
    c.save();
    c.concat(mat);
    float bevel = min(.09f, thickness * .53f);
    Shader[] lightRamps = finish.lighting(q);
    finish.round(c, lightRamps[0], g, r);
    float inset = g - bevel, curve = max(0, r - bevel * .58f);
    finish.round(c, lightRamps[1], inset, curve);
    if (!graphite) {
      fill(-1);
      p.setShader(
          new LinearGradient(0, -1, 0, 1, alpha(hue, 165), alpha(hue, 35), Shader.TileMode.CLAMP));
      c.drawRoundRect(-inset, -inset, inset, inset, curve, curve, p);
    }

    Bitmap art = h.icons.get(id);
    boolean full = fullMode && art != null;
    if (full) {
      fill(-1);
      h.artwork.draw(c, h, id, art, q, g - .014f, Math.max(0, r - .014f), p);
    }
    float light = cell.nz * .36f - cell.ny * .76f - cell.nx * .32f;
    fill(
        light > .4f
            ? alpha(0xa3beeb, (int) (34 * (light - .4f)))
            : alpha(0x020617, (int) (80 * (.4f - light))));
    c.drawRoundRect(-inset, -inset, inset, inset, curve, curve, p);
    if (!graphite && h.on("glow")) {
      line(alpha(hue, h.num("brightness", 100) * 55 / 100), .115f);
      c.drawRoundRect(-g, -g, g, g, r, r, p);
      line(alpha(hue, h.num("brightness", 100) * 255 / 100), .028f);
      c.drawRoundRect(-g, -g, g, g, r, r, p);
    }
    line(0xffffffff, .028f);
    p.setShader(lightRamps[2]);
    c.drawRoundRect(-g, -g, g, g, r, r, p);
    c.restore();
    if (full) return;
    // Remove the rotational part of the projected tile basis.
    // A symmetric stretch keeps artwork upright even after a full flip.
    float ax = (q[2] + q[4] - q[0] - q[6]) / 4, ay = (q[3] + q[5] - q[1] - q[7]) / 4;
    float bx = (q[6] + q[4] - q[0] - q[2]) / 4, by = (q[7] + q[5] - q[1] - q[3]) / 4;
    float det = abs(ax * by - ay * bx),
        len = (float) sqrt(ax * ax + ay * ay + bx * bx + by * by + 2 * det);
    float shear = (ax * ay + bx * by) / len;
    mat.setValues(
        new float[] {
          (ax * ax + bx * bx + det) / len,
          shear,
          (q[0] + q[2] + q[4] + q[6]) / 4,
          shear,
          (ay * ay + by * by + det) / len,
          (q[1] + q[3] + q[5] + q[7]) / 4,
          0,
          0,
          1
        });
    c.save();
    c.concat(mat);
    float radius = g * .752f;

    if (art != null && thickness > 0) {
      fill(-1);
      p.setColorFilter(finish.shadow);
      c.drawBitmap(art, null, iconBox(.035f, thickness * .77f, radius * 1.02f), p);
      p.setColorFilter(finish.edge);
      c.drawBitmap(art, null, iconBox(0, thickness * .35f, radius), p);
      p.setColorFilter(null);
    }
    icon(c, id, 0, -thickness * .18f, radius);
    c.restore();
  }

  RectF bounds = new RectF();

  RectF iconBox(float x, float y, float r) {
    bounds.set(x - r, y - r, x + r, y + r);
    return bounds;
  }

  void icon(Canvas c, String id, float x, float y, float r) {
    Bitmap b = h.icons.get(id);
    if (b == null) {
      line(0x88ffffff, r * .07f);
      c.drawLine(x - r * .32f, y, x + r * .32f, y, p);
      c.drawLine(x, y - r * .32f, x, y + r * .32f, p);
      return;
    }
    fill(-1);
    c.drawBitmap(b, null, iconBox(x, y, r), p);
  }

  protected void onDraw(Canvas c) {
    W = getWidth();
    H = getHeight();
    if (W < 1 || H < 1) return;
    long now = SystemClock.uptimeMillis();
    float dt = min(.05f, (now - last) * .001f);
    last = now;
    if (boundary.active != 0) {
      if (!tiles.dropping) boundary.advance(rot, dt * 1000);
      if (boundary.active == 0 && !externalDrag && !tiles.dragging) endEdge();
      postInvalidateOnAnimation();
    } else if (tiles.menuTurn != null) {
      tiles.advanceMenuTurn(now);
    } else if (mode == null
        && h.panel == null
        && h.water == null
        && h.moving == null
        && tiles.idle()
        && !externalDrag) {
      t += dt;
      if (alignment != null || spin.active()) {
        advanceSpin(rot, now);
      } else if (h.pref.getBoolean("autoSpin", false)) {
        autoTurning = true;
        rot.turn(0, h.num("autoSpeed", 20) * .01f * dt, 0);
      }
    }
    h.wall(c, W, H, p);
    panel.layout(W, H, d, h.num("dockRows", 1), h.num("dock", 24));
    float w = min(W, (panel.top - 13 * d) * .88f);
    int room = h.num("room", 0);
    float fy = h.f("y" + room, .78f);
    float depth = h.on("depth") ? 1 + (fy - .78f) * .4f : 1;
    S = w * .233f * h.num("size", 86) / 86 * depth;
    R = w * .34f * h.num("base", 95) / 100 * depth;
    float liftRatio = 1.94f + h.num("lift", 32) * .01f;
    float fit = panel.fit(S, R, liftRatio);
    S *= fit;
    R *= fit;
    float span = max(S * 1.84f, R);
    X = limit(h.f("x" + room, .5f) * W, span, W - span);
    float lift = S * liftRatio + 8 * d;
    B = limit(fy * H, lift + S * 1.84f + 3 * d, panel.maxBase(R));
    Y = B - lift + (h.on("float") ? d * 3 * (float) sin(t * 1.75) : 0);
    color = h.tint();
    WaterMenu water = h.water;
    if (water != null) water.advance(now);
    boolean keepClock = water != null && !water.demo && (water.arc() || showPlateClock(water));
    float clock = min(1, (Y - S * 1.74f) / (105 * d));
    if (keepClock) {
      float fitClock = min(clock, water.glass.g.clockRoom / (105 * d));
      clock = WaterMotion.mix(clock, fitClock, water.m.stage);
    }
    if ((water == null || keepClock || water.m.stage < 1) && h.side.page == null && h.on("clock")) {
      if (minute != System.currentTimeMillis() / 60000) {
        minute = System.currentTimeMillis() / 60000;
        time = android.text.format.DateFormat.getTimeFormat(h).format(new Date());
        date = new java.text.SimpleDateFormat("EEEE, d MMMM", new Locale("ru")).format(new Date());
      }
      text(c, time, W / 2, 65 * d * clock, 49 * d * clock);
      text(c, date, W / 2, 90 * d * clock, 15 * d * clock);
    }
    if (h.side.page == null) {
      if (water != null) water.stage(this);
      cube(c, dt * 1000);
    } else if (!h.side.overlay) drawBar(c);
    if (isShown() && h.active) {
      boolean anim =
          h.on("float")
              || h.on("showBase")
              || h.pref.getBoolean("autoSpin", false)
              || spin.active()
              || !h.on("static");
      if (water != null) {
        if (water.animatingStage()) postInvalidateOnAnimation();
      }
      else if ((spin.active() || alignment != null) && h.panel == null) postInvalidateOnAnimation();
      else postInvalidateDelayed(h.panel != null ? 250 : mode != null ? 16 : anim ? 33 : 1000);
    }
  }

  String mode;
  float x0, y0, angle;
  boolean moved, multi, stop, standReady;
  float baseX, baseY;

  Runnable hold =
      () -> {
        if (mode == null || moved || h.moving != null) return;
        String key = mode;
        if (h.on("waterHaptic") || key.equals("base"))
          performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
        if (key.equals("base")) {
          standReady = true;
          return;
        }
        mode = null;
        if ((key.startsWith("C") || key.startsWith("D")) && h.names.containsKey(h.slot(key)))
          tiles.begin(key);
        else h.edit(key);
      };

  void cancelGesture() {
    removeCallbacks(hold);
    mode = null;
    tiles.cancel();
  }

  public boolean onTouchEvent(MotionEvent e) {
    int a = e.getActionMasked();
    float x = e.getX(), y = e.getY();
    if (!tiles.idle()) {
      tiles.touch(a, x, y);
      return true;
    }
    if (a == 0) {
      mode = hit(x, y);
      boolean cubeTouch = mode.startsWith("C");
      stop = cubeTouch && (spin.active() || autoTurning || alignment != null);
      if (cubeTouch && h.pref.getBoolean("autoSpin", false))
        h.pref.edit().putBoolean("autoSpin", false).apply();
      finishTurn();
      if (cubeTouch) beginSpin(rot, x, y, e.getEventTime());
      if (stop) save();
      moved = multi = false;
      x0 = x;
      y0 = y;

      removeCallbacks(hold);
      standReady = false;
      baseX = X;
      baseY = B;
      boolean app = (cubeTouch || mode.startsWith("D")) && h.names.containsKey(h.slot(mode));
      if ((!stop || app) && !mode.isEmpty())
        postDelayed(hold, mode.equals("base") ? h.standDelay() : app ? h.appDelay() : 1000);
      return true;
    }
    if (mode == null) return true;
    if (e.getPointerCount() > 1) {
      removeCallbacks(hold);
      moved = multi = true;
      float dx = e.getX(1) - x, dy = e.getY(1) - y;
      float ang = (float) atan2(dy, dx);
      spin.stop();
      if (a == 2 && mode.startsWith("C")) {
        rot.turn(0, 0, ang - angle);
        invalidate();
      }
      angle = ang;
      return true;
    }
    if (a == 2 && !multi) {
      if (!moved && hypot(x - x0, y - y0) < 7 * d) return true;
      moved = true;
      removeCallbacks(hold);
      if (mode.equals("base")) {
        if (!standReady || h.moving != null) return true;
        String room = "" + h.num("room", 0);
        h.pref
            .edit()
            .putFloat("x" + room, limit((baseX + x - x0) / W, 0, 1))
            .putFloat("y" + room, limit((baseY + y - y0) / H, .12f, .9f))
            .apply();
      } else if (mode.startsWith("C")) {
        spin.drag(rot, x - x0, y - y0, e.getEventTime());
      }

      invalidate();
    }
    if (a == 1 || a == 3) {
      removeCallbacks(hold);
      String key = mode;
      mode = null;
      if (a == MotionEvent.ACTION_UP
          && !multi
          && key.startsWith("C")
          && (moved || hypot(x - x0, y - y0) >= 7 * d)) {
        moved = true;
        spin.drag(rot, x - x0, y - y0, e.getEventTime());
        releaseSpin(rot, e.getEventTime());
      } else if (a == MotionEvent.ACTION_UP && key.startsWith("C") && (moved || stop)) {
        settle(SystemClock.uptimeMillis());
      } else save();
      invalidate();
      if (a == 1 && !multi) {
        if (!moved && h.moving != null) {
          String from = h.moving;
          h.moving = null;
          h.place(h.slot(from), from, x, y);
          return true;
        }
        if (!moved && !key.equals("base") && !key.isEmpty() && !stop) h.launchSlot(key);
        if (key.isEmpty() && y0 - y > 38 * d) h.drawer(null);
        if (key.isEmpty() && y - y0 > 45 * d) h.shade();
      }
    }
    return true;
  }
}
