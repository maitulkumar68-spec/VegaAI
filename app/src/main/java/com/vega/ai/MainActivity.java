package com.vega.ai;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setBackgroundColor(Color.rgb(8, 12, 28));
        root.setFitsSystemWindows(true);

        TextView title = new TextView(this);
        title.setText("VEGA AI");
        title.setTextSize(40);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("Status: Ready");
        status.setTextSize(18);
        status.setTextColor(Color.WHITE);
        status.setGravity(Gravity.CENTER);

        Button hello = new Button(this);
        hello.setText("Hello Vega");
        hello.setOnClickListener(v ->
                status.setText("Namaste! Main VEGA hoon."));

        root.addView(title);
        root.addView(status);
        root.addView(hello);
        setContentView(root);
    }
}
