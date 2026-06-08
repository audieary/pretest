package com.example.pretest;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        LinearLayout rootLayout = findViewById(R.id.rootLayout);
        TextView tvTotal = findViewById(R.id.tvTotal);
        TextView tvList = findViewById(R.id.tvListJajan);
        TextView tvTabungan = findViewById(R.id.tvTabungan);
        Button btnBack = findViewById(R.id.btnBack);

        int total = getIntent().getIntExtra("total", 0);
        int budget = getIntent().getIntExtra("budget", 0);
        String list = getIntent().getStringExtra("list");
        boolean budgetTerlampaui =
                getIntent().getBooleanExtra("budgetTerlampaui", false);

        tvTotal.setText("Total Jajan: Rp " + total);
        tvTotal.setTextColor(budgetTerlampaui ? Color.RED : Color.BLACK);

        if (budgetTerlampaui) {
            TextView tvAlert = new TextView(this);
            tvAlert.setText("⚠️ Budget Harian Terlampaui 💥");
            tvAlert.setTextColor(Color.WHITE);
            tvAlert.setTextSize(16f);
            tvAlert.setPadding(16, 16, 16, 16);
            tvAlert.setBackgroundColor(Color.parseColor("#D32F2F"));
            rootLayout.addView(tvAlert, 2);
        }

        if (budget > 0) {
            int sisa = budget - total;
            if (sisa > 0) {
                tvTabungan.setText("💰 Tabungan Hari Ini: Rp " + sisa);
                tvTabungan.setTextColor(Color.parseColor("#2E7D32"));
            } else {
                tvTabungan.setText("❌ Tidak ada tabungan hari ini");
                tvTabungan.setTextColor(Color.RED);
            }
        } else {
            tvTabungan.setText("Budget belum diatur");
            tvTabungan.setTextColor(Color.GRAY);
        }

        tvList.setText((list == null || list.isEmpty())
                ? "Belum ada jajan"
                : list);

        btnBack.setOnClickListener(v -> finish());
    }
}