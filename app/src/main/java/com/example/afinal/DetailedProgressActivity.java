package com.example.afinal;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class DetailedProgressActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detailed_progress);

        Toolbar toolbar = findViewById(R.id.toolbarProgress);
        setSupportActionBar(toolbar);

        // زر الرجوع
        MaterialButton btnBack = findViewById(R.id.btnBackProgress);
        btnBack.setOnClickListener(v -> finish());
    }
}
