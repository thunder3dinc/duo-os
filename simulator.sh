#!/bin/bash
set -x
sudo apt update
sudo apt install -y waydroid adb curl unzip
sudo waydroid init
waydroid session start &
sleep 5
waydroid show-full-ui
