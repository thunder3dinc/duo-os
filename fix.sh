#!/bin/bash
set -x
sudo waydroid shell -- screencap -p /sdcard/glow.png || sudo waydroid shell screencap -p /data/media/0/glow.png
sudo find /var/lib/waydroid -name glow.png -exec cp {} glow.png \;
ls -l glow.png
xdg-open glow.png &
