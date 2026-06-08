package com.example.pretest;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNama, etHarga, etBudget;
    TextView tvJumlah;

    int jumlah = 0;
    int total = 0;
    String listJajan = "";
    int budget = 0;
    boolean budgetTerlampaui = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNama = findViewById(R.id.etNama);
        etHarga = findViewById(R.id.etHarga);
        etBudget = findViewById(R.id.etBudget);
        tvJumlah = findViewById(R.id.tvJumlah);

        Button btnTambah = findViewById(R.id.btnTambah);
        Button btnRiwayat = findViewById(R.id.btnRiwayat);
        Button btnReset = findViewById(R.id.btnReset);

        btnTambah.setOnClickListener(v -> {
            String nama = etNama.getText().toString();
            String hargaStr = etHarga.getText().toString();
            String budgetStr = etBudget.getText().toString();

            if (nama.isEmpty() || hargaStr.isEmpty()) {
                Toast.makeText(this, "Isi nama dan harga dulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            int harga = Integer.parseInt(hargaStr);

            if (!budgetStr.isEmpty()) {
                budget = Integer.parseInt(budgetStr);
            }

            jumlah++;
            total += harga;

            listJajan += jumlah + ". 🍔 " + nama + " (Rp " + harga + ")\n";

            tvJumlah.setText("Jumlah Jajan: " + jumlah);
            tvJumlah.setTextColor(jumlah > 10 ? Color.RED : Color.BLACK);

            if (budget > 0 && total >= budget * 0.8 && total <= budget && !budgetTerlampaui) {
                Toast.makeText(this, "⚠️ Total jajan hampir melebihi budget!", Toast.LENGTH_SHORT).show();
            }

            if (budget > 0 && total > budget && !budgetTerlampaui) {
                Toast.makeText(this, "❌ Budget terlampaui!", Toast.LENGTH_SHORT).show();
                budgetTerlampaui = true;
            }

            etNama.setText("");
            etHarga.setText("");
            etNama.requestFocus();

            Toast.makeText(this,
                    "Jajan " + nama + " senilai Rp " + harga + " ditambahkan",
                    Toast.LENGTH_SHORT).show();
        });

        btnRiwayat.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, HistoryActivity.class);
            i.putExtra("total", total);
            i.putExtra("list", listJajan);
            i.putExtra("budgetTerlampaui", budgetTerlampaui);
            i.putExtra("budget", budget);
            startActivity(i);
        });

        btnReset.setOnClickListener(v -> {
            jumlah = 0;
            total = 0;
            listJajan = "";
            budgetTerlampaui = false;

            tvJumlah.setText("Jumlah Jajan: 0");
            tvJumlah.setTextColor(Color.BLACK);

            Toast.makeText(this, "Data jajan sudah direset", Toast.LENGTH_SHORT).show();
        });
    }
}