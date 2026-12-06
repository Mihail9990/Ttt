package com.example.bubblegirl3d

import android.opengl.GLES20
import android.opengl.GLSurfaceView
import android.opengl.Matrix
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.FloatBuffer
import javax.microedition.khronos.egl.EGLConfig
import javax.microedition.khronos.opengles.GL10
import kotlin.math.*

class BubbleRenderer : GLSurfaceView.Renderer {
    private val vertexShader = """
        attribute vec3 aPosition;
        uniform mat4 uMVP;
        void main(){ gl_Position=uMVP*vec4(aPosition,1.0); }
    """.trimIndent()
    private val fragmentShader = """
        precision mediump float;
        uniform vec4 uColor;
        void main(){ gl_FragColor=uColor; }
    """.trimIndent()
    private var program = 0
    private var pos = 0
    private var mvpLoc = 0
    private var colorLoc = 0
    private val projection = FloatArray(16)
    private val view = FloatArray(16)
    private val model = FloatArray(16)
    private val mvp = FloatArray(16)
    private val identity = FloatArray(16)
    private lateinit var sphere: FloatBuffer
    private var sphereCount = 0
    private val bubbles = mutableListOf<Bubble>()
    private var last = System.nanoTime()
    private var width = 1
    private var height = 1
    private var touchX = 0f
    private var touchY = 0f

    data class Bubble(var x: Float, var y: Float, var z: Float, var r: Float, var speed: Float, var phase: Float)

    override fun onSurfaceCreated(gl: GL10?, config: EGLConfig?) {
        GLES20.glClearColor(0.035f, 0.075f, 0.13f, 1f)
        GLES20.glEnable(GLES20.GL_DEPTH_TEST)
        GLES20.glEnable(GLES20.GL_BLEND)
        GLES20.glBlendFunc(GLES20.GL_SRC_ALPHA, GLES20.GL_ONE_MINUS_SRC_ALPHA)
        program = createProgram(vertexShader, fragmentShader)
        pos = GLES20.glGetAttribLocation(program, "aPosition")
        mvpLoc = GLES20.glGetUniformLocation(program, "uMVP")
        colorLoc = GLES20.glGetUniformLocation(program, "uColor")
        sphere = makeSphere(20, 28)
        sphereCount = sphere.limit() / 3
        Matrix.setIdentityM(identity, 0)
        repeat(18) { bubbles.add(randomBubble()) }
    }

    override fun onSurfaceChanged(gl: GL10?, w: Int, h: Int) {
        width = w; height = h
        GLES20.glViewport(0, 0, w, h)
        Matrix.perspectiveM(projection, 0, 45f, w.toFloat() / h.coerceAtLeast(1), 0.1f, 100f)
        Matrix.setLookAtM(view, 0, 0f, 1.1f, 7.5f, 0f, 1.1f, 0f, 0f, 1f, 0f)
    }

    override fun onDrawFrame(gl: GL10?) {
        val now = System.nanoTime()
        val dt = ((now - last) / 1e9).toFloat().coerceIn(0f, 0.05f)
        last = now
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT or GLES20.GL_DEPTH_BUFFER_BIT)
        GLES20.glUseProgram(program)

        drawSphere(-3.1f, 1.3f, -3.5f, 2.2f, floatArrayOf(0.08f,0.24f,0.32f,1f))
        drawSphere(3.2f, 1.7f, -4f, 2.5f, floatArrayOf(0.12f,0.20f,0.35f,1f))
        drawSphere(0f, -2.4f, -2f, 4.8f, floatArrayOf(0.07f,0.19f,0.20f,1f))

        // Placeholder character: replace with a rigged semi-realistic model in a later milestone.
        drawSphere(0f, 1.78f, 0f, 0.67f, floatArrayOf(0.12f,0.055f,0.045f,1f))
        drawSphere(0f, 1.86f, 0.18f, 0.48f, floatArrayOf(0.95f,0.69f,0.54f,1f))
        drawSphere(-0.22f, 2.04f, 0.12f, 0.25f, floatArrayOf(0.10f,0.045f,0.035f,1f))
        drawSphere(0.22f, 2.04f, 0.12f, 0.25f, floatArrayOf(0.10f,0.045f,0.035f,1f))
        drawSphere(0f, 0.68f, 0f, 0.88f, floatArrayOf(0.30f,0.48f,0.72f,1f))
        drawSphere(-0.62f, 0.93f, 0.04f, 0.28f, floatArrayOf(0.95f,0.69f,0.54f,1f))
        drawSphere(0.62f, 0.93f, 0.04f, 0.28f, floatArrayOf(0.95f,0.69f,0.54f,1f))
        drawSphere(0.55f, 1.48f, 0.55f, 0.11f, floatArrayOf(0.85f,0.78f,0.58f,1f))

