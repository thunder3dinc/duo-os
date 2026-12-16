#!/bin/bash
set -x
sudo apt update
sudo apt install -y curl ca-certificates adb unzip
curl https://repo.waydro.id | sudo bash
sudo apt install -y waydroid
sudo waydroid init
waydroid session start &
sleep 8
waydroid show-full-ui
