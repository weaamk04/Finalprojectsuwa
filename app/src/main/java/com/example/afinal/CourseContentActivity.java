package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class CourseContentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_content);

        Toolbar toolbar = findViewById(R.id.toolbarCourse);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        MaterialButton btnLesson1 = findViewById(R.id.btnLesson1);
        MaterialButton btnLesson2 = findViewById(R.id.btnLesson2);
        MaterialButton btnLesson3 = findViewById(R.id.btnLesson3);

        btnLesson1.setOnClickListener(v -> openLesson(1));
        btnLesson2.setOnClickListener(v -> openLesson(2));
        btnLesson3.setOnClickListener(v -> openLesson(3));
    }

    private void openLesson(int lessonNumber) {
        Intent i = new Intent(this, LessonActivity.class);
        i.putExtra("lessonNumber", lessonNumber);
        startActivity(i);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}