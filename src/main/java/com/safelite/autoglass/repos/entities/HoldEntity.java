package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.HoldStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "holds", indexes = {
        @Index(name = "ix_holds_session_status", columnList = "sessionId,status"),
        @Index(name = "ix_holds_expires", columnList = "expiresAt")
})
@Getter @Setter
public class HoldEntity {
    @Id
    @Column(name = "hold_id", length = 40)
    private String id;

    @Column(name = "session_id", length = 36, nullable = false)
    private String sessionId;

    @Column(name = "offer_id", length = 40, nullable = false)
    private String offerId;

    @Column(name = "expires_at", nullable = false)
    private OffsetDateTime expiresAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private HoldStatus status; // ACTIVE | EXPIRED | CONFIRMED | CANCELED

    @Column(name = "summary_json", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String summaryJson; // final pricing snapshot at hold time
}
