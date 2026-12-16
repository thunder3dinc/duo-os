# Duo OS Android

Real Android project for Duo OS. This is the Android app and launcher layer
for the Android 18 based Duo OS on Glow PXT Ultra. It is not a full AOSP
system image. The full system build comes later with an x86 host or cloud
builder.

## What is inside

1. LauncherActivity. A real Android home launcher. Android can set Duo OS as
   the default Home app. It lists every installed app and opens them.
2. ControlCenterActivity. Toggles for WiFi, Bluetooth, Airplane Mode,
   Flashlight, Do Not Disturb, Android Glow, Hand Gestures and AirDrop, plus
   brightness and volume sliders. Choices save on the device.
3. AndroidGlowActivity. Android Glow desktop mode screen with windows and a
   taskbar.
4. GlowPhotosActivity. Glow Photos, a Google Photos clone with real unlimited
   storage. It reads the device photo library into one grid.
5. CameraActivity. Camera with a Huawei Pura X View style experience in our
   own code, eight modes, real capture through the Android camera.
6. StoresActivity. Google Play Store plus alternative store installs for
   F-Droid, Aurora Store, APKPure, Amazon Appstore, Galaxy Store and
   AppGallery.
7. CustomizeActivity. Accent colors and your AI pick, saved on the device.
8. BatteryPauseActivity. Battery Pause with the real battery level. Pause
   the battery while the phone keeps working and can still charge.

## Build

Needs JDK 17 and the Android SDK with platform 35 and build tools 35.

```bash
export ANDROID_HOME=$HOME/Android/Sdk
./gradlew assembleDebug
```

The APK lands in app/build/outputs/apk/debug/app-debug.apk.

Install on a phone or emulator:

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

Then set Duo OS as the default Home app in Android settings to use it as
the launcher.

## Android version note

Duo OS is based on Android 18. The Android 18 SDK is not published for app
builds yet, so this project targets the newest published platform the
tooling here supports and will move up as Google publishes newer platforms.

## Build status on this machine

JDK 17, Gradle 8.7 and Android SDK platform 35 with build tools 35 were
installed here and a signed debug APK was built and verified with apksigner
and aapt2. The APK is at app/build/outputs/apk/debug/app-debug.apk.

Gradle itself cannot fork its daemon inside this sandbox, so the APK here
was built with build-apk.sh, which uses the same SDK tools Gradle uses:
aapt2, javac, d8, zipalign and apksigner. On a normal computer or in
Android Studio, ./gradlew assembleDebug builds the same app.

## Update December 15 2026

Duo OS must be Android. It is based on Android 18 for Glow PXT Ultra.
Ubuntu Linux in UTM is only the workshop. It is not Duo OS. The web demo
is not Duo OS either.

Real Android progress tonight:

1. Android project created with Launcher, Control Center, Android Glow,
   Glow Photos, Camera, Stores, Customize and Battery Pause.
2. Signed debug APK built at app/build/outputs/apk/debug/app-debug.apk.
3. APK verified with apksigner and aapt2.
4. Next work is testing on an Android emulator or phone, then the full
   Android 18 system build with an x86 host or cloud builder.
5. Duo OS will have everything from ColorOS 17 and above, built in our
   own code for Duo OS.

## All Android versions in one singular OS

Alan December 15 2026. Duo OS combines all Android versions from different companies in one singular OS. This includes Oppo, OnePlus, Nothing by OnePlus, Huawei, Honor, Xiaomi, Osta by Huawei, and the rest of the Android versions. Duo OS is Android based on Android 18, completely customizable with no limits, unlimited and infinite, and will have everything from ColorOS 17 and above.

## Feature Hub added December 15 2026

FeatureHubActivity is the Duo OS feature hub. It lists every company
Android version in one singular OS with signature features as toggles
saved on the device, all built in Duo OS own code:

Oppo ColorOS 17 and above, OnePlus OxygenOS, Nothing by OnePlus
Nothing OS, Huawei EMUI and HarmonyOS style, Honor MagicOS, Xiaomi
HyperOS, Osta by Huawei, Samsung One UI, Google Pixel Android, TCL
NXTPAPER, vivo OriginOS and Funtouch OS, realme UI, Motorola Hello UI,
Sony Xperia Android, ASUS ZenUI and ROG UI, Nubia MyOS and RedMagic OS,
Infinix XOS, Tecno HiOS, itel itel OS, privacy Android versions, and
Glow PXT Ultra with Duo OS features including Battery Pause, Glow
Photos, Android Glow, AirDrop, in screen Touch ID like the OnePlus Ace
6 Ultra, MagSafe 3, MagSafe Qi2 and two USB C ports tools.

The hub has a master toggle per Android version, a turn everything on
button, a turn everything off button, and a live count of features on.
It is wired into LauncherActivity as All Android Versions and declared
in AndroidManifest.xml.
