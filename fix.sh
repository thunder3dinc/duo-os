#!/bin/bash
set -x
base64 -d glow.txt > glow.apk
waydroid app install glow.apk
waydroid app launch com.alantendencia.duoos
sleep 5
adb connect 192.168.240.112:5555 || true
sleep 3
adb shell screencap -p /sdcard/glow.png || true
adb pull /sdcard/glow.png glow.png || true
xdg-open glow.png &
waydroid status
