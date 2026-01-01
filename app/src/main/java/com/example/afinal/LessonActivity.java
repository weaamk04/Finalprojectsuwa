package com.example.afinal;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class LessonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson);

        int lessonNumber = getIntent().getIntExtra("lessonNumber", 1);

        Toolbar toolbar = findViewById(R.id.toolbarLesson);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Lesson " + lessonNumber);
        }

        TextView txtWelcome = findViewById(R.id.txtWelcomeLesson);
        txtWelcome.setText("Welcome to Lesson " + lessonNumber + "!");

        MaterialButton btnComplete = findViewById(R.id.btnCompleteLesson);
        btnComplete.setOnClickListener(v -> finish()); // نفس Navigator.pop
    }
}
