package com.safelite.autoglass.repos.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "intakes")
@Getter @Setter
public class IntakeEntity {
    @Id
    @Column(name = "session_id", length = 36)
    private String sessionId;

    @Column(length = 16)
    private String zip;

    @Column(columnDefinition = "NVARCHAR(MAX)")
    private String vehicleJson;           // { year, make, model }

    @Column(length = 8)
    private String glassPosition;         // "front" | "rear"

    @Column(length = 16)
    private String damageType;            // "chip" | "crack" | "unknown"

    private Integer damageLength;         // inches

    @Column(length = 1024)
    private String imageUrl;              // S3 (optional)
}
