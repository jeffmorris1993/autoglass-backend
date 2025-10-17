package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.PaymentStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "payments", indexes = {
        @Index(name = "ix_payments_status_updated", columnList = "status,updatedAt"),
        @Index(name = "ix_payments_order", columnList = "orderId")
})
@Getter @Setter
public class PaymentEntity {
    @Id
    @Column(name = "payment_intent_id", length = 64)
    private String id;

    @Column(name = "order_id", length = 40)
    private String orderId; // nullable until order is created/linked

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(length = 8, nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 24)
    private PaymentStatus status; // requires_action | succeeded | failed | canceled

    @Column(name = "acp_payload_json", columnDefinition = "NVARCHAR(MAX)")
    private String acpPayloadJson;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
