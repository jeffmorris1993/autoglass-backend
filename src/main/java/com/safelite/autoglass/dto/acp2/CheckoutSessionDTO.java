package com.safelite.autoglass.dto.acp2;

import java.time.Instant;
import java.util.List;

public final class CheckoutSessionDTO {
    private CheckoutSessionDTO() {}

    public record CreateRequest(String session_id, String offer_id) {}

    public record Buyer(String first_name, String last_name, String email, String phone_number) {}

    public record PaymentProvider(String provider, List<String> supported_payment_methods) {}

    public record LineItem(String id, String label, Integer quantity, Long base_amount, Long discount, Long subtotal, Long tax, Long total) {}

    public record FulfillmentOption(String type, String id, String title, String subtitle, Long subtotal, Long tax, Long total, String location_name, String address) {}

    public record Total(String type, String display_text, Long amount) {}

    public record CheckoutSession(
            String id,
            String status,
            String currency,
            Buyer buyer,
            PaymentProvider payment_provider,
            List<LineItem> line_items,
            List<FulfillmentOption> fulfillment_options,
            String fulfillment_option_id,
            List<Total> totals,
            List<String> messages,
            List<String> links,
            Instant expires_at
    ) {}

    public record ConfirmRequest(String payment_intent_id, String provider) {}

    public record ConfirmResponse(String id, String status) {}
}
