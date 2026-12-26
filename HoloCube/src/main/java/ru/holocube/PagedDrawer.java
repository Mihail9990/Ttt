package ru.holocube;

import static java.lang.Math.*;
import static ru.holocube.MenuLayout.*;

import android.graphics.*;
import android.graphics.drawable.*;
import android.text.*;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import java.util.*;

final class PagedDrawer extends FrameLayout {
  final Home h;
  final String target;
  final EditText query;
  final TextView dots, back;
  final List<String> entries = new ArrayList<>();
  final Map<String, List<String>> groups = new LinkedHashMap<>();
  String folder;
  int page, homePage, rows = ROWS;
  float x0, y0;
  boolean sliding;
  VelocityTracker tracker;
  final OverScroller scroller;

  PagedDrawer(Home home, String key) {
    super(home);
    h = home;
    target = key;
    scroller = new OverScroller(home);
    query = new EditText(h);
    dots = h.label("", 13);
    back = h.label("‹", 30);
  }

  void attach(LinearLayout body) {
    LinearLayout bar = h.box(true);
    GradientDrawable bg = new GradientDrawable();
    bg.setColor(0x33c0bec6);
    bg.setCornerRadius(h.dp(30));
    bar.setBackground(bg);
    body.addView(bar, -1, h.dp(48));
    back.setContentDescription("Назад");
    back.setOnClickListener(v -> back());
    back.setVisibility(GONE);
    back.setPadding(h.dp(16), 0, 0, 0);
    bar.addView(back, h.dp(38), -1);
    query.setBackground(null);
    query.setPadding(h.dp(18), 0, 0, 0);
    query.setTextSize(16);
    query.setHint("Поиск");
    query.setHintTextColor(0x99ffffff);
    query.setTextColor(Color.WHITE);
    query.setSingleLine(true);
    query.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH);
    query.setOnEditorActionListener(
        (v, a, e) -> {
          h.getSystemService(InputMethodManager.class)
              .hideSoftInputFromWindow(v.getWindowToken(), 0);
          return true;
        });
    bar.addView(query, new LinearLayout.LayoutParams(0, -1, 1));
    TextView options = h.label("⋮", 24);
    options.setContentDescription("Параметры меню");
    options.setPadding(0, 0, 0, 0);
    options.setGravity(Gravity.CENTER);
    options.setTextColor(0xbbffffff);
    bar.addView(options, h.dp(48), -1);
    options.setOnClickListener(
        v -> {
          PopupMenu menu = new PopupMenu(h, v);
          boolean enabled = h.pref.getBoolean("brandFolders", false);
          menu.getMenu()
              .add("Папки по издателю")
              .setCheckable(true)
              .setChecked(enabled)
              .setOnMenuItemClickListener(
                  item -> {
                    h.pref.edit().putBoolean("brandFolders", !enabled).apply();
                    folder = null;
                    filter();
                    return true;
                  });
          menu.getMenu()
              .add("Стандартное меню")
              .setOnMenuItemClickListener(
                  item -> {
                    h.set("drawerLayout", 0);
                    h.drawer(target);
                    return true;
                  });
          menu.getMenu()
              .add("Закрыть")
              .setOnMenuItemClickListener(
                  item -> {
                    h.close();
                    return true;
                  });
          menu.show();
        });
    body.addView(this, new LinearLayout.LayoutParams(-1, 0, 1));
    dots.setPadding(0, 0, 0, 0);
    dots.setGravity(Gravity.CENTER);
    body.addView(dots, -1, h.dp(34));
    dots.setOnClickListener(v -> go((page + 1) % pages(entries.size(), rows)));
    query.addTextChangedListener(
        new TextWatcher() {
          public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

          public void onTextChanged(CharSequence s, int start, int before, int count) {}

          public void afterTextChanged(Editable e) {
            filter();
          }
        });
    filter();
  }

  boolean back() {
    if (query.length() > 0) {
      query.setText("");
      return true;
    }
    if (folder == null) return false;
    folder = null;
    filter();
    go(min(homePage, pages(entries.size(), rows) - 1));
    return true;
  }

  void filter() {
    String text = query.getText().toString().trim().toLowerCase(Locale.getDefault());
    groups.clear();
    entries.clear();
    boolean groupApps =
        h.pref.getBoolean("brandFolders", false) && text.isEmpty() && folder == null;
    for (String id : h.names.keySet()) {
      String brand = group(id);
      if (folder != null && !folder.equals(brand)) continue;
      if (!h.names.get(id).toLowerCase(Locale.getDefault()).contains(text)) continue;
      if (groupApps && brand != null) groups.computeIfAbsent(brand, k -> new ArrayList<>()).add(id);
      else entries.add(id);
    }
    int position = 0;
    for (Map.Entry<String, List<String>> group : groups.entrySet()) {
      List<String> list = group.getValue();
      entries.add(position++, list.size() > 1 ? group.getKey() : list.get(0));
    }
    query.setHint(folder == null ? "Поиск" : folder);
    back.setVisibility(folder == null ? GONE : VISIBLE);
    page = 0;
    rebuild();
  }

  Bitmap miniatures(List<String> list) {
    Bitmap b = Bitmap.createBitmap(144, 144, Bitmap.Config.ARGB_8888);
    Canvas c = new Canvas(b);
    Paint p = new Paint(7);
    p.setColor(0xff3a3948);
    c.drawRoundRect(0, 0, 144, 144, 46, 46, p);
    for (int i = 0; i < min(9, list.size()); i++) {
      int x = 14 + i % 3 * 40, y = 14 + i / 3 * 40;
      c.drawBitmap(h.icons.get(list.get(i)), null, new Rect(x, y, x + 36, y + 36), p);
    }
    return b;
  }

  void bind(String id, int size, TextView tile) {
    boolean group = groups.containsKey(id);
    tile.setText(group ? id : h.names.get(id));
    Bitmap icon = group ? miniatures(groups.get(id)) : h.icons.get(id);
    BitmapDrawable image = new BitmapDrawable(getResources(), icon);
    image.setBounds(0, 0, size, size);
    tile.setCompoundDrawables(null, image, null, null);
    tile.setOnClickListener(
        v -> {
          if (group) {
            homePage = page;
            folder = id;
            filter();
          } else if (target == null) h.launch(id);
          else {
            h.put(target, id);
            h.close();
            h.desktop();
          }
        });
    if (!group && target == null) h.timedPress(tile, () -> h.drawerGesture.begin(id));
  }

  protected void onSizeChanged(int w, int height, int oldW, int oldH) {
    int first = page * rows * COLS;
    rows = max(1, min(ROWS, height / h.dp(86)));
    page = first / (rows * COLS);
    post(this::rebuild);
  }

  void rebuild() {
    scroller.forceFinished(true);
    sliding = false;
    removeAllViews();
    int w = getWidth(), height = getHeight();
    if (w == 0 || height == 0) return;
    scrollTo(page * w, 0);
    if (entries.isEmpty()) {
      TextView empty = h.label("Ничего не найдено", 16);
      empty.setGravity(Gravity.CENTER);
      addView(empty, -1, -1);
    }
    int width = w / COLS, cell = height / rows;
    int size = max(1, min(h.dp(76), min((int) (width * .67f), cell - h.dp(38))));
    int per = rows * COLS;
    for (int i = max(0, page - 1) * per; i < min(entries.size(), (page + 2) * per); i++) {
      TextView tile = h.label("", 13);
      tile.setPadding(h.dp(2), 0, h.dp(2), 0);
      tile.setGravity(Gravity.CENTER_HORIZONTAL | Gravity.TOP);
      tile.setMaxLines(2);
      tile.setEllipsize(TextUtils.TruncateAt.END);
      tile.setCompoundDrawablePadding(h.dp(5));
      tile.setIncludeFontPadding(false);
      tile.setShadowLayer(3, 0, 1, Color.BLACK);
      bind(entries.get(i), size, tile);
      LayoutParams lp = new LayoutParams(width, cell);
      lp.leftMargin = i / per * w + i % COLS * width;
      lp.topMargin = i % per / COLS * cell + max(0, (cell - size - h.dp(26)) / 2);
      addView(tile, lp);
    }
    indicator();
  }

  void indicator() {
    int n = pages(entries.size(), rows);
    SpannableStringBuilder label = new SpannableStringBuilder();
    int start = max(0, min(page - 6, n - 13));
    for (int i = start; i < min(start + 13, n); i++) {
      if (i > start) label.append("  ");
      label.append(
          "●",
          new android.text.style.ForegroundColorSpan(i == page ? Color.WHITE : 0x66ffffff),
          Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
    }
    dots.setText(label);
    dots.setContentDescription("Страница " + (page + 1) + " из " + n);
  }

  void go(int dest) {
    if (abs(page - dest) > 1) {
      page = dest;
      rebuild();
      return;
    }
    page = dest;
    indicator();
    scroller.startScroll(getScrollX(), 0, dest * getWidth() - getScrollX(), 0, 250);
    postInvalidateOnAnimation();
  }

  public void computeScroll() {
    if (scroller.computeScrollOffset()) {
      scrollTo(scroller.getCurrX(), 0);
      if (scroller.isFinished())
        post(
            () -> {
              if (scroller.isFinished() && !sliding && isAttachedToWindow()) rebuild();
            });
      else postInvalidateOnAnimation();
    }
  }

  public boolean onInterceptTouchEvent(MotionEvent e) {
    int a = e.getActionMasked();
    if (a == MotionEvent.ACTION_DOWN) {
      if (!scroller.isFinished()) {
        scroller.abortAnimation();
        rebuild();
      }
      x0 = e.getX();
      y0 = e.getY();
    }
    if (a == MotionEvent.ACTION_MOVE && abs(e.getX() - x0) > max(h.dp(8), abs(e.getY() - y0))) {
      sliding = true;
      return true;
    }
    return false;
  }

  public boolean onTouchEvent(MotionEvent e) {
    int a = e.getActionMasked();
    float dx = e.getX() - x0;
    if (a == MotionEvent.ACTION_MOVE) {
      if (!sliding && abs(dx) > max(h.dp(8), abs(e.getY() - y0))) sliding = true;
      if (sliding) {
        if (tracker == null) tracker = VelocityTracker.obtain();
        tracker.addMovement(e);
        int end = pages(entries.size(), rows) - 1;
        int width = getWidth();
        scrollTo((int) Scene.limit(page * width - dx, 0, end * width), 0);
      }
    } else if (a == MotionEvent.ACTION_UP || a == MotionEvent.ACTION_CANCEL) {
      float velocity = 0;
      if (tracker != null) {
        tracker.addMovement(e);
        tracker.computeCurrentVelocity(1000);
        velocity = tracker.getXVelocity() / h.d;
        tracker.recycle();
        tracker = null;
      }
      if (sliding) {
        sliding = false;
        go(
            a == MotionEvent.ACTION_CANCEL
                ? page
                : destination(page, pages(entries.size(), rows), dx, getWidth(), velocity));
      }
    }
    return true;
  }
}
