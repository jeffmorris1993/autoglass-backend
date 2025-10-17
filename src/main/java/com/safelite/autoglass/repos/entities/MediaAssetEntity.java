package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.MediaPurpose;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "media_assets", indexes = {
        @Index(name = "ix_media_session_purpose", columnList = "sessionId,purpose")
})
@Getter @Setter
public class MediaAssetEntity {
    @Id
    @Column(name = "asset_id", length = 40)
    private String id;

    @Column(name = "session_id", length = 36, nullable = false)
    private String sessionId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private MediaPurpose purpose; // DAMAGE | INSURANCE

    @Column(name = "s3_key", length = 512, nullable = false)
    private String s3Key;

    @Column(name = "content_type", length = 128)
    private String contentType;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
