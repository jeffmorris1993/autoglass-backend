package com.safelite.autoglass.dto;

import com.safelite.autoglass.dto.CommonDTO.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public final class AcpDTO {
    private AcpDTO() {}
    public record CreateCheckoutRequest(String sessionId, String offerId) {}
    public record AcpLineItem(String label, BigDecimal amount) {}
    public record CreateCheckoutResponse(String checkoutId, String holdId, String currency,
                                         BigDecimal amountDue, List<AcpLineItem> items,
                                         Instant expiresAt, String status) {}
    public record ConfirmRequest(String paymentMethod, String testOutcome) {}
    public record ConfirmResponse(String checkoutId, String paymentIntentId, String status,
                                  String orderId, Technician technician, TimeWindow window) {}
    public record StatusResponse(String checkoutId, String status, String paymentStatus, String orderId) {}
}