        val t = now / 1e9f
        if (t % 2.4f < dt) bubbles.add(Bubble(0.65f, 1.52f, 0.45f, 0.12f, 0.55f, t))
        val iterator = bubbles.iterator()
        while (iterator.hasNext()) {
            val b = iterator.next()
            b.y += b.speed * dt
            b.x += sin(t * 1.2f + b.phase) * dt * 0.18f
            b.phase += dt
            if (b.y > 4.0f) { iterator.remove(); continue }
            val hue = (sin(b.phase * 2f) + 1f) * 0.5f
            drawSphere(b.x, b.y, b.z, b.r, floatArrayOf(0.55f + hue*0.35f, 0.78f, 0.98f, 0.42f))
            drawSphere(b.x - b.r*0.28f, b.y + b.r*0.32f, b.z + b.r*0.72f, b.r*0.12f, floatArrayOf(1f,1f,1f,0.85f))
        }
        while (bubbles.size < 18) bubbles.add(randomBubble())
    }

    fun touch(nx: Float, ny: Float, down: Boolean) {
        if (!down) return
        val hit = bubbles.firstOrNull {
            val sx = it.x / 4f
            val sy = (it.y - 1.2f) / 4f
            hypot(sx - nx, sy - ny) < (it.r / 2f + 0.10f)
        }
        if (hit != null) bubbles.remove(hit)
        else if (bubbles.size < 45) bubbles.add(Bubble(nx*2.3f, ny*2.0f+1.5f, 0.3f, 0.20f, 0.8f, System.nanoTime()/1e9f))
    }

    private fun drawSphere(x: Float, y: Float, z: Float, r: Float, color: FloatArray) {
        Matrix.setIdentityM(model, 0)
        Matrix.translateM(model, 0, x, y, z)
        Matrix.scaleM(model, 0, r, r, r)
        Matrix.multiplyMM(mvp, 0, view, 0, model, 0)
        val finalMvp = FloatArray(16)
        Matrix.multiplyMM(finalMvp, 0, projection, 0, mvp, 0)
        GLES20.glUniformMatrix4fv(mvpLoc, 1, false, finalMvp, 0)
        GLES20.glUniform4fv(colorLoc, 1, color, 0)
        sphere.position(0)
        GLES20.glEnableVertexAttribArray(pos)
        GLES20.glVertexAttribPointer(pos, 3, GLES20.GL_FLOAT, false, 0, sphere)
        GLES20.glDrawArrays(GLES20.GL_TRIANGLES, 0, sphereCount)
        GLES20.glDisableVertexAttribArray(pos)
    }

    private fun randomBubble() = Bubble(
        (Math.random().toFloat()-0.5f)*2.7f,
        Math.random().toFloat()*3.5f-0.2f,
        -0.4f + Math.random().toFloat()*0.8f,
        0.08f + Math.random().toFloat()*0.20f,
        0.25f + Math.random().toFloat()*0.55f,
        Math.random().toFloat()*6f
    )

    private fun makeSphere(stacks: Int, slices: Int): FloatBuffer {
        val data = ArrayList<Float>()
        fun vertex(phi: Double, theta: Double) {
            val x = (sin(phi)*cos(theta)).toFloat()
            val y = cos(phi).toFloat()
            val z = (sin(phi)*sin(theta)).toFloat()
            data.add(x); data.add(y); data.add(z)
        }
        for (i in 0 until stacks) {
            val p1 = Math.PI*i/stacks
            val p2 = Math.PI*(i+1)/stacks
            for (j in 0 until slices) {
                val t1 = 2*Math.PI*j/slices
                val t2 = 2*Math.PI*(j+1)/slices
                vertex(p1,t1); vertex(p2,t1); vertex(p2,t2)
                vertex(p1,t1); vertex(p2,t2); vertex(p1,t2)
            }
        }
        val buf = ByteBuffer.allocateDirect(data.size*4).order(ByteOrder.nativeOrder()).asFloatBuffer()
        data.forEach { buf.put(it) }; buf.position(0)
        return buf
    }

    private fun compile(type: Int, source: String): Int {
        val shader = GLES20.glCreateShader(type)
        GLES20.glShaderSource(shader, source); GLES20.glCompileShader(shader)
        return shader
    }
    private fun createProgram(vs: String, fs: String): Int {
        val v = compile(GLES20.GL_VERTEX_SHADER, vs)
        val f = compile(GLES20.GL_FRAGMENT_SHADER, fs)
        val p = GLES20.glCreateProgram()
        GLES20.glAttachShader(p,v); GLES20.glAttachShader(p,f); GLES20.glLinkProgram(p)
        return p
    }
}
