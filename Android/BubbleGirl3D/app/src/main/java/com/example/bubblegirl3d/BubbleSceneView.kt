package com.example.bubblegirl3d

import android.content.Context
import android.opengl.GLSurfaceView
import android.view.MotionEvent
import kotlin.math.abs

class BubbleSceneView(context: Context) : GLSurfaceView(context) {
    private val sceneRenderer = BubbleRenderer()
    var onSwipeUp: (() -> Unit)? = null
    private var downX = 0f
    private var downY = 0f

    init {
        setEGLContextClientVersion(2)
        setRenderer(sceneRenderer)
        renderMode = RENDERMODE_CONTINUOUSLY
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                downX = event.x
                downY = event.y
                return true
            }
            MotionEvent.ACTION_UP -> {
                val dx = event.x - downX
                val dy = event.y - downY
                if (dy < -80f && abs(dx) < 120f) {
                    onSwipeUp?.invoke()
                } else if (abs(dy) < 35f && abs(dx) < 35f) {
                    val nx = (event.x / width.coerceAtLeast(1)) * 2f - 1f
                    val ny = 1f - (event.y / height.coerceAtLeast(1)) * 2f
                    queueEvent { sceneRenderer.touch(nx, ny, true) }
                }
                return true
            }
        }
        return true
    }
}
