package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;

public class ControlCenterActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Control Center", "Completely customizable. No limits.");
        String[] toggles = {"WiFi", "Bluetooth", "Airplane Mode", "Flashlight",
                "Do Not Disturb", "Android Glow", "Hand Gestures", "AirDrop"};
        for (String name : toggles) {
            Switch sw = new Switch(this);
            sw.setText(name);
            sw.setTextSize(20);
            sw.setTextColor(Ui.TEXT);
            sw.setPadding(24, 28, 24, 28);
            sw.setChecked(Ui.prefs(this).getBoolean("cc_" + name, false));
            sw.setOnCheckedChangeListener((button, checked) ->
                    Ui.prefs(this).edit().putBoolean("cc_" + name, checked).apply());
            root.addView(sw);
        }
        root.addView(slider("Brightness", "brightness"));
        root.addView(slider("Volume", "volume"));
        root.addView(Ui.card(this, "Open WiFi settings", null,
                v -> startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS))));
        root.addView(Ui.card(this, "Open Bluetooth settings", null,
                v -> startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS))));
    }

    private LinearLayout slider(String label, String key) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(0, 24, 0, 8);
        TextView t = Ui.text(this, label, 18, Ui.MUTED, false);
        SeekBar bar = new SeekBar(this);
        bar.setMax(100);
        bar.setProgress(Ui.prefs(this).getInt(key, 70));
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean user) {
                Ui.prefs(ControlCenterActivity.this).edit().putInt(key, p).apply();
            }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        box.addView(t);
        box.addView(bar);
        return box;
    }
}
