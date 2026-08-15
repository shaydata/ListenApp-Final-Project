package com.example.listenapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<AudioClip> audioList;
    private AudioAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button addAudioButton = findViewById(R.id.addAudioButton);
        Button profileButton = findViewById(R.id.profileButton);

        addAudioButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddAudioActivity.class);
            startActivity(intent);
        });

        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);
        });

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        audioList = new ArrayList<>();
        adapter = new AudioAdapter(this, audioList);
        recyclerView.setAdapter(adapter);

        loadAudioFromFirestore();
    }

    private void loadAudioFromFirestore() {

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        db.collection("audioClips")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    audioList.clear();

                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {
                        String title = document.getString("title");
                        String category = document.getString("category");

                        audioList.add(new AudioClip(title, category));
                    }

                    adapter.notifyDataSetChanged();
                });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (adapter != null) {
            loadAudioFromFirestore();
        }
    }
}