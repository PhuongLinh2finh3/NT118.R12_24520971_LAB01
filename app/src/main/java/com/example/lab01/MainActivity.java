package com.example.lab01;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(32, 80, 32, 32);

        TextView tvInfo = new TextView(this);
        tvInfo.setText("SV: Trần Thị Phương Linh - MSSV: 24520971\nMôn: NT118.R12 - Lab 01");
        tvInfo.setTextSize(16f);
        tvInfo.setTypeface(null, Typeface.BOLD);
        tvInfo.setPadding(0, 0, 0, 32);
        root.addView(tvInfo);

        addMenuButton(root, "Bài 1a: LinearLayout bằng Java", JavaLayoutActivity.class);
        addMenuButton(root, "Bài 1b: LinearLayout XML", ColorLayoutActivity.class);
        addMenuButton(root, "Bài 2: RelativeLayout", RelativeDemoActivity.class);
        addMenuButton(root, "Bài 3: ConstraintLayout", ConstraintDemoActivity.class);

        setContentView(root);
    }

    private void addMenuButton(LinearLayout root, String title, Class<?> targetActivity) {
        Button btn = new Button(this);
        btn.setText(title);
        root.addView(btn);
        btn.setOnClickListener(v -> startActivity(new Intent(this, targetActivity)));
    }
}