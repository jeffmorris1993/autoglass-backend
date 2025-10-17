package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "orders", indexes = {
        @Index(name = "ix_orders_status_window", columnList = "status,windowStart")
})
@Getter @Setter
public class OrderEntity {
    @Id
    @Column(name = "order_id", length = 40)
    private String id;

    @Column(name = "session_id", length = 36, nullable = false)
    private String sessionId;

    @Column(name = "hold_id", length = 40, nullable = false)
    private String holdId;

    @Column(name = "final_price", precision = 10, scale = 2, nullable = false)
    private BigDecimal finalPrice;

    @Column(name = "window_start", nullable = false)
    private OffsetDateTime windowStart;

    @Column(name = "window_end", nullable = false)
    private OffsetDateTime windowEnd;

    @Column(name = "tech_json", columnDefinition = "NVARCHAR(MAX)")
    private String techJson; // { name, phone }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private OrderStatus status; // BOOKED | IN_PROGRESS | DONE | CANCELED

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
