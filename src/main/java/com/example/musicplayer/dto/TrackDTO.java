package com.example.musicplayer.dto;

public class TrackDTO {
    private long id;
    private String title;
    private String artist;
    private String audioPath;

    public TrackDTO(long id, String title, String artist, String audioPath) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.audioPath = audioPath;
    }
}
