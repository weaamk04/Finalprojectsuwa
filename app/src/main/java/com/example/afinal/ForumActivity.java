package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class ForumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forum);

        Toolbar toolbar = findViewById(R.id.toolbarForum);
        setSupportActionBar(toolbar);

        MaterialButton btnVisitForum = findViewById(R.id.btnVisitForum);
        btnVisitForum.setOnClickListener(v ->
                startActivity(new Intent(this, VisitForumActivity.class))
        );
    }
}
