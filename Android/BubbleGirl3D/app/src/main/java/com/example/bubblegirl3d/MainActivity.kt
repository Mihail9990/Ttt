package com.example.bubblegirl3d

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface
import android.content.Intent
import android.content.pm.PackageManager

class MainActivity : Activity() {
    private lateinit var scene: BubbleSceneView
    private lateinit var drawer: SwipeDismissLayout
    private var drawerOpen = false
    private var downY = 0f
    private var downX = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
            View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION

        val root = FrameLayout(this)
        scene = BubbleSceneView(this)
        scene.onSwipeUp = { if (!drawerOpen) openDrawer() }
        root.addView(scene, FrameLayout.LayoutParams(-1, -1))

        val hint = TextView(this).apply {
            text = "Коснись пузыря  •  Свайп вверх — приложения"
            setTextColor(Color.WHITE)
            textSize = 12f
            alpha = 0.78f
            gravity = Gravity.CENTER
            setPadding(20, 12, 20, 12)
            setBackgroundColor(0x33202A40)
        }
        val hintParams = FrameLayout.LayoutParams(-1, -2, Gravity.BOTTOM)
        hintParams.setMargins(24, 0, 24, 28)
        root.addView(hint, hintParams)

        drawer = buildDrawer()
        drawer.onSwipeDown = { if (drawerOpen) closeDrawer() }
        drawer.visibility = View.GONE
        val drawerParams = FrameLayout.LayoutParams(-1, -1)
        root.addView(drawer, drawerParams)

        root.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> { downY = event.y; downX = event.x; false }
                MotionEvent.ACTION_UP -> {
                    val dy = event.y - downY
                    val dx = kotlin.math.abs(event.x - downX)
                    if (kotlin.math.abs(dy) > 70 && dx < 100) {
                        if (dy < 0 && !drawerOpen) openDrawer()
                        else if (dy > 0 && drawerOpen) closeDrawer()
                    }
                    false
                }
                else -> false
            }
        }
        setContentView(root)
    }

    private fun buildDrawer(): SwipeDismissLayout {
        val panel = SwipeDismissLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 48, 24, 24)
            setBackgroundColor(0xEE101A2B.toInt())
        }
        val top = TextView(this).apply {
            text = "Приложения"
            textSize = 26f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }
        panel.addView(top)
        val close = TextView(this).apply {
            text = "Свайп вниз, чтобы вернуться"
            textSize = 13f
            setTextColor(0xFFB9C9DD.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 20)
        }
        panel.addView(close)
        val apps = packageManager.getInstalledApplications(PackageManager.GET_META_DATA)
            .filter { packageManager.getLaunchIntentForPackage(it.packageName) != null }
            .sortedBy { packageManager.getApplicationLabel(it).toString().lowercase() }
        for (app in apps) {
            val item = TextView(this).apply {
                text = "✦  ${packageManager.getApplicationLabel(app)}"
                textSize = 17f
                setTextColor(Color.WHITE)
                setPadding(16, 14, 16, 14)
                setOnClickListener {
                    packageManager.getLaunchIntentForPackage(app.packageName)?.let { startActivity(it) }
                }
            }
            panel.addView(item)
        }
        return panel
    }

    private fun openDrawer() {
        drawerOpen = true
        drawer.visibility = View.VISIBLE
        drawer.alpha = 0f
        drawer.animate().alpha(1f).setDuration(180).start()
    }

    private fun closeDrawer() {
        drawerOpen = false
        drawer.animate().alpha(0f).setDuration(150).withEndAction {
            drawer.visibility = View.GONE
            drawer.alpha = 1f
        }.start()
    }

    override fun onPause() { super.onPause(); scene.onPause() }
    override fun onResume() { super.onResume(); scene.onResume() }
}
