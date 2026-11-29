package com.cubevision.ai;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.media.MediaMetadataRetriever;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private static final int PICK_VIDEO = 41;
    private LinearLayout root, frames;
    private TextView status;
    private Uri videoUri;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(13,18,31));
        getWindow().setNavigationBarColor(Color.rgb(13,18,31));
        buildUi();
    }

    private TextView text(String s, int size, int color) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); t.setPadding(0, 8, 0, 8); return t;
    }
    private Button button(String s) {
        Button b = new Button(this); b.setText(s); b.setAllCaps(false); return b;
    }
    private void buildUi() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(24, 28, 24, 24); root.setBackgroundColor(Color.rgb(13,18,31));
        scroll.addView(root); setContentView(scroll);

        TextView title = text("CubeVision AI", 30, Color.WHITE);
        title.setGravity(Gravity.CENTER); root.addView(title);
        TextView sub = text("Your 3×3 cube, one step at a time.", 16, Color.LTGRAY);
        sub.setGravity(Gravity.CENTER); root.addView(sub);

        TextView how = text("HOW TO SCAN", 18, Color.rgb(115,190,255));
        how.setPadding(0, 28, 0, 4); root.addView(how);
        root.addView(text("1. Record a slow video showing each of the six faces clearly.\\n2. Keep the cube still while each face is visible.\\n3. Upload the video below.", 16, Color.WHITE));

        Button pick = button("Choose cube video");
        root.addView(pick);
        pick.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.setType("video/*"); i.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(i, "Select cube video"), PICK_VIDEO);
        });

        status = text("No video selected yet.", 14, Color.LTGRAY);
        root.addView(status);
        frames = new LinearLayout(this); frames.setOrientation(1); root.addView(frames);

        TextView note = text("IMPORTANT", 18, Color.rgb(255,190,90));
        note.setPadding(0, 24, 0, 4); root.addView(note);
        root.addView(text("This starter build can load your video and extract preview frames. Automatic sticker recognition and the solving engine are not implemented yet, so it will not pretend to solve an unreadable cube.", 14, Color.LTGRAY));

        Button reset = button("Clear selection");
        root.addView(reset);
        reset.setOnClickListener(v -> { videoUri = null; frames.removeAllViews(); status.setText("No video selected yet."); });
    }

    @Override protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_VIDEO && resultCode == RESULT_OK && data != null) {
            videoUri = data.getData();
            if (videoUri != null) previewFrames(videoUri);
        }
    }

    private void previewFrames(Uri uri) {
        frames.removeAllViews();
        status.setText("Reading video…");
        try {
            MediaMetadataRetriever retriever = new MediaMetadataRetriever();
            retriever.setDataSource(this, uri);
            String dur = retriever.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION);
            long ms = dur == null ? 0 : Long.parseLong(dur);
            if (ms <= 0) throw new Exception("Could not read video duration.");
            long[] times = {0, ms/5, 2*ms/5, 3*ms/5, 4*ms/5, Math.max(0, ms-300)};
            for (int n=0; n<times.length; n++) {
                Bitmap bmp = retriever.getFrameAtTime(times[n]*1000, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
                if (bmp != null) {
                    ImageView image = new ImageView(this);
                    image.setImageBitmap(bmp);
                    image.setAdjustViewBounds(true);
                    image.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, 440);
                    lp.topMargin = 12; frames.addView(image, lp);
                    TextView label = text("Preview frame " + (n+1), 13, Color.LTGRAY);
                    frames.addView(label);
                }
            }
            retriever.release();
            status.setText("Video loaded. Preview frames extracted. Next: capture all six faces clearly.");
        } catch (Exception e) {
            status.setText("Could not read this video. Try another MP4 video.");
        }
    }
}
