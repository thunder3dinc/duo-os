package com.alantendencia.duoos;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

/** Customize Everything. The owner picks the app, the AI and the look. */
public class CustomizeActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Customize Everything",
                "Completely customizable with no limits. Unlimited and infinite.");
        String[][] accents = {
                {"Lava Orange", "#FF6A00"}, {"Glow Blue", "#2D9CDB"},
                {"Glow Green", "#27AE60"}, {"Glow Purple", "#9B51E0"}, {"Glow Pink", "#EB5757"},
        };
        for (String[] accent : accents) {
            root.addView(Ui.card(this, accent[0], "Use as accent color", v -> {
                Ui.prefs(this).edit().putInt("accent", Color.parseColor(accent[1])).apply();
                Toast.makeText(this, accent[0] + " saved", Toast.LENGTH_SHORT).show();
            }));
        }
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
    }
}
