package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        Button btnStartCourse = findViewById(R.id.btnStartCourse);

        btnStartCourse.setOnClickListener(v -> {
            startActivity(new Intent(this, CourseContentActivity.class));
        });
    }
}

