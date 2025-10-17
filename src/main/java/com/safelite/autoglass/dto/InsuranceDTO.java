package com.safelite.autoglass.dto;

import java.math.BigDecimal;
import java.util.List;

public final class InsuranceDTO {
    private InsuranceDTO() {}

    public record CheckRequest(String sessionId, String provider, String policyNumber, String insuranceCardUrl) {}
    public record CheckResponse(String coverage, BigDecimal coveredAmount, BigDecimal customerOwed, List<String> explanations) {}
}
