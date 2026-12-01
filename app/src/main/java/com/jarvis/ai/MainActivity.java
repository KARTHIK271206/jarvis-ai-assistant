package com.jarvis.ai;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int BACKGROUND = Color.rgb(5, 12, 27);
    private static final int CYAN = Color.rgb(55, 220, 255);
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(24), dp(48), dp(24), dp(24));
        root.setBackgroundColor(BACKGROUND);

        TextView eyebrow = text("PERSONAL AI SYSTEM", 12, CYAN, Typeface.BOLD);
        eyebrow.setLetterSpacing(0.18f);
        root.addView(eyebrow);

        TextView title = text("J.A.R.V.I.S.", 34, Color.WHITE, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        titleParams.topMargin = dp(18);
        root.addView(title, titleParams);

        TextView subtitle = text("JUST A RATHER VERY INTELLIGENT SYSTEM", 10,
                Color.LTGRAY, Typeface.NORMAL);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);

        TextView orb = text("◉", 92, CYAN, Typeface.NORMAL);
        orb.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams orbParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(190));
        orbParams.topMargin = dp(28);
        root.addView(orb, orbParams);

        status = text("SYSTEM ONLINE  •  STARTER MODE", 12, CYAN, Typeface.BOLD);
        status.setGravity(Gravity.CENTER);
        root.addView(status);

        TextView note = text("Your JARVIS interface is ready. AI connectivity and voice features will be added in upcoming milestones.",
                14, Color.rgb(190, 205, 220), Typeface.NORMAL);
        note.setGravity(Gravity.CENTER);
        note.setLineSpacing(dp(5), 1f);
        LinearLayout.LayoutParams noteParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        noteParams.topMargin = dp(22);
        root.addView(note, noteParams);

        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("Type a message (UI preview only)");
        input.setHintTextColor(Color.GRAY);
        input.setTextColor(Color.WHITE);
        input.setPadding(dp(16), dp(12), dp(16), dp(12));
        input.setBackground(panelBackground());
        LinearLayout.LayoutParams inputParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        inputParams.topMargin = dp(32);
        root.addView(input, inputParams);

        Button send = new Button(this);
        send.setText("INITIALIZE");
        send.setTextColor(BACKGROUND);
        send.setAllCaps(false);
        send.setBackground(tintBackground());
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(52));
        buttonParams.topMargin = dp(14);
        root.addView(send, buttonParams);
        send.setOnClickListener(v -> status.setText("STARTER MODE • AI ENGINE NOT CONNECTED"));

        setContentView(root);
    }

    private TextView text(String value, int size, int color, int style) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, style);
        return view;
    }

    private GradientDrawable panelBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.rgb(13, 27, 48));
        drawable.setCornerRadius(dp(14));
        drawable.setStroke(dp(1), Color.rgb(35, 100, 130));
        return drawable;
    }

    private GradientDrawable tintBackground() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(CYAN);
        drawable.setCornerRadius(dp(14));
        return drawable;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
