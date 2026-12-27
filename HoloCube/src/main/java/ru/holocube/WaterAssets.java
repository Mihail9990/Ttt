package ru.holocube;

import android.graphics.*;
import android.media.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Decode once off the UI thread. Resources belong to the home activity. */
final class WaterAssets {
  static final int[] SKINS = {
    R.drawable.water_info,
    R.drawable.water_move,
    R.drawable.water_share,
    R.drawable.water_add,
    R.drawable.water_remove,
    R.drawable.water_swap,
    R.drawable.water_delete,
    R.drawable.water_clear,
    R.drawable.water_rim
  };
  final Bitmap[] textures = new Bitmap[SKINS.length];
  private final SoundPool pool =
      new SoundPool.Builder()
          .setMaxStreams(2)
          .setAudioAttributes(
              new AudioAttributes.Builder()
                  .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                  .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                  .build())
          .build();
  private final int[] sounds = new int[3];
  private volatile boolean ready;

  WaterAssets(Home h) {
    sounds[0] = pool.load(h, R.raw.water_rise, 1);
    sounds[1] = pool.load(h, R.raw.water_pop, 1);
    sounds[2] = pool.load(h, R.raw.water_return, 1);
    ExecutorService worker = Executors.newSingleThreadExecutor();
    worker.execute(
        () -> {
          for (int i = 0; i < SKINS.length; i++)
            textures[i] = BitmapFactory.decodeResource(h.getResources(), SKINS[i]);
          ready = true;
        });
    worker.shutdown();
  }

  Bitmap get(int i) {
    return ready ? textures[i] : null;
  }

  void play(int i) {
    pool.play(sounds[i], .32f, .32f, 1, 0, 1);
  }

  void release() {
    pool.release();
  }
}
