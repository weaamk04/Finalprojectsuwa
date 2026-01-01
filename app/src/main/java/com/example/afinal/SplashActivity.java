package com.example.afinal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences pref = getSharedPreferences("app_prefs", MODE_PRIVATE);

            boolean seenOnboarding = pref.getBoolean("seen_onboarding", false);
            boolean isLoggedIn = pref.getBoolean("is_logged_in", false);

            Intent intent;
            if (!seenOnboarding) {
                intent = new Intent(this, OnboardingActivity.class);
            } else if (!isLoggedIn) {
                intent = new Intent(this, LoginActivity.class);
            } else {
                intent = new Intent(this, HomeActivity.class);
            }

            startActivity(intent);
            finish();
        }, 1500);
    }
}
