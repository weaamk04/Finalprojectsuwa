package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class ProgressActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        Toolbar toolbar = findViewById(R.id.toolbarProgressMain);
        setSupportActionBar(toolbar);

        MaterialButton btnDetails = findViewById(R.id.btnDetailedProgress);
        btnDetails.setOnClickListener(v ->
                startActivity(new Intent(this, DetailedProgressActivity.class))
        );
    }
}
