package com.safelite.autoglass.dto;

import com.safelite.autoglass.dto.CommonDTO.Vehicle;
import java.util.Map;

public final class IntakeDTO {
    private IntakeDTO() {}

    public record CreateRequest(String preferredLocale) {}
    public record UpdateRequest(
            String zip,
            Vehicle vehicle,
            String glassPosition,
            String damageType,
            Integer damageLengthInches,
            String imageUrl
    ) {}
    public record CreateResponse(String sessionId, Map<String,String> missingFields, String presignedUrl) {}
}
