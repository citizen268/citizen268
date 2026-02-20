package com.example.musicplayer.controller;

import com.example.musicplayer.model.Track;
import com.example.musicplayer.service.TrackService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/audio")
public class PlayerController {

    private final TrackService trackService;

    @Autowired
    public PlayerController(TrackService trackService) {
        this.trackService = trackService;
    }

    @GetMapping("/tracks")
    public ResponseEntity<List<Track>> getAllTracks() {
        List<Track> tracks = (List<Track>) trackService.findAll();
        return ResponseEntity.ok(tracks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Track> getTrack(@PathVariable Long id) {
        Optional<Track> trackOpt = Optional.ofNullable(trackService.findById(id));
        if (trackOpt.isPresent()) {
            return ResponseEntity.ok(trackOpt.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping ( "/" )
    public String home() {
        return "<html><body><h1>Добро пожаловать!</h1></body></html>";
    }

    @Controller
    public class FaviconController {
        @GetMapping("/favicon.ico")
        public void favicon(HttpServletResponse resp) {
            resp.setStatus(HttpServletResponse.SC_NO_CONTENT); // 204
        }
    }
}