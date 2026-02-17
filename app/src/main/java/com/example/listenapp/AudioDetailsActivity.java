package com.example.listenapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AudioDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_audio_details);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        TextView tvTitle = findViewById(R.id.tvTitleDetails);
        TextView tvCategory = findViewById(R.id.tvCategoryDetails);

        String title = getIntent().getStringExtra("title");
        String category = getIntent().getStringExtra("category");

        tvTitle.setText(title);
        tvCategory.setText(category);
    }
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
