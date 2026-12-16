#!/bin/bash
set -x
sudo waydroid shell screencap -p /sdcard/glow.png
sudo cp /var/lib/waydroid/data/media/0/glow.png glow.png || sudo find /var/lib/waydroid -name glow.png
ls -l glow.png
xdg-open glow.png &
