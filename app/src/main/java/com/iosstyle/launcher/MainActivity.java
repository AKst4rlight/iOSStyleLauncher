
package com.iosstyle.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {

    LinearLayout root;
    int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.TRANSPARENT);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 40, 20, 20);

        GradientDrawable bg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{0xFF8EC5FC, 0xFF536DFE, 0xFFB58BFF}
        );
        root.setBackground(bg);

        // Jam
        TextView clock = new TextView(this);
        clock.setText(new SimpleDateFormat("HH:mm",
                Locale.getDefault()).format(new Date()));
        clock.setTextSize(48);
        clock.setTextColor(white);
        clock.setTypeface(null, Typeface.BOLD);
        clock.setGravity(Gravity.CENTER);
        root.addView(clock);

        // Tanggal
        TextView date = new TextView(this);
        date.setText(new SimpleDateFormat("EEEE, dd MMMM",
                Locale.getDefault()).format(new Date()));
        date.setTextSize(16);
        date.setTextColor(white);
        date.setGravity(Gravity.CENTER);
        root.addView(date);

        // Ruang kosong
        View spacer = new View(this);
        root.addView(spacer, new LinearLayout.LayoutParams(
                1, 50));

        // Grid aplikasi
        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);
        grid.setAlignmentMode(GridLayout.ALIGN_BOUNDS);

        String[] names = {
            "Telepon", "Pesan", "Chrome", "Kamera",
            "Foto", "Musik", "Pengaturan", "Play Store",
            "Kalender", "Jam", "Kontak", "Files"
        };

        String[] emojis = {
            "📞", "💬", "🌐", "📷",
            "🖼️", "🎵", "⚙️", "▶️",
            "📅", "⏰", "👤", "📁"
        };

        for (int i = 0; i < names.length; i++) {
            final String name = names[i];
            final String emoji = emojis[i];

            LinearLayout item = new LinearLayout(this);
            item.setOrientation(LinearLayout.VERTICAL);
            item.setGravity(Gravity.CENTER);
            item.setPadding(4, 12, 4, 12);

            TextView icon = new TextView(this);
            icon.setText(emoji);
            icon.setTextSize(32);
            icon.setGravity(Gravity.CENTER);

            GradientDrawable iconBg = new GradientDrawable();
            iconBg.setColor(0xEEFFFFFF);
            iconBg.setCornerRadius(24);
            icon.setBackground(iconBg);

            icon.setPadding(12, 12, 12, 12);

            item.addView(icon, new LinearLayout.LayoutParams(
                    70, 70));

            TextView label = new TextView(this);
            label.setText(name);
            label.setTextColor(white);
            label.setTextSize(12);
            label.setGravity(Gravity.CENTER);
            label.setPadding(0, 6, 0, 0);

            item.addView(label);

            item.setOnClickListener(v -> openApp(name));

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(
                    GridLayout.UNDEFINED, 1f);
            grid.addView(item, params);
        }

        root.addView(grid);

        View space = new View(this);
        root.addView(space, new LinearLayout.LayoutParams(
                1, 0, 1));

        // Dock
        LinearLayout dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(8, 12, 8, 12);

        GradientDrawable dockBg = new GradientDrawable();
        dockBg.setColor(0x55FFFFFF);
        dockBg.setCornerRadius(40);
        dock.setBackground(dockBg);

        String[] dockNames = {
            "Telepon", "Pesan", "Chrome", "Kamera"
        };

        String[] dockIcons = {
            "📞", "💬", "🌐", "📷"
        };

        for (int i = 0; i < dockNames.length; i++) {
            final String name = dockNames[i];

            LinearLayout cell = new LinearLayout(this);
            cell.setGravity(Gravity.CENTER);
            cell.setOrientation(LinearLayout.VERTICAL);

            TextView icon = new TextView(this);
            icon.setText(dockIcons[i]);
            icon.setTextSize(28);
            icon.setGravity(Gravity.CENTER);

            GradientDrawable iconBg = new GradientDrawable();
            iconBg.setColor(Color.WHITE);
            iconBg.setCornerRadius(24);
            icon.setBackground(iconBg);
            icon.setPadding(10, 10, 10, 10);

            cell.addView(icon, new LinearLayout.LayoutParams(
                    64, 64));

            cell.setOnClickListener(v -> openApp(name));

            LinearLayout.LayoutParams cellParams =
                    new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);

            dock.addView(cell, cellParams);
        }

        root.addView(dock);

        setContentView(root);
    }

    private void openApp(String name) {
        Intent intent = null;

        try {
            switch (name) {
                case "Telepon":
                    intent = new Intent(Intent.ACTION_DIAL);
                    break;

                case "Pesan":
                    intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory("android.intent.category.APP_MESSAGING");
                    break;

                case "Chrome":
                    intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(android.net.Uri.parse("https://www.google.com"));
                    break;

                case "Kamera":
                    intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    break;

                case "Foto":
                    intent = new Intent(Intent.ACTION_VIEW);
                    intent.setType("image/*");
                    break;

                case "Musik":
                    intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory("android.intent.category.APP_MUSIC");
                    break;

                case "Pengaturan":
                    intent = new Intent(android.provider.Settings.ACTION_SETTINGS);
                    break;

                case "Play Store":
                    intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(android.net.Uri.parse(
                            "https://play.google.com/store"));
                    break;

                case "Kalender":
                    intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory("android.intent.category.APP_CALENDAR");
                    break;

                case "Jam":
                    intent = new Intent(Intent.ACTION_MAIN);
                    intent.addCategory("android.intent.category.APP_CLOCK");
                    break;

                case "Kontak":
                    intent = new Intent(Intent.ACTION_VIEW);
                    intent.setData(android.net.Uri.parse("content://contacts"));
                    break;

                case "Files":
                    intent = new Intent(Intent.ACTION_GET_CONTENT);
                    intent.setType("*/*");
                    break;
            }

            if (intent != null) {
                startActivity(intent);
            }

        } catch (Exception e) {
            Toast.makeText(this,
                    "Aplikasi tidak dapat dibuka",
                    Toast.LENGTH_SHORT).show();
        }
    }
}
