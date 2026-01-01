package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bind(R.id.btnAbout, AboutUsActivity.class);
        bind(R.id.btnStoriesPosts, StoriesPostsActivity.class);
        bind(R.id.btnAddStory, AddStoryActivity.class);
        bind(R.id.btnAddPost, AddPostActivity.class);

        bind(R.id.btnChats, ChatsListActivity.class);

        bind(R.id.btnCourse, CourseContentActivity.class);
        bind(R.id.btnCourseDetails, CourseDetailsActivity.class);

        bind(R.id.btnProgress, ProgressActivity.class);
        bind(R.id.btnDetailedProgress, DetailedProgressActivity.class);

        bind(R.id.btnQuizList, QuizListActivity.class);

        bind(R.id.btnNotifications, NotificationsActivity.class);

        bind(R.id.btnForum, ForumActivity.class);
        bind(R.id.btnVisitForum, VisitForumActivity.class);
    }

    private void bind(int btnId, Class<?> activity) {
        View v = findViewById(btnId);
        if (v != null) {
            v.setOnClickListener(view -> startActivity(new Intent(this, activity)));
        }
    }
}
