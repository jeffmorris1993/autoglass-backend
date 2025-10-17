package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.SessionState;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "sessions", indexes = {
        @Index(name = "ix_sessions_user_ref_created", columnList = "userRef, createdAt")
})
@Getter @Setter
public class SessionEntity {
    @Id
    @Column(name = "session_id", length = 36)
    private String id;

    @Column(length = 128)
    private String userRef;

    @Column(length = 64)
    private String timezone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private SessionState currentState;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
