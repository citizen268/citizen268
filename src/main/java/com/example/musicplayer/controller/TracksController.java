package com.example.musicplayer.controller;

import com.example.musicplayer.dto.TrackDTO;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
public class TracksController {

    private final JdbcTemplate jdbcTemplate;

    public TracksController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/api/tracks")
    public List<TrackDTO> getAllTracks() {
        String sql = "SELECT id, title, artist, audio_path FROM tracks";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            long id = rs.getLong("id");
            String title = rs.getString("title");
            String artist = rs.getString("artist");
            String audioPath = rs.getString("audio_path");
            String path = null;
            if (audioPath != null && !audioPath.isBlank()) {
                String encoded = URLEncoder.encode(audioPath, StandardCharsets.UTF_8);
                path = "/media/" + encoded;
            }
            return new TrackDTO(id, title, artist, path);
        });
    }
}