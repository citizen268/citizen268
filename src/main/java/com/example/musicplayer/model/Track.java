package com.example.musicplayer.model;

import jakarta.persistence.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@Entity
@Table(name = "tracks")
public class Track {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String artist;

    // Новый целочисленный путь аудиозаписи
    @Column(nullable = false)
    private String audioPath;

    // Безаргументный конструктор
    public Track() {}

    // Конструктор с аргументами
    public Track(Long id, String title, String artist, int audioPath) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.audioPath = String.valueOf(audioPath);
    }

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getArtist() { return artist; }
    public void setArtist(String artist) { this.artist = artist; }

    public String getAudioPath() { return audioPath; }
    public void setAudioPath(int path) { this.audioPath = String.valueOf(path); }

    public Optional<ResponseEntity<Object>> map(Object o) {
        return null;
    }
}