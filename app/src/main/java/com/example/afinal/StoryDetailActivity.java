package com.example.afinal;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class StoryDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_story_detail);

        String userName = getIntent().getStringExtra("userName");
        int userImage = getIntent().getIntExtra("userImage", 0);

        if (getSupportActionBar() != null && userName != null) {
            getSupportActionBar().setTitle(userName);
        }

        ImageView imgStory = findViewById(R.id.imgStory);
        if (userImage != 0) {
            imgStory.setImageResource(userImage);
        }
    }
}
