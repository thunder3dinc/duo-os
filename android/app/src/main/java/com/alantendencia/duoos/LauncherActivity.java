package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/** Glow OS home launcher for the Android 18 based Glow OS on Glow PXT Ultra. */
public class LauncherActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        build();
    }

    @Override protected void onResume() {
        super.onResume();
        build();
    }

    private void build() {
        String clock = new SimpleDateFormat("h:mm a", Locale.US).format(new Date());
        String ai = Ui.prefs(this).getString("ai", "Your AI pick");
        boolean paused = Ui.prefs(this).getBoolean("batteryPaused", false);
        LinearLayout root = Ui.screen(this, "Glow OS", clock + "  •  Android 18 based  •  " + ai
                + (paused ? "  •  Battery Paused" : ""));

        root.addView(Ui.card(this, "All Android Versions", "Oppo, OnePlus, Nothing, Huawei, Honor, Xiaomi, Osta, Samsung, Pixel, TCL and the rest in one singular OS",
                v -> startActivity(new Intent(this, FeatureHubActivity.class))));
        root.addView(Ui.card(this, "Glow OS Settings", "Display, Battery Pause, Touch ID, Face Unlock, gestures, Android Glow, Glow Photos, Stores, AI Pick, Customize Everything, About Glow OS",
                v -> startActivity(new Intent(this, SettingsActivity.class))));
        root.addView(Ui.card(this, "Control Center", "WiFi, Bluetooth, gestures, AirDrop",
                v -> startActivity(new Intent(this, ControlCenterActivity.class))));
        root.addView(Ui.card(this, "Android Glow", "Desktop mode",
                v -> startActivity(new Intent(this, AndroidGlowActivity.class))));
        root.addView(Ui.card(this, "Glow Photos", "Real unlimited storage",
                v -> startActivity(new Intent(this, GlowPhotosActivity.class))));
        root.addView(Ui.card(this, "Camera", "Huawei Pura X View style experience",
                v -> startActivity(new Intent(this, CameraActivity.class))));
        root.addView(Ui.card(this, "Stores", "Google Play Store and alternative stores",
                v -> startActivity(new Intent(this, StoresActivity.class))));
        root.addView(Ui.card(this, "Customize Everything", "Accent, wallpaper, your AI pick",
                v -> startActivity(new Intent(this, CustomizeActivity.class))));
        root.addView(Ui.card(this, "Battery Pause", paused ? "Battery is paused. Phone keeps working." : "Pause the battery. Phone keeps working.",
                v -> startActivity(new Intent(this, BatteryPauseActivity.class))));

        TextView header = Ui.text(this, "All apps", 24, Ui.TEXT, true);
        header.setPadding(0, 24, 0, 24);
        root.addView(header);

        Intent main = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);
        List<ResolveInfo> apps = getPackageManager().queryIntentActivities(main, PackageManager.MATCH_ALL);
        apps.sort((a, b) -> String.valueOf(a.loadLabel(getPackageManager()))
                .compareToIgnoreCase(String.valueOf(b.loadLabel(getPackageManager()))));
        for (ResolveInfo app : apps) {
            String pkg = app.activityInfo.packageName;
            if (pkg.equals(getPackageName())) continue;
            String label = String.valueOf(app.loadLabel(getPackageManager()));
            root.addView(Ui.card(this, label, pkg, v -> {
                Intent launch = getPackageManager().getLaunchIntentForPackage(pkg);
                if (launch != null) startActivity(launch);
            }));
        }
    }
}
