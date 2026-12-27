# Проверка переноса в Android

Используйте отдельный тестовый эмулятор с Android 8.0 или новее и минимум двумя приложениями в меню. Установите сборку HoloCube. Тест запускает Home, переключает настройки на отдельный файл qa и рисует кадры в Bitmap через код лаунчера.

Для сборки теста нужны JDK 17, Android SDK 35, Build Tools 35.0.0 и platform-tools в PATH. Запускайте из tests/android. Задайте ANDROID_HOME, путь APP_JAR к JAR с классами этой версии лаунчера до запуска D8 и путь KEYSTORE к тому же хранилищу, которым подписан тестируемый APK. Пароль запрашивает apksigner.

```bash
set -eu
out=$(mktemp -d)
sdk="$ANDROID_HOME/platforms/android-35/android.jar"
tools="$ANDROID_HOME/build-tools/35.0.0"
export PATH="$tools:$PATH"
javac -source 8 -target 8 -bootclasspath "$sdk:$tools/core-lambda-stubs.jar" \
  -cp "$APP_JAR" -d "$out" TransferRunner.java
aapt2 link -I "$sdk" --manifest AndroidManifest.xml --min-sdk-version 26 \
  --target-sdk-version 35 -o "$out/base.apk"
cd "$out"
jar cf runner.jar ru
d8 --min-api 26 --lib "$sdk" --classpath "$APP_JAR" runner.jar
zip -q base.apk classes.dex
zipalign -f 4 base.apk aligned.apk
apksigner sign --ks "$KEYSTORE" --out test.apk aligned.apk
adb install -r test.apk
adb shell am instrument -w ru.holocube.tests/ru.holocube.TransferRunner
```

Успешный запуск выводит PASS. Для просмотра трёх фаз замены на кубе и панели скопируйте кадры командой `adb pull /sdcard/Android/data/ru.holocube/files`. Эти кадры показывают только слой с плитками на однотонном фоне. Скорость анимации на физическом устройстве тест не измеряет.
