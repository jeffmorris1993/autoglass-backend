package com.safelite.autoglass.dto;

import com.safelite.autoglass.dto.CommonDTO.PricingSnapshot;
import com.safelite.autoglass.dto.CommonDTO.Technician;
import com.safelite.autoglass.dto.CommonDTO.TimeWindow;
import java.time.Instant;
import java.util.List;

public final class CheckoutDTO {
    private CheckoutDTO() {}

    public record HoldSlotRequest(String sessionId, String offerId) {}
    public record HoldSlotResponse(String holdId, Instant expiresAt, PricingSnapshot summary) {}

    public record OrderReviewRequest(String sessionId, String offerId) {}
    public record OrderReviewResponse(PricingSnapshot summary) {}

    // paymentStatus: "succeeded" | "failed" | "deferred"
    public record OrderConfirmRequest(String sessionId, String holdId, String paymentStatus, String paymentIntentId) {}
    public record OrderConfirmResponse(String orderId, Technician technician, TimeWindow window, List<String> notifications) {}
}
