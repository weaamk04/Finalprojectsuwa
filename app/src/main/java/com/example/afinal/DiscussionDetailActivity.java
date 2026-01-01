package com.example.afinal;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

public class DiscussionDetailActivity extends AppCompatActivity {

    private LinearLayout commentsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_discussion_detail);

        String title = getIntent().getStringExtra("discussionTitle");
        String content = getIntent().getStringExtra("discussionContent");

        Toolbar toolbar = findViewById(R.id.toolbarDiscussion);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(title != null ? title : "Discussion");
        }

        TextView txtContent = findViewById(R.id.txtDiscussionContent);
        txtContent.setText(content != null ? content : "");

        commentsContainer = findViewById(R.id.commentsContainer);

        // تعليقات افتراضية
        addComment("This is a great topic!");
        addComment("I totally agree with you.");
        addComment("Can you elaborate more on this point?");

        EditText edtComment = findViewById(R.id.edtComment);
        MaterialButton btnPost = findViewById(R.id.btnPostComment);

        btnPost.setOnClickListener(v -> {
            String newComment = edtComment.getText().toString().trim();
            if (!newComment.isEmpty()) {
                addComment(newComment);
                edtComment.setText("");
            }
        });
    }

    private void addComment(String text) {
        TextView tv = new TextView(this);
        tv.setText("• " + text);
        tv.setTextSize(16);
        tv.setPadding(0, 8, 0, 8);
        commentsContainer.addView(tv);
    }
}