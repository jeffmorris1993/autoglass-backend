package com.safelite.autoglass.repos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "offers", indexes = {
        @Index(name = "ix_offers_session", columnList = "sessionId")
})
@Getter @Setter
public class OfferEntity {
    @Id
    @Column(name = "offer_id", length = 40)
    private String id;

    @Column(name = "session_id", length = 36, nullable = false)
    private String sessionId;

    @Column(name = "snapshot_json", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String snapshotJson; // immutable: items, subtotal, currency, window, shop, distance

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
