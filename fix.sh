#!/bin/bash
set -x
waydroid session stop || true
sudo systemctl stop waydroid-container || true
sudo sed -i '/persist.waydroid.multi_windows/d;/ro.hardware.gralloc/d;/ro.hardware.egl/d' /var/lib/waydroid/waydroid.cfg
echo 'persist.waydroid.multi_windows=true' | sudo tee -a /var/lib/waydroid/waydroid.cfg
echo 'ro.hardware.gralloc=default' | sudo tee -a /var/lib/waydroid/waydroid.cfg
echo 'ro.hardware.egl=swiftshader' | sudo tee -a /var/lib/waydroid/waydroid.cfg
sudo systemctl start waydroid-container
waydroid session start &
sleep 12
waydroid app launch com.android.settings || waydroid show-full-ui
waydroid status
