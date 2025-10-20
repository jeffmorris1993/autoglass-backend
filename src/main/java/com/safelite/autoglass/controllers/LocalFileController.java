package com.safelite.autoglass.controllers;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.nio.file.*;
import java.util.Objects;

@RestController
public class LocalFileController {

    @Value("${uploads.local.dir:/tmp/autoglass-uploads}")
    private String rootDir;

    private Path resolveSafe(String key) {
        Path root = Paths.get(rootDir).toAbsolutePath().normalize();
        Path file = root.resolve(key).normalize();
        if (!file.startsWith(root)) throw new RuntimeException("Invalid path");
        return file;
    }

    // PUT /uploads/{sessionId}/{purpose}/{filename}
    @PutMapping(
            value = "/uploads/{sessionId}/{purpose}/{filename}",
            consumes = MediaType.ALL_VALUE // accept any content-type (image/jpeg, image/png, etc.)
    )
    public void put(@PathVariable String sessionId,
                    @PathVariable String purpose,
                    @PathVariable String filename,
                    @RequestBody InputStream body) throws IOException {
        Path file = resolveSafe("uploads/%s/%s/%s".formatted(sessionId, purpose, filename));
        Files.createDirectories(file.getParent());
        try (OutputStream out = Files.newOutputStream(
                file, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            StreamUtils.copy(body, out);
        }
    }

    // GET to serve the file back (useful for later review / image analysis)
    @GetMapping(value = "/uploads/{sessionId}/{purpose}/{filename}")
    public void get(@PathVariable String sessionId,
                    @PathVariable String purpose,
                    @PathVariable String filename,
                    HttpServletResponse resp) throws IOException {
        Path file = resolveSafe("uploads/%s/%s/%s".formatted(sessionId, purpose, filename));
        if (!Files.exists(file)) { resp.setStatus(404); return; }
        resp.setHeader("Content-Type", guess(filename));
        try (InputStream in = Files.newInputStream(file)) {
            StreamUtils.copy(in, resp.getOutputStream());
        }
    }

    private String guess(String name) {
        String l = Objects.toString(name, "").toLowerCase();
        if (l.endsWith(".jpg") || l.endsWith(".jpeg")) return "image/jpeg";
        if (l.endsWith(".png")) return "image/png";
        if (l.endsWith(".webp")) return "image/webp";
        return "application/octet-stream";
    }
}
