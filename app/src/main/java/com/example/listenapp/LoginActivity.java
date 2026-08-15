package com.example.listenapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button googleButton = findViewById(R.id.googleSignInButton);
        Button addAudioButton = findViewById(R.id.addAudioButtonLogin);
        Button profileButton = findViewById(R.id.profileButtonLogin);

        googleButton.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
        });

        addAudioButton.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, AddAudioActivity.class);
            startActivity(intent);
        });

        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }
}