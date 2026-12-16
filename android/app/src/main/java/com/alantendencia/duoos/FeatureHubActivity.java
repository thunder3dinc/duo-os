package com.alantendencia.duoos;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

/**
 * Duo OS Feature Hub.
 *
 * One singular OS combining the signature ideas of every company Android
 * version, rebuilt in Duo OS own code. Every feature is a toggle and the
 * owner choice saves on the device. Nothing here copies another company
 * code or artwork. Names are used only to tell the owner which company
 * Android version each feature family comes from.
 */
public class FeatureHubActivity extends Activity {

    private static final String[][] SECTIONS = {
        {"Oppo ColorOS 17 and above",
            "Fluid Cloud live activities",
            "Smart Sidebar floating tools",
            "AI Eraser photo cleanup",
            "AI Speak screen reading",
            "Screen Translate everywhere",
            "O Relax calming sounds",
            "Aqua Dynamics notifications",
            "AI Mind Space memory",
            "Touch to Share with other phones",
            "BeaconLink calls without signal"},
        {"OnePlus OxygenOS",
            "Shelf quick widgets page",
            "Zen Mode focus timer",
            "Alert Slider sound profiles",
            "Plus Key custom shortcut",
            "Open Canvas multitasking",
            "Aqua Dynamics live alerts",
            "AI Mind Space memory",
            "In screen Touch ID unlock",
            "Fast charging animation and controls",
            "Gaming tools overlay"},
        {"Nothing by OnePlus Nothing OS",
            "Glyph Interface light patterns",
            "Essential Space saved memories",
            "Essential Key quick capture",
            "Dot Matrix widgets",
            "Nothing style monochrome icons",
            "Glyph progress for timers and rides",
            "Essential Search across the phone",
            "Flip to Glyph silent mode"},
        {"Huawei EMUI and HarmonyOS style",
            "Celia voice assistant",
            "Super Device device panel",
            "MeeTime calls",
            "AI Touch smart recognition",
            "Smart Multi Window floating apps",
            "Air gestures without touching",
            "App Multiplier two accounts",
            "Huawei Share file sending",
            "Pura X View style camera",
            "Wide screen multitasking"},
        {"Honor MagicOS",
            "Magic Portal drag and drop AI",
            "Magic Capsule live activities",
            "Magic Ring device sharing",
            "Honor AI Agent",
            "AI Defocus eye comfort display",
            "Parallel Space private space",
            "Magic Text photo text copy",
            "Knuckle gestures screenshots",
            "Turbo GPU gaming boost"},
        {"Xiaomi HyperOS",
            "Dynamic Island style live alerts",
            "Xiaomi hand gestures",
            "AI Writing and AI Speech",
            "Interconnectivity device sharing",
            "Second Space private profile",
            "Floating windows for every app",
            "Video Toolbox overlay",
            "Always on display themes",
            "Mi Share file sending",
            "Gesture shortcuts everywhere"},
        {"Osta by Huawei",
            "Wide display home screen",
            "Wide screen split apps",
            "Osta style camera modes",
            "Osta style control center",
            "Osta style widgets",
            "Osta style hand gestures"},
        {"Samsung One UI",
            "Now Bar live activities",
            "Now Brief daily summary",
            "Android Glow desktop mode like DeX",
            "Edge Panels quick tools",
            "Good Lock deep customization",
            "AI Select smart capture",
            "Circle to Search",
            "Modes and Routines automation",
            "Secure Folder private space",
            "S Pen style air actions"},
        {"Google Pixel Android",
            "At a Glance home widget",
            "Call Screen spam protection",
            "Hold for Me",
            "Magic Editor photo editing",
            "Best Take group photos",
            "Recorder live transcription",
            "Now Playing song recognition",
            "Circle to Search",
            "Live Translate",
            "Adaptive Battery and Charging"},
        {"TCL NXTPAPER",
            "NXTPAPER paper display mode",
            "Eye comfort reading mode",
            "NXTPAPER Key quick switch",
            "Paper style color modes",
            "Reading and writing tools",
            "Low blue light protection"},
        {"vivo OriginOS and Funtouch OS",
            "Atomic Widgets",
            "Origin Island live alerts",
            "AI Photo Enhance",
            "Smart Motion gestures",
            "Jovi voice assistant style tools"},
        {"realme UI",
            "Mini Capsule live alerts",
            "Smart Sidebar",
            "AI Smart Loop drag actions",
            "Gaming Space overlay",
            "File Dock sharing"},
        {"Motorola Hello UI",
            "Moto Actions chop and twist gestures",
            "Ready For desktop mode",
            "Moto Secure privacy tools",
            "Family Space kids mode",
            "Peek Display notifications"},
        {"Sony Xperia Android",
            "Photo Pro camera controls",
            "Video Pro recording tools",
            "Game Enhancer overlay",
            "Side Sense quick tools",
            "Creator mode display colors"},
        {"ASUS ZenUI and ROG UI",
            "Armoury Crate gaming hub",
            "AirTriggers gaming buttons",
            "Twin Apps dual accounts",
            "OptiFlex memory boost",
            "Smart Key shortcuts"},
        {"Nubia MyOS and RedMagic OS",
            "Shoulder trigger gaming controls",
            "Game Space overlay",
            "AI Magic photo tools",
            "Always on display art",
            "Performance mode controls"},
        {"Infinix XOS",
            "Dynamic Bar live alerts",
            "Folax voice assistant style tools",
            "Smart Panel quick tools",
            "AI Wallpaper generator",
            "Peek Proof privacy screen"},
        {"Tecno HiOS",
            "Dynamic Port live alerts",
            "Ella voice assistant style tools",
            "Smart Panel quick tools",
            "AI Eraser photo cleanup",
            "Peek Proof privacy screen"},
        {"itel itel OS",
            "Dynamic Bar live alerts",
            "Smart Panel quick tools",
            "Kids Mode",
            "Power saving modes"},
        {"Privacy Android versions",
            "Graphene style app permission scopes",
            "e OS style tracker blocking",
            "Calyx style verified boot tools",
            "Fairphone style repairability tools",
            "Lineage style full customization"},
        {"Glow PXT Ultra and Duo OS",
            "Battery Pause unlimited battery",
            "Glow Photos real unlimited storage",
            "Android Glow desktop mode",
            "AirDrop sending and receiving",
            "In screen Touch ID like OnePlus Ace 6 Ultra",
            "Face unlock",
            "MagSafe 3 and MagSafe Qi2 charging",
            "Two USB C ports tools",
            "Pick whatever app you want",
            "Pick whatever AI you want",
            "Customize everything with no limits"},
    };

