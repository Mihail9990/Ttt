package ru.holocube;

import static android.opengl.EGL14.*;
import static android.opengl.GLES30.*;

import android.graphics.SurfaceTexture;
import android.opengl.*;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.TextureView;
import java.io.*;
import java.nio.charset.StandardCharsets;

/** GPU optics with one replaceable frame, independent of input and label rendering. */
final class WaterGL extends TextureView implements TextureView.SurfaceTextureListener {
  private static final String VERTEX =
      "#version 300 es\nout vec2 uv;\nvoid main(){"
          + "vec2 v=vec2((gl_VertexID<<1)&2,gl_VertexID&2);"
          + "uv=vec2(v.x,1.-v.y);gl_Position=vec4(v*2.-1.,0.,1.);}";
  private final WaterSurface water;
  private final WaterMenu menu;
  private Renderer renderer;
  boolean ready;

  WaterGL(WaterMenu owner) {
    super(owner.h);
    menu = owner;
    water = owner.surface;
    setOpaque(false);
    setSurfaceTextureListener(this);
    setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
  }

  void update() {
    Renderer r = renderer;
    if (r != null && !r.failed) r.offer();
  }

  public void onSurfaceTextureAvailable(SurfaceTexture output, int width, int height) {
    renderer = new Renderer(output, width, height);
    update();
  }

  public boolean onSurfaceTextureDestroyed(SurfaceTexture output) {
    Renderer old = renderer;
    renderer = null;
    ready = false;
    if (old == null) return true;
    old.stop();
    return false;
  }

  public void onSurfaceTextureSizeChanged(SurfaceTexture output, int w, int h) {}

  public void onSurfaceTextureUpdated(SurfaceTexture output) {
    if (!ready && renderer != null && !renderer.failed) {
      ready = true;
      menu.invalidate();
    }
  }

  private final class Renderer {
    final HandlerThread thread = new HandlerThread("Water optics");
    final Handler queue;
    final SurfaceTexture output;
    final int width, height;
    final float[] pending = new float[12 + 3 * WaterMotion.MAX], frame = pending.clone();
    boolean queued;
    volatile boolean failed;
    EGLDisplay display = EGL_NO_DISPLAY;
    EGLContext context = EGL_NO_CONTEXT;
    EGLSurface surface = EGL_NO_SURFACE;
    int program, shape, wave, optics, bubbles;

    Renderer(SurfaceTexture output, int w, int h) {
      this.output = output;
      int budget = water.quality == 3 ? 1440 : water.quality == 2 ? 960 : 640;
      float scale = Math.min(1, budget / (float) w);
      width = Math.max(1, Math.round(w * scale));
      height = Math.max(1, Math.round(h * scale));
      output.setDefaultBufferSize(width, height);
      thread.start();
      queue = new Handler(thread.getLooper());
    }

    synchronized void offer() {
      WaterMotion m = water.m;
      pending[0] = m.shellX;
      pending[1] = m.shellY;
      pending[2] = Math.max(1, m.rx);
      pending[3] = Math.max(1, m.ry);
      pending[4] = m.waveX;
      pending[5] = m.waveY;
      pending[6] = m.wave;
      pending[7] = m.radius;
      pending[8] = m.time * m.movement;
      pending[9] = water.bend;
      pending[10] = water.light / 255f;
      pending[11] = m.movement;
      for (int i = 0; i < m.count; i++) {
        int k = 12 + 3 * i;
        pending[k] = m.x[i];
        pending[k + 1] = m.y[i];
        pending[k + 2] = m.size[i];
      }
      if (!queued) {
        queued = true;
        queue.post(this::render);
      }
    }

    void render() {
      try {
        if (failed) return;
        if (program == 0) init();
        synchronized (this) {
          System.arraycopy(pending, 0, frame, 0, frame.length);
          queued = false;
        }
        glUniform4fv(shape, 1, frame, 0);
        glUniform4fv(wave, 1, frame, 4);
        glUniform4fv(optics, 1, frame, 8);
        glUniform3fv(bubbles, water.m.count, frame, 12);
        glDrawArrays(GL_TRIANGLES, 0, 3);
        check(glGetError() == GL_NO_ERROR && eglSwapBuffers(display, surface), "draw");
      } catch (Exception ex) {
        failed = true;
        Log.w("HoloCube", "Water optics unavailable, using Canvas", ex);
        menu.post(
            () -> {
              if (renderer == this) {
                ready = false;
                menu.invalidate();
              }
            });
        release();
      }
    }

