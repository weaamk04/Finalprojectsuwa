package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class VisitForumActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_visit_forum);

        ArrayList<String> topics = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            topics.add("Discussion Topic #" + i);
        }

        ListView listTopics = findViewById(R.id.listTopics);
        listTopics.setAdapter(new ForumTopicAdapter(this, topics));

        listTopics.setOnItemClickListener((parent, view, position, id) -> {
            String title = topics.get(position);
            String content = "Here is the content for topic #" + (position + 1);

            Intent i = new Intent(this, DiscussionDetailActivity.class);
            i.putExtra("discussionTitle", title);
            i.putExtra("discussionContent", content);
            startActivity(i);
        });
    }
}
