import static java.lang.Math.*;

import java.awt.image.BufferedImage;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import javax.imageio.ImageIO;

/**
 * Offline light response tables for the moving Android meshes. Rows in the annulus run from the
 * inside out. Column zero points right, winding clockwise. java tools/WaterOptics.java (JDK 17,
 * from HoloCube).
 */
public class WaterOptics {
  static double band(double x, double width) {
    return exp(-x * x / (width * width));
  }

  static double spot(double x, double y, double sx, double sy) {
    return band(x, sx) * band(y, sy);
  }

  static int unit(double d) {
    return (int) round(255 * max(0, min(1, d)));
  }

  static int rgba(double r, double g, double b, double a) {
    return unit(a) << 24 | unit(r) << 16 | unit(g) << 8 | unit(b);
  }

  static void save(BufferedImage b, String name) throws Exception {
    ImageIO.write(b, "png", new File("src/main/res/drawable-nodpi/water_" + name + ".png"));
  }

  static void film() throws Exception {
    int w = 1536, h = 192;
    BufferedImage b = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
    for (int i = 0; i < w; i++) {
      double a = 2 * PI * i / (w - 1),
          f = sin(4 * a + .6 * sin(9 * a)),
          k = sin(11 * a + cos(a * 7));
      for (int j = 0; j < h; j++) {
        double t = 1 - (double) j / (h - 1);
        // Converging bands of reflected light, separated by dark refraction valleys.
        double s = t * (1 + .18 * f + .13 * k + .09 * cos(15 * a + 7 * t));
        double u = sin(7 * a + 8 * s + sin(3 * a) * 2), v = cos(4 * a - 4 * s + cos(11 * a));
        double rim = band(t - .025, .021), core = band(s - .117, .066);
        double caustic = band(s - .31 - .09 * u, .048 + .048 * (1 + v));
        double flare = band(s - .49 - .19 * v, .085 + .034 * u);
        double glint = band(s - .124 - .055 * k, .025) * pow(.5 + .5 * sin(13 * a + 9 * s), 3);
        double sun = band(v - .94, .22) * (core + .72 * caustic + .28 * flare);
        double blue = core * (.55 + .42 * u) + caustic * (.55 - .4 * v) + flare * .33;
        double light =
            rim * (.73 + .23 * f)
                + glint
                + .65 * caustic * pow(max(0, u), 3)
                + .32 * core * max(0, k);
        double haze = .28 * band(s - .32, .33);
        double alpha =
            min(.99, (1 - t * t * t) * (.07 + haze + light + blue + .6 * sun + .48 * band(s, .16)));
        b.setRGB(
            i,
            j,
            rgba(
                .035 + light + .27 * blue + sun,
                .121 + light + .66 * blue + .48 * sun,
                .32 + light + blue + .095 * sun,
                alpha));
      }
    }
    save(b, "rim");
  }

  static void sphere(String name, int rgb) throws Exception {
    int size = 288;
    BufferedImage b = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
    for (int j = 0; j < size; j++)
      for (int i = 0; i < size; i++) {
        double x = 2 * (i + .5) / size - 1, y = 2 * (j + .5) / size - 1;
        double r = hypot(x, y), z = sqrt(max(0, 1 - r * r)), a = atan2(y, x);
        double fresnel = .025 + .915 * pow(1 - z, 3);
        double lip = band(r - .977, .017), arc = band(r - .89, .05), glow = band(r - .82, .17);
        double wave = sin(4 * a + z * 4), warm = pow(max(0, cos(a - .96)), 8);
        double edge = .64 * lip + .46 * arc * (.52 + .48 * wave) + .34 * glow + .24 * pow(r, 4);
        // Reflected ceiling strip and two smaller opposing softboxes.
        double sky = spot(x + .24, y + .76 - .58 * x * x, .44, .08);
        double key = spot(x + .38, y + .76 - .54 * x * x, .205, .036);
        double kick = spot(x - .33, y - .858 + .6 * x * x, .32, .051);
        double pin = spot(x + .65, y + .38 - .93 * (x + .65), .08, .11);
        double white =
            .48 * lip
                + .43 * sky
                + key
                + kick
                + .78 * pin
                + .36 * fresnel
                + .41 * arc * pow(max(0, cos(3 * a - .5)), 6);
        double luminous = edge + .34 * sky + .22 * kick + .115 + .145 * max(0, -y);
        double red = (rgb >> 16) / 255., green = (rgb >> 8 & 255) / 255., blue = (rgb & 255) / 255.;
        double amber = warm * (.33 * glow + .5 * arc);
        double opacity =
            min(.998, .49 + .41 * glow + .5 * white + .35 * fresnel) * min(1, (1 - r) * size / 2);
        b.setRGB(
            i,
            j,
            rgba(
                .01 + red * luminous + white + amber,
                .018 + green * luminous + white + .53 * amber,
                .092 + blue * luminous + white + .15 * amber,
                opacity));
      }
    save(b, name);
  }

  // Short rising resonances of collapsing air cavities. No samples or music.
  static void le(DataOutputStream s, int n, int bytes) throws Exception {
    for (int i = 0; i < bytes; i++) s.writeByte(n >> (8 * i));
  }

  static void sound(String name, double... bubbles) throws Exception {
    int rate = 24000, n = rate / 2;
    try (DataOutputStream s =
        new DataOutputStream(new FileOutputStream("src/main/res/raw/water_" + name + ".wav"))) {
      s.writeBytes("RIFF");
      le(s, 36 + 2 * n, 4);
      s.writeBytes("WAVEfmt ");
      le(s, 16, 4);
      le(s, 1, 2);
      le(s, 1, 2);
      le(s, rate, 4);
      le(s, 2 * rate, 4);
      le(s, 2, 2);
      le(s, 16, 2);
      s.writeBytes("data");
      le(s, 2 * n, 4);
      java.util.Random rng = new java.util.Random(312);
      for (int i = 0; i < n; i++) {
        double v = 0;
        for (int j = 0; j < bubbles.length; j += 3) {
          double t = (double) i / rate - bubbles[j];
          if (t < 0) continue;
          double phase = 2 * PI * bubbles[j + 1] * t * (1 + 2.5 * t);
          v +=
              bubbles[j + 2]
                  * (sin(phase)
                      + .13 * sin(phase * 2.06)
                      + .17 * (rng.nextDouble() - .5) * exp(-t * 100))
                  * exp(-t * 37)
                  * (1 - exp(-t * 650));
        }
        le(s, (int) (16000 * v), 2);
      }
    }
  }

  public static void main(String[] args) throws Exception {
    film();
    sphere("info", 0xffb344);
    sphere("move", 0x436bff);
    sphere("share", 0xd236ff);
    sphere("add", 0x01e6b6);
    sphere("remove", 0x893fff);
    sphere("swap", 0x00ceff);
    sphere("delete", 0xff194d);
    sphere("clear", 0x82b8ff);
    sound("rise", 0, 530, .6, .055, 933, .35, .137, 686, .6, .21, 1343, .2, .24, 1798, .13);
    sound("pop", 0, 807, .95, .014, 491, .46, .043, 1659, .3, .077, 2043, .16);
    sound("return", 0, 1156, .36, .048, 802, .4, .135, 465, .62, .195, 616, .2);
  }
}
