package com.example.afinal;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NotificationsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        Toolbar toolbar = findViewById(R.id.toolbarNotifications);
        setSupportActionBar(toolbar);

        RecyclerView rvNotifications = findViewById(R.id.rvNotifications);
        rvNotifications.setLayoutManager(new LinearLayoutManager(this));

        ArrayList<String> notifications = new ArrayList<>();
        notifications.add("Ahmed commented on your post.");
        notifications.add("Sarah liked your story.");
        notifications.add("Mariam sent you a message.");
        notifications.add("Renad started following you.");
        notifications.add("Wiam liked your post.");

        NotificationsAdapter adapter = new NotificationsAdapter(notifications);
        rvNotifications.setAdapter(adapter);
    }
}
