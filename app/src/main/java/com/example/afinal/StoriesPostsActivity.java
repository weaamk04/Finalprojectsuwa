package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class StoriesPostsActivity extends AppCompatActivity implements PostsAdapter.OnStoryClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stories_posts);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        toolbar.setOnMenuItemClickListener(this::onMenuItemClick);

        RecyclerView rvPosts = findViewById(R.id.rvPosts);
        rvPosts.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<PostModel> posts = new ArrayList<>();
        posts.add(new PostModel("Ahmed", R.drawable.ahmed, R.drawable.post3));
        posts.add(new PostModel("Sarah", R.drawable.sara, R.drawable.post3));
        posts.add(new PostModel("Alaa", R.drawable.hala, R.drawable.post3));
        posts.add(new PostModel("Mariam", R.drawable.mariam, R.drawable.post3));
        posts.add(new PostModel("Renad", R.drawable.ahmed, R.drawable.post3));
        posts.add(new PostModel("Wiam", R.drawable.ali, R.drawable.post3));

        rvPosts.setAdapter(new PostsAdapter(posts, this));

        FloatingActionButton fabAddStory = findViewById(R.id.fabAddStory);
        FloatingActionButton fabAddPost = findViewById(R.id.fabAddPost);

        fabAddStory.setOnClickListener(v -> startActivity(new Intent(this, AddStoryActivity.class)));
        fabAddPost.setOnClickListener(v -> startActivity(new Intent(this, AddPostActivity.class)));
    }

    @Override
    public void onStoryClick(String userName, int userImage) {
        Intent i = new Intent(this, StoryDetailActivity.class);
        i.putExtra("userName", userName);
        i.putExtra("userImage", userImage);
        startActivity(i);
    }

    private boolean onMenuItemClick(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_chat) {
            startActivity(new Intent(this, ChatActivity.class));
            return true;
        } else if (id == R.id.action_notifications) {
            startActivity(new Intent(this, NotificationsActivity.class));
            return true;
        }
        return false;
    }
}
