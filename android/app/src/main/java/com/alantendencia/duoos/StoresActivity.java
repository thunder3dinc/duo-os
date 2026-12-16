package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

/** Google Play Store plus alternative store installs. */
public class StoresActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Stores",
                "Google Play Store built in. Install alternative stores whenever you want.");
        root.addView(Ui.accentButton(this, "Open Google Play Store", v -> openPackage("com.android.vending")));
        String[][] stores = {
                {"F-Droid", "https://f-droid.org"},
                {"Aurora Store", "https://auroraoss.com"},
                {"APKPure", "https://apkpure.com"},
                {"Amazon Appstore", "https://www.amazon.com/gp/mas/get/android"},
                {"Galaxy Store", "https://galaxystore.samsung.com"},
                {"AppGallery", "https://appgallery.huawei.com"},
        };
        for (String[] store : stores) {
            root.addView(Ui.card(this, store[0], "Install this alternative store",
                    v -> startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(store[1])))));
        }
    }

    private void openPackage(String pkg) {
        Intent launch = getPackageManager().getLaunchIntentForPackage(pkg);
        if (launch != null) {
            startActivity(launch);
        } else {
            startActivity(new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store")));
            Toast.makeText(this, "Play Store app not found, opened the web store", Toast.LENGTH_LONG).show();
        }
    }
}
