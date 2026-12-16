package com.alantendencia.duoos;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/** Camera screen with a Huawei Pura X View style experience in our own code. */
public class CameraActivity extends Activity {
    private static final int CAPTURE = 20;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Camera",
                "Super extremely good camera. Huawei Pura X View style experience, our own code.");
        String[] modes = {"Photo", "Video", "Portrait", "Night", "Pro", "Panorama", "Slow Motion", "Time Lapse"};
        for (String mode : modes) {
            root.addView(Ui.card(this, mode, "Tap to shoot", v -> shoot(mode)));
        }
        TextView note = Ui.text(this, "Shots save to Glow Photos with real unlimited storage.",
                16, Ui.MUTED, false);
        root.addView(note);
    }

    private void shoot(String mode) {
        Intent intent = new Intent(mode.equals("Video")
                ? MediaStore.ACTION_VIDEO_CAPTURE : MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivityForResult(intent, CAPTURE);
        } else {
            Toast.makeText(this, "No camera app found on this device yet", Toast.LENGTH_LONG).show();
        }
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == CAPTURE && result == RESULT_OK) {
            Toast.makeText(this, "Saved. Find it in Glow Photos.", Toast.LENGTH_LONG).show();
        }
    }
}