    private TextView countView;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        build();
    }

    private void build() {
        LinearLayout root = Ui.screen(this, "All Android Versions",
                "Every company Android version combined in one singular Duo OS. "
                        + "Turn on whatever you want. Choices save on this device.");

        countView = Ui.text(this, countText(), 19, Ui.TEXT, true);
        countView.setPadding(0, 0, 0, 28);
        root.addView(countView);

        root.addView(Ui.accentButton(this, "Turn everything on", v -> {
            setAll(true);
            build();
        }));
        root.addView(Ui.card(this, "Turn everything off", "Your saved choices clear", v -> {
            setAll(false);
            build();
        }));

        for (String[] section : SECTIONS) {
            TextView header = Ui.text(this, section[0], 26, Ui.TEXT, true);
            header.setPadding(0, 40, 0, 8);
            root.addView(header);

            Switch master = new Switch(this);
            master.setText("All " + section[0] + " features");
            master.setTextSize(19);
            master.setTextColor(Ui.MUTED);
            master.setPadding(24, 20, 24, 20);
            master.setChecked(sectionAllOn(section));
            master.setOnCheckedChangeListener((button, checked) -> {
                for (int i = 1; i < section.length; i++) {
                    save(section[0], section[i], checked);
                }
                build();
            });
            root.addView(master);

            for (int i = 1; i < section.length; i++) {
                String feature = section[i];
                Switch sw = new Switch(this);
                sw.setText(feature);
                sw.setTextSize(20);
                sw.setTextColor(Ui.TEXT);
                sw.setPadding(24, 24, 24, 24);
                sw.setChecked(isOn(section[0], feature));
                sw.setOnCheckedChangeListener((button, checked) -> {
                    save(section[0], feature, checked);
                    countView.setText(countText());
                });
                root.addView(sw);
            }
        }
    }

    private String key(String section, String feature) {
        return "hub_" + (section + "_" + feature).replaceAll("[^A-Za-z0-9]+", "_");
    }

    private boolean isOn(String section, String feature) {
        return Ui.prefs(this).getBoolean(key(section, feature), false);
    }

    private void save(String section, String feature, boolean on) {
        Ui.prefs(this).edit().putBoolean(key(section, feature), on).apply();
    }

    private boolean sectionAllOn(String[] section) {
        for (int i = 1; i < section.length; i++) {
            if (!isOn(section[0], section[i])) return false;
        }
        return true;
    }

    private void setAll(boolean on) {
        for (String[] section : SECTIONS) {
            for (int i = 1; i < section.length; i++) {
                save(section[0], section[i], on);
            }
        }
    }

    private String countText() {
        int on = 0;
        int total = 0;
        for (String[] section : SECTIONS) {
            for (int i = 1; i < section.length; i++) {
                total++;
                if (isOn(section[0], section[i])) on++;
            }
        }
        return on + " of " + total + " features on across "
                + SECTIONS.length + " Android versions in one singular Duo OS";
    }
}
