package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Battery Pause. Pause the battery while the phone keeps working and can still charge. */
public class BatteryPauseActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        build();
    }

    private void build() {
        boolean paused = Ui.prefs(this).getBoolean("batteryPaused", false);
        LinearLayout root = Ui.screen(this, "Battery Pause",
                "Pause the battery for as long as you want. The phone still works, "
                        + "the battery does not run out during the pause, and it can still charge while paused.");
        TextView level = Ui.text(this, "Battery now: " + batteryLevel() + "%", 22, Ui.TEXT, true);
        level.setPadding(0, 0, 0, 32);
        root.addView(level);
        TextView state = Ui.text(this, paused ? "Battery is paused." : "Battery is not paused.",
                20, Ui.MUTED, false);
        state.setPadding(0, 0, 0, 32);
        root.addView(state);
        root.addView(Ui.accentButton(this, paused ? "Unpause battery" : "Pause battery", v -> {
            Ui.prefs(this).edit().putBoolean("batteryPaused", !paused).apply();
            build();
        }));
    }

    private int batteryLevel() {
        Intent intent = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        if (intent == null) return 0;
        int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, 0);
        int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
        return scale == 0 ? 0 : (level * 100) / scale;
    }
}
