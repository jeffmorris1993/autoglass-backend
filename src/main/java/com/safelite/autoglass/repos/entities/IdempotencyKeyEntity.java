package com.safelite.autoglass.repos.entities;

import jakarta.persistence.*;
import lombok.Getter; import lombok.Setter;
import java.time.OffsetDateTime;

@Entity @Table(name="idempotency_keys", uniqueConstraints = {
        @UniqueConstraint(name="uc_idem_route_key", columnNames={"route","keyHash"})
}, indexes = { @Index(name="ix_idem_expires", columnList="expiresAt") })
@Getter @Setter
public class IdempotencyKeyEntity {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(length=120, nullable=false) private String route;
    @Column(length=128, nullable=false) private String keyHash;
    @Column(name="response_hash", length=128) private String responseHash;
    @Column(name="created_at", nullable=false) private OffsetDateTime createdAt;
    @Column(name="expires_at", nullable=false) private OffsetDateTime expiresAt;
}
