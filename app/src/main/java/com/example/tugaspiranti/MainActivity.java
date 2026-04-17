package com.example.tugaspiranti;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. Inisialisasi ListView
        ListView listView = findViewById(R.id.listView);

        // 2. Data Profil Pengguna
        String[] titles = {
                "Nama", "NIM", "Jurusan", 
                "Kampus", "Mata Kuliah", "Alamat"
        };
        String[] descriptions = {
                "I Gede Aditya Wira Pranata", "230040097", "Teknologi Informasi",
                "ITB Stikom Bali", "Pemrograman Piranti Bergerak", "Jl. Ratna IV Gianyar, TegalTugu"
        };

        // 3. Custom Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, R.layout.item_list, R.id.item_text, titles) {
            @Override
            public android.view.View getView(int position, android.view.View convertView, android.view.ViewGroup parent) {
                android.view.View view = super.getView(position, convertView, parent);
                TextView subText = view.findViewById(R.id.item_subtext);
                subText.setText(descriptions[position]);
                return view;
            }
        };

        listView.setAdapter(adapter);

        // 4. OnItemClickListener
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String label = titles[position];
            String value = descriptions[position];
            Toast.makeText(MainActivity.this, label + ": " + value, Toast.LENGTH_SHORT).show();
        });
    }
}