package com.example.musicplayer.service;

import com.example.musicplayer.model.Track;
import com.example.musicplayer.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrackService {

    private final TrackRepository trackRepository;

    @Autowired
    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    public Iterable<Track> findAll() {
        return trackRepository.findAll();
    }

    public Track save(Track track) {
        return trackRepository.save(track);
    }

    public Track findById(Long id) {
        return trackRepository.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        trackRepository.deleteById(id);
    }
}
