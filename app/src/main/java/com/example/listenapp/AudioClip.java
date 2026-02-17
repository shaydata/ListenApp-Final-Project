package com.example.listenapp;

public class AudioClip {

    private String title;
    private String category;

    public AudioClip(String title, String category) {
        this.title = title;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }
}