    void stop() {
      queue.removeCallbacksAndMessages(null);
      queue.post(
          () -> {
            release();
            output.release();
            thread.quitSafely();
          });
    }

    void release() {
      if (display == EGL_NO_DISPLAY) return;
      eglMakeCurrent(display, EGL_NO_SURFACE, EGL_NO_SURFACE, EGL_NO_CONTEXT);
      if (surface != EGL_NO_SURFACE) eglDestroySurface(display, surface);
      if (context != EGL_NO_CONTEXT) eglDestroyContext(display, context);
      eglReleaseThread();
      eglTerminate(display);
      display = EGL_NO_DISPLAY;
    }

    void check(boolean ok, String what) {
      if (!ok) throw new IllegalStateException(what + " EGL " + Integer.toHexString(eglGetError()));
    }

    int compile(int type, String source) {
      int shader = glCreateShader(type);
      glShaderSource(shader, source);
      glCompileShader(shader);
      int[] ok = new int[1];
      glGetShaderiv(shader, GL_COMPILE_STATUS, ok, 0);
      if (ok[0] == 0) throw new IllegalStateException(glGetShaderInfoLog(shader));
      return shader;
    }

    void init() throws IOException {
      display = eglGetDisplay(EGL_DEFAULT_DISPLAY);
      int[] n = new int[1];
      check(eglInitialize(display, n, 0, n, 0), "initialize");
      int[] attrs = {
        EGL_SURFACE_TYPE,
        EGL_WINDOW_BIT,
        EGL_RENDERABLE_TYPE,
        EGLExt.EGL_OPENGL_ES3_BIT_KHR,
        EGL_RED_SIZE,
        8,
        EGL_GREEN_SIZE,
        8,
        EGL_BLUE_SIZE,
        8,
        EGL_ALPHA_SIZE,
        8,
        EGL_NONE
      };
      EGLConfig[] options = new EGLConfig[1];
      check(eglChooseConfig(display, attrs, 0, options, 0, 1, n, 0) && n[0] > 0, "config");
      context =
          eglCreateContext(
              display,
              options[0],
              EGL_NO_CONTEXT,
              new int[] {EGL_CONTEXT_CLIENT_VERSION, 3, EGL_NONE},
              0);
      check(context != EGL_NO_CONTEXT, "context");
      surface = eglCreateWindowSurface(display, options[0], output, new int[] {EGL_NONE}, 0);
      check(
          surface != EGL_NO_SURFACE && eglMakeCurrent(display, surface, surface, context),
          "surface");
      StringBuilder frag = new StringBuilder();
      try (BufferedReader lines =
          new BufferedReader(
              new InputStreamReader(
                  getContext().getAssets().open("water.frag"), StandardCharsets.UTF_8))) {
        String line;
        while ((line = lines.readLine()) != null) frag.append(line).append('\n');
      }
      program = glCreateProgram();
      glAttachShader(program, compile(GL_VERTEX_SHADER, VERTEX));
      glAttachShader(program, compile(GL_FRAGMENT_SHADER, frag.toString()));
      glLinkProgram(program);
      glGetProgramiv(program, GL_LINK_STATUS, n, 0);
      if (n[0] == 0) throw new IllegalStateException(glGetProgramInfoLog(program));
      glUseProgram(program);
      glGenTextures(1, n, 0);
      glBindTexture(GL_TEXTURE_2D, n[0]);
      glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_LINEAR);
      glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_LINEAR);
      glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_S, GL_CLAMP_TO_EDGE);
      glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_WRAP_T, GL_CLAMP_TO_EDGE);
      GLUtils.texImage2D(GL_TEXTURE_2D, 0, water.room, 0);
      glUniform1i(glGetUniformLocation(program, "room"), 0);
      glUniform1i(glGetUniformLocation(program, "detail"), water.quality);
      glUniform1i(glGetUniformLocation(program, "count"), water.m.count);
      glUniform2f(glGetUniformLocation(program, "screen"), water.m.width, water.m.height);
      shape = glGetUniformLocation(program, "shape");
      wave = glGetUniformLocation(program, "wave");
      optics = glGetUniformLocation(program, "optics");
      bubbles = glGetUniformLocation(program, "bubbles[0]");
      glViewport(0, 0, width, height);
      Log.i("HoloCube", "Water GL ready " + width + "x" + height);
    }
  }
}
