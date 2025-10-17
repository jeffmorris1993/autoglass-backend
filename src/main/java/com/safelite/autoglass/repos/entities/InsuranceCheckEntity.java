package com.safelite.autoglass.repos.entities;

import com.safelite.autoglass.domain.CoverageType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "insurance_checks", indexes = {
        @Index(name = "ix_ins_checks_session_created", columnList = "sessionId,createdAt")
})
@Getter @Setter
public class InsuranceCheckEntity {
    @Id
    @Column(name = "check_id", length = 40)
    private String id;

    @Column(name = "session_id", length = 36, nullable = false)
    private String sessionId;

    @Column(length = 64)
    private String provider;

    @Column(length = 8)
    private String policyLast4;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 8)
    private CoverageType coverage;  // FULL | PARTIAL | NONE

    @Column(precision = 10, scale = 2)
    private BigDecimal coveredAmount;

    @Column(precision = 10, scale = 2)
    private BigDecimal customerOwed;

    @Column(name = "explanations_json", columnDefinition = "NVARCHAR(MAX)")
    private String explanationsJson;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;
}
