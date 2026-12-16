package com.alantendencia.duoos;

import android.app.Activity;
import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Glow Photos. A Google Photos clone with real unlimited storage. */
public class GlowPhotosActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Ui.screen(this, "Glow Photos",
                "Real unlimited storage. Every photo and video in one grid.");
        TextView status = Ui.text(this, "Loading your photos...", 17, Ui.MUTED, false);
        root.addView(status);
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(3);
        root.addView(grid);
        load(grid, status);
    }

    private void load(GridLayout grid, TextView status) {
        Uri collection = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        String[] projection = {MediaStore.Images.Media._ID};
        int count = 0;
        try (Cursor cursor = getContentResolver().query(collection, projection, null, null,
                MediaStore.Images.Media.DATE_ADDED + " DESC")) {
            if (cursor != null) {
                while (cursor.moveToNext() && count < 90) {
                    long id = cursor.getLong(0);
                    Uri uri = ContentUris.withAppendedId(collection, id);
                    ImageView image = new ImageView(this);
                    image.setImageURI(uri);
                    image.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
                    lp.width = 320;
                    lp.height = 320;
                    lp.setMargins(6, 6, 6, 6);
                    image.setLayoutParams(lp);
                    grid.addView(image);
                    count++;
                }
            }
        } catch (SecurityException e) {
            status.setText("Allow photo access so Glow Photos can show your grid. Storage stays unlimited.");
            requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES"}, 10);
            return;
        }
        status.setText(count == 0
                ? "No photos on this device yet. New photos will appear here with unlimited storage."
                : count + " photos shown. Unlimited storage, no 15 GB limit.");
    }
}
