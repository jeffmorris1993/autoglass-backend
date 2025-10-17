package com.safelite.autoglass.repos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "events", indexes = {
        @Index(name = "ix_events_subject_created", columnList = "subjectId,createdAt")
})
@Getter @Setter
public class EventLogEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 64, nullable = false)
    private String type;        // e.g., QUOTES_SHOWN, INSURANCE_CHECKED, WEBHOOK_RECEIVED

    @Column(name = "subject_id", length = 64, nullable = false)
    private String subjectId;   // session/offer/hold/order/payment id

    @Column(name = "payload_json", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String payloadJson;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
