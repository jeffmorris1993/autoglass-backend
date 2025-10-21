package com.safelite.autoglass.services.mock;

import com.safelite.autoglass.dto.UploadsDTO.PresignUploadRequest;
import com.safelite.autoglass.dto.UploadsDTO.PresignUploadResponse;
import com.safelite.autoglass.services.UploadsService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.UUID;

@Service
@Profile({"mock","local","prod"}) // loads by default (spring.profiles.active=mock)
public class UploadsServiceLocal implements UploadsService {

    @Value("${uploads.local.dir:/tmp/autoglass-uploads}")
    String dir;

    @Value("${uploads.local.baseUrl:http://localhost:8080}")
    String base;

    @Override
    public PresignUploadResponse presign(PresignUploadRequest req) {
        String key = "uploads/%s/%s/%s.jpg".formatted(
                URLEncoder.encode(req.sessionId(), StandardCharsets.UTF_8),
                URLEncoder.encode(req.purpose(), StandardCharsets.UTF_8).toLowerCase(),
                UUID.randomUUID()
        );
        // This URL is handled by LocalFileController below (PUT/GET)
        String url = base + "/" + key;
        return new PresignUploadResponse(url, Instant.now().plusSeconds(15 * 60));
    }
}
