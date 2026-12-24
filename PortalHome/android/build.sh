#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
sdk="${ANDROID_HOME:?Android SDK required}"
tools="$sdk/build-tools/35.0.0"
jar="$sdk/platforms/android-35/android.jar"
out="$(mktemp -d)"
mkdir "$out/classes" "$out/dex"
"$tools/aapt2" link -I "$jar" --manifest AndroidManifest.xml -o "$out/base.apk"
javac -encoding UTF-8 -source 8 -target 8 -bootclasspath "$jar:$tools/core-lambda-stubs.jar" -d "$out/classes" src/app/portal/home/*.java
"$tools/d8" --min-api 26 --lib "$jar" --output "$out/dex" "$out"/classes/app/portal/home/*.class
(cd "$out/dex" && zip -q -0 ../base.apk classes.dex)
"$tools/zipalign" -p 4 "$out/base.apk" "$out/aligned.apk"
key="${HOME}/.android/portal-preview.p12"
mkdir -p "$HOME/.android"
if [ ! -e "$key" ]; then
 keytool -genkeypair -keystore "$key" -alias preview -keyalg RSA -keysize 2048 -validity 3650 -storepass android -keypass android -dname 'CN=Portal Preview'
fi
"$tools/apksigner" sign --ks "$key" --ks-pass pass:android --out Portal-Preview.apk "$out/aligned.apk"
"$tools/apksigner" verify --verbose Portal-Preview.apk
