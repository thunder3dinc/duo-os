package com.alantendencia.duoos;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Shared Glow OS look and saved owner choices. */
public final class Ui {
    public static final int BG = Color.parseColor("#0B0F1A");
    public static final int CARD = Color.parseColor("#182136");
    public static final int TEXT = Color.WHITE;
    public static final int MUTED = Color.parseColor("#A9B4CC");

    private Ui() {}

    public static SharedPreferences prefs(Activity a) {
        return a.getSharedPreferences("duoos", Activity.MODE_PRIVATE);
    }

    public static int accent(Activity a) {
        return prefs(a).getInt("accent", Color.parseColor("#FF6A00"));
    }

    public static LinearLayout screen(Activity a, String title, String subtitle) {
        ScrollView scroll = new ScrollView(a);
        scroll.setBackgroundColor(BG);
        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(48, 64, 48, 64);
        scroll.addView(root);
        a.setContentView(scroll);
        TextView t = text(a, title, 34, TEXT, true);
        root.addView(t);
        if (subtitle != null) {
            TextView s = text(a, subtitle, 17, MUTED, false);
            s.setPadding(0, 8, 0, 36);
            root.addView(s);
        }
        return root;
    }

    public static TextView text(Activity a, String value, float size, int color, boolean bold) {
        TextView v = new TextView(a);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT_BOLD);
        return v;
    }

    public static Button card(Activity a, String title, String detail, View.OnClickListener click) {
        Button b = new Button(a);
        b.setText(detail == null ? title : title + "\n" + detail);
        b.setTextSize(18);
        b.setTextColor(TEXT);
        b.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        b.setAllCaps(false);
        b.setBackgroundColor(CARD);
        b.setPadding(36, 30, 36, 30);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, 24);
        b.setLayoutParams(lp);
        if (click != null) b.setOnClickListener(click);
        return b;
    }

    public static Button accentButton(Activity a, String title, View.OnClickListener click) {
        Button b = card(a, title, null, click);
        b.setBackgroundColor(accent(a));
        b.setGravity(Gravity.CENTER);
        return b;
    }
}
