package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

/**
 * Glow OS Settings. One singular settings home for Glow PXT Ultra.
 * Every owner choice here saves on the device in Glow OS own code.
 */
public class SettingsActivity extends Activity {

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        build();
    }

    @Override protected void onResume() {
        super.onResume();
        build();
    }

    private void build() {
        LinearLayout root = Ui.screen(this, "Glow OS Settings",
                "Glow PXT Ultra. Android 18 based. Completely customizable with no limits.");

        section(root, "Display");
        info(root, "6.83 inch wide display. 16 to 9.5. Made to look wide like the Huawei Osta O1 Pro.");
        toggle(root, "set_display_always_on", "Always On Display", true);
        toggle(root, "set_display_adaptive", "Adaptive refresh rate", true);
        toggle(root, "set_display_eye_comfort", "Eye comfort display", false);
        toggle(root, "set_display_dark", "Dark mode everywhere", true);
        slider(root, "set_brightness", "Brightness", 80);
        choice(root, "set_refresh", "Refresh rate",
                new String[]{"60 Hz", "90 Hz", "120 Hz", "144 Hz", "Unlimited"});
        choice(root, "set_resolution", "Resolution",
                new String[]{"HD plus", "Full HD plus", "Quad HD plus", "Maximum"});

        section(root, "Battery Pause");
        info(root, "Battery level now: " + batteryLevel() + " percent. Pause the battery for as long as you want. The phone keeps working, the battery does not run out during the pause, and it can still charge while paused. It is like unlimited battery.");
        toggleKey(root, "batteryPaused", "Battery Pause", false);
        toggle(root, "set_battery_charge_while_paused", "Charge while battery is paused", true);
        toggle(root, "set_battery_show_paused", "Show Battery Paused on the home screen", true);
        root.addView(Ui.card(this, "Open Battery Pause", "Real battery level and pause control",
                v -> startActivity(new Intent(this, BatteryPauseActivity.class))));

        section(root, "In Screen Touch ID");
        info(root, "In screen Touch ID like the OnePlus Ace 6 Ultra, built into the Glow PXT Ultra display.");
        toggle(root, "set_touch_id", "In Screen Touch ID", true);
        toggle(root, "set_touch_id_unlock", "Touch ID unlocks Glow OS", true);
        toggle(root, "set_touch_id_apps", "Touch ID for apps", true);
        toggle(root, "set_touch_id_pay", "Touch ID for payments", false);
        toggle(root, "set_touch_id_always_ready", "Touch ID always ready on the lock screen", true);
        choice(root, "set_touch_id_animation", "Touch ID animation",
                new String[]{"Glow rings", "Lava triangle", "Light wave", "No animation"});

        section(root, "Face Unlock");
        toggle(root, "set_face_unlock", "Face Unlock", true);
        toggle(root, "set_face_unlock_apps", "Face Unlock for apps", true);
        toggle(root, "set_face_unlock_wake", "Wake Glow OS when you look at it", true);
        toggle(root, "set_face_unlock_eyes_open", "Eyes must be open", true);

        section(root, "Hand Gestures");
        info(root, "Every Xiaomi and Huawei hand gesture feature that works without touching the phone, in Glow OS own code.");
        toggle(root, "set_gestures", "Hand Gestures", true);
        toggle(root, "set_gesture_scroll", "Air scroll", true);
        toggle(root, "set_gesture_screenshot", "Air screenshot", true);
        toggle(root, "set_gesture_answer", "Air answer call", true);
        toggle(root, "set_gesture_mute", "Air mute call", true);
        toggle(root, "set_gesture_music", "Air music control", true);
        toggle(root, "set_gesture_camera", "Air camera shutter", true);
        toggle(root, "set_gesture_volume", "Air volume", false);

        section(root, "Android Glow");
        info(root, "Android Glow is the Glow OS desktop mode, like Samsung DeX, with windows and a taskbar.");
        toggle(root, "set_android_glow", "Android Glow desktop mode", true);
        toggle(root, "set_glow_auto", "Start Android Glow when a display connects", true);
        toggle(root, "set_glow_taskbar", "Show the Android Glow taskbar", true);
        choice(root, "set_glow_layout", "Android Glow layout",
                new String[]{"Windows and taskbar", "Full screen apps", "Split screen"});
        root.addView(Ui.card(this, "Open Android Glow", "Desktop mode with windows and a taskbar",
                v -> startActivity(new Intent(this, AndroidGlowActivity.class))));

        section(root, "Glow Photos");
        info(root, "Glow Photos is a Google Photos clone with real unlimited storage. Not a 15 GB limit. Every photo and video in one grid list.");
        toggle(root, "set_glow_photos_unlimited", "Glow Photos unlimited storage", true);
        toggle(root, "set_glow_photos_backup", "Back up every photo and video", true);
        toggle(root, "set_glow_photos_original", "Keep original quality forever", true);
        toggle(root, "set_glow_photos_grid", "Grid list for every photo and video", true);
        root.addView(Ui.card(this, "Open Glow Photos", "Real unlimited storage",
                v -> startActivity(new Intent(this, GlowPhotosActivity.class))));

        section(root, "Stores");
        info(root, "Google Play Store is in Glow OS, plus a way to install alternative stores. Pick whatever app you want.");
        toggle(root, "set_store_play", "Google Play Store", true);
        toggle(root, "set_store_alternative", "Alternative stores", true);
        toggle(root, "set_store_fdroid", "F Droid", false);
        toggle(root, "set_store_aurora", "Aurora Store", false);
        toggle(root, "set_store_appgallery", "AppGallery", false);
        toggle(root, "set_store_galaxy", "Galaxy Store", false);
        root.addView(Ui.card(this, "Open Stores", "Google Play Store and alternative store installs",
                v -> startActivity(new Intent(this, StoresActivity.class))));

        section(root, "AI Pick");
        info(root, "Pick whatever AI you want and customize it how you want. No AI is forced on you.");
        EditText ai = new EditText(this);
        ai.setHint("Your AI pick");
        ai.setText(Ui.prefs(this).getString("ai", ""));
        ai.setTextColor(Ui.TEXT);
        ai.setHintTextColor(Ui.MUTED);
        ai.setPadding(24, 32, 24, 32);
        root.addView(ai);
        root.addView(Ui.accentButton(this, "Save your AI pick", v -> {
            Ui.prefs(this).edit().putString("ai", ai.getText().toString().trim()).apply();
            Toast.makeText(this, "Your AI pick is saved", Toast.LENGTH_SHORT).show();
        }));
        toggle(root, "set_ai_everywhere", "Use your AI pick everywhere in Glow OS", true);
        toggle(root, "set_ai_voice", "Voice chat with your AI pick", false);

        section(root, "Customize Everything");
        info(root, "Completely customizable with no limits. Unlimited and infinite. You can do whatever you want in Glow OS.");
        toggle(root, "set_customize_no_limits", "Customize everything with no limits", true);
        toggle(root, "set_customize_icons", "Custom icons", true);
        toggle(root, "set_customize_wallpaper", "Custom wallpaper", true);
        toggle(root, "set_customize_fonts", "Custom fonts", false);
        toggle(root, "set_customize_animations", "Custom animations", true);
        root.addView(Ui.card(this, "Open Customize Everything", "Accent, wallpaper, your AI pick",
                v -> startActivity(new Intent(this, CustomizeActivity.class))));
        root.addView(Ui.card(this, "All Android Versions", "Every Android version from every brand in one singular OS",
                v -> startActivity(new Intent(this, FeatureHubActivity.class))));
        root.addView(Ui.card(this, "Control Center", "WiFi, Bluetooth, gestures, AirDrop",
                v -> startActivity(new Intent(this, ControlCenterActivity.class))));

        section(root, "About Glow OS");
        info(root, "Glow OS");
        info(root, "Android 18 base. Glow OS is Android, based on Android 18, for Glow PXT Ultra with the Snapdragon Elite X Ultra 3rd gen.");
        info(root, "All brands combined in one singular OS. Every single Android version from every single brand, including Oppo, OnePlus, Nothing by OnePlus, Huawei, Honor, Xiaomi, Osta by Huawei, Samsung, Google Pixel, TCL and the rest, with everything from ColorOS 17 and above, built in Glow OS own code.");
        info(root, "Out of Glow OS: FireOS, GrapheneOS, LG, HTC, HP and ZTE are out. They are not in Glow OS.");
        info(root, "Glow PXT Ultra: MagSafe 3, MagSafe Qi2, two USB C ports, in screen Touch ID like the OnePlus Ace 6 Ultra, face unlock, Battery Pause, Glow Photos with real unlimited storage, Android Glow, AirDrop, hand gestures, Google Play Store and alternative stores.");
        info(root, "This device reports Android " + Build.VERSION.RELEASE
                + " with SDK " + Build.VERSION.SDK_INT
                + ". Glow OS moves to the Android 18 platform as Google publishes it for app builds.");
        info(root, "Completely customizable with no limits. Unlimited and infinite.");
    }

    private int batteryLevel() {
        BatteryManager manager = (BatteryManager) getSystemService(BATTERY_SERVICE);
        if (manager == null) return 0;
        return manager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
    }

    private void section(LinearLayout root, String title) {
        TextView header = Ui.text(this, title, 26, Ui.TEXT, true);
        header.setPadding(0, 44, 0, 18);
        root.addView(header);
    }

    private void info(LinearLayout root, String value) {
        TextView text = Ui.text(this, value, 17, Ui.MUTED, false);
        text.setPadding(0, 0, 0, 20);
        root.addView(text);
    }

    private void toggle(LinearLayout root, String key, String title, boolean fallback) {
        toggleKey(root, key, title, fallback);
    }

    private void toggleKey(LinearLayout root, String key, String title, boolean fallback) {
        Switch sw = new Switch(this);
        sw.setText(title);
        sw.setTextSize(18);
        sw.setTextColor(Ui.TEXT);
        sw.setPadding(12, 22, 12, 22);
        sw.setChecked(Ui.prefs(this).getBoolean(key, fallback));
        sw.setOnCheckedChangeListener((button, checked) ->
                Ui.prefs(this).edit().putBoolean(key, checked).apply());
        root.addView(sw);
    }

    private void slider(LinearLayout root, String key, String title, int fallback) {
        TextView label = Ui.text(this, title, 18, Ui.TEXT, false);
        label.setPadding(0, 16, 0, 8);
        root.addView(label);
        SeekBar bar = new SeekBar(this);
        bar.setMax(100);
        bar.setProgress(Ui.prefs(this).getInt(key, fallback));
        bar.setPadding(12, 16, 12, 24);
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                Ui.prefs(SettingsActivity.this).edit().putInt(key, progress).apply();
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        root.addView(bar);
    }

    private void choice(LinearLayout root, String key, String title, String[] options) {
        String current = Ui.prefs(this).getString(key, options[0]);
        root.addView(Ui.card(this, title, current, v -> {
            String now = Ui.prefs(this).getString(key, options[0]);
            int index = 0;
            for (int i = 0; i < options.length; i++) {
                if (options[i].equals(now)) index = i;
            }
            String next = options[(index + 1) % options.length];
            Ui.prefs(this).edit().putString(key, next).apply();
            Toast.makeText(this, title + ": " + next, Toast.LENGTH_SHORT).show();
            build();
        }));
    }
}
