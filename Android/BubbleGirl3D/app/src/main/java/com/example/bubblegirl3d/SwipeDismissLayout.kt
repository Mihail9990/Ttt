package com.example.bubblegirl3d

import android.content.Context
import android.view.MotionEvent
import android.widget.LinearLayout

class SwipeDismissLayout(context: Context) : LinearLayout(context) {
    var onSwipeDown: (() -> Unit)? = null
    private var downY = 0f

    override fun dispatchTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) downY = event.y
        if (event.action == MotionEvent.ACTION_UP && event.y - downY > 80f) {
            onSwipeDown?.invoke()
            return true
        }
        return super.dispatchTouchEvent(event)
    }
}
