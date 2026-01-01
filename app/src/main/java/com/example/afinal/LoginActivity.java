package com.example.afinal;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        MaterialButton btnSignup = findViewById(R.id.btnGoSignup);
        MaterialButton btnLogin = findViewById(R.id.btnLogin);

        btnSignup.setOnClickListener(v ->
                startActivity(new Intent(this, SignupActivity.class))
        );

        btnLogin.setOnClickListener(v -> {
            // مثل pushReplacement: نفتح Home ونقفل Login
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        });
    }
}
