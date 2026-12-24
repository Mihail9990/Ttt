package app.portal.home;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.GridView;

/** A downward stroke must start at the beginning of the app list. */
final class ReturnGrid extends GridView {
    private final Runnable closeDrawer;
    private final int slop;
    private final float threshold;
    private float x, y;
    private boolean candidate, taken;

    ReturnGrid(Context context, Runnable closeDrawer) {
        super(context);
        this.closeDrawer = closeDrawer;
        slop = ViewConfiguration.get(context).getScaledTouchSlop();
        threshold = Math.max(slop * 3, 54 * getResources().getDisplayMetrics().density);
    }

    @Override public boolean dispatchTouchEvent(MotionEvent e) {
        int a = e.getActionMasked();
        if (a == MotionEvent.ACTION_DOWN) {
            taken = false;
            candidate = !canScrollVertically(-1);
            x = e.getX();
            y = e.getY();
        } else if (taken) {
            return true;
        } else if (a == MotionEvent.ACTION_POINTER_DOWN || a == MotionEvent.ACTION_CANCEL) {
            candidate = false;
        } else if (candidate && (a == MotionEvent.ACTION_MOVE || a == MotionEvent.ACTION_UP)) {
            float dx = Math.abs(e.getX() - x), dy = e.getY() - y;
            if (dy < -slop || (dx > slop && dx > dy) || canScrollVertically(-1)) {
                candidate = false;
            } else if (dy >= threshold && dy > 1.4f * dx) {
                taken = true;
                MotionEvent cancel = MotionEvent.obtain(e);
                cancel.setAction(MotionEvent.ACTION_CANCEL);
                super.dispatchTouchEvent(cancel);
                cancel.recycle();
                closeDrawer.run();
                return true;
            }
        }
        return super.dispatchTouchEvent(e);
    }
}
