package com.example.afinal;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private MaterialButton btnNext;
    private TextView btnSkip;

    private boolean isLastPage = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPagerOnboarding);
        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);

        String[] titles = {
                "Welcome to Brainy World",
                "Explore Programming Languages",
                "Join a Global Developer Community"
        };

        String[] descs = {
                "Your journey into coding starts here! Learn, grow, and build amazing apps!",
                "Start learning the most popular languages like Python, Java, and Dart. Master the skills of the future!",
                "Connect, share, and grow with thousands of developers around the world. Let’s code together!"
        };

        OnboardingAdapter adapter = new OnboardingAdapter(titles, descs);
        viewPager.setAdapter(adapter);

        TabLayout dots = findViewById(R.id.dotsTabLayout);
        new TabLayoutMediator(dots, viewPager, (tab, position) -> {}).attach();

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                isLastPage = (position == titles.length - 1);
                btnNext.setText(isLastPage ? "Get Started" : "Next");
            }
        });

        btnSkip.setOnClickListener(v -> viewPager.setCurrentItem(titles.length - 1, true));

        btnNext.setOnClickListener(v -> {
            if (isLastPage) {
                SharedPreferences pref = getSharedPreferences("app_prefs", MODE_PRIVATE);
                pref.edit().putBoolean("seen_onboarding", true).apply();

                startActivity(new Intent(OnboardingActivity.this, LoginActivity.class));
                finish();
            } else {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1, true);
            }
        });
    }
}

