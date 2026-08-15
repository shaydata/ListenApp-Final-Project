package com.example.listenapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class AddAudioActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_audio);

        EditText titleInput = findViewById(R.id.titleInput);
        EditText categoryInput = findViewById(R.id.categoryInput);
        Button saveButton = findViewById(R.id.saveButton);

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        saveButton.setOnClickListener(v -> {

            String title = titleInput.getText().toString();
            String category = categoryInput.getText().toString();

            Map<String, Object> audio = new HashMap<>();
            audio.put("title", title);
            audio.put("category", category);

            db.collection("audioClips")
                    .add(audio)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(this, "Audio saved", Toast.LENGTH_SHORT).show();
                        finish();
                    });
        });
    }
}