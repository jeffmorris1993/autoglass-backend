package com.safelite.autoglass.dto;

import java.time.Instant;

public final class UploadsDTO {
    private UploadsDTO() {}

    public record PresignUploadRequest(String sessionId, String purpose) {}
    public record PresignUploadResponse(String url, Instant expiresAt) {}
}
