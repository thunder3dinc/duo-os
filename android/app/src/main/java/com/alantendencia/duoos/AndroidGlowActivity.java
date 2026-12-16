package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Android Glow desktop mode screen. */
public class AndroidGlowActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Android Glow",
                "Desktop mode for Glow PXT Ultra. Windows, taskbar, keyboard and mouse ready.");
        String[] windows = {"Glow Photos", "Camera", "Stores", "Customize Everything"};
        Class<?>[] targets = {GlowPhotosActivity.class, CameraActivity.class,
                StoresActivity.class, CustomizeActivity.class};
        for (int i = 0; i < windows.length; i++) {
            final Class<?> target = targets[i];
            root.addView(Ui.card(this, "Window: " + windows[i], "Tap to open",
                    v -> startActivity(new Intent(this, target))));
        }
        TextView taskbar = Ui.text(this, "Taskbar  •  Glow OS  •  Android Glow  •  Battery Pause", 16, Ui.MUTED, false);
        taskbar.setPadding(0, 24, 0, 24);
        root.addView(taskbar);
        root.addView(Ui.accentButton(this, "Open display settings",
                v -> startActivity(new Intent(Settings.ACTION_DISPLAY_SETTINGS))));
    }
}
