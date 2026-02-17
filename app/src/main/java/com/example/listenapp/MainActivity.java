package com.example.listenapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArrayList<AudioClip> audioList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        audioList = new ArrayList<>();

        audioList.add(new AudioClip("Morning Motivation", "Motivation"));
        audioList.add(new AudioClip("Focus Boost", "Productivity"));
        audioList.add(new AudioClip("Relaxing Waves", "Relax"));
        audioList.add(new AudioClip("Deep Work", "Study"));

        AudioAdapter adapter = new AudioAdapter(this, audioList);
        recyclerView.setAdapter(adapter);
    }
}
