package com.example.musicplayer.storage;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.UUID;

@Component
public class FileStorageService {
    private final Path root;

    public FileStorageService(org.springframework.core.env.Environment env) {
        String dir = env.getProperty("app.upload.dir", "uploads");
        this.root = Paths.get(dir).toAbsolutePath().normalize();
        try {
            Files.createDirectories(root);
        } catch (IOException e) {
            throw new RuntimeException("Could not create upload dir", e);
        }
    }

    public String store(byte[] bytes, String originalFilename) throws IOException {
        String clean = StringUtils.cleanPath(originalFilename == null ? "" : originalFilename);
        String ext = "";
        int i = clean.lastIndexOf('.');
        if (i >= 0) ext = clean.substring(i);
        String filename = UUID.randomUUID().toString() + ext;
        Path target = root.resolve(filename);
        Files.write(target, bytes, StandardOpenOption.CREATE_NEW);
        return filename;
    }

    public Path resolve(String filename) {
        return root.resolve(filename).normalize();
    }
}