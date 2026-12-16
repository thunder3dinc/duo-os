#!/bin/sh
# Build the Glow OS debug APK directly with the Android SDK tools.
# Use this when Gradle cannot run. Normal builds use ./gradlew assembleDebug.
set -e
cd "$(dirname "$0")"
export ANDROID_HOME="${ANDROID_HOME:-$HOME/Android/Sdk}"
BT="$ANDROID_HOME/build-tools/35.0.0"
JAR="$ANDROID_HOME/platforms/android-35/android.jar"
OUT="app/build/outputs/apk/debug"
WORK="app/build/manual"
mkdir -p "$OUT" "$WORK/gen" "$WORK/classes" "$WORK/dex"
"$BT/aapt2" compile --dir app/src/main/res -o "$WORK/res.zip"
"$BT/aapt2" link -o "$WORK/unsigned.apk" -I "$JAR" \
  --manifest app/src/main/AndroidManifest.xml --rename-manifest-package com.alantendencia.duoos \
  --java "$WORK/gen" --min-sdk-version 26 --target-sdk-version 35 \
  "$WORK/res.zip"
find app/src/main/java "$WORK/gen" -name "*.java" > "$WORK/sources.txt"
javac -encoding UTF-8 -source 17 -target 17 -cp "$JAR" -d "$WORK/classes" @"$WORK/sources.txt"
"$BT/d8" --lib "$JAR" --min-api 26 --output "$WORK/dex" $(find "$WORK/classes" -name "*.class")
cp "$WORK/unsigned.apk" "$WORK/with-dex.apk"
cd "$WORK/dex" && zip -q ../with-dex.apk classes.dex && cd - >/dev/null
"$BT/zipalign" -f 4 "$WORK/with-dex.apk" "$WORK/aligned.apk"
if [ ! -f "$WORK/debug.keystore" ]; then
  keytool -genkeypair -keystore "$WORK/debug.keystore" -storepass android \
    -keypass android -alias androiddebugkey -keyalg RSA -keysize 2048 \
    -validity 10000 -dname "CN=Android Debug,O=Glow OS,C=US" >/dev/null 2>&1
fi
"$BT/apksigner" sign --ks "$WORK/debug.keystore" --ks-pass pass:android \
  --key-pass pass:android --out "$OUT/app-debug.apk" "$WORK/aligned.apk"
"$BT/apksigner" verify "$OUT/app-debug.apk"
echo "APK built: $OUT/app-debug.apk"
