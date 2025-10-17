package com.safelite.autoglass.dto;

import com.safelite.autoglass.dto.CommonDTO.*;
import java.math.BigDecimal;
import java.util.List;

public final class QuotesDTO {
    private QuotesDTO() {}

    public record ListRequest(
            String sessionId, String zip, Vehicle vehicle,
            String glassPosition, String damageType, Integer damageLengthInches
    ) {}
    public record Offer(
            String offerId, String serviceType, TimeWindow window, Shop shop,
            BigDecimal priceSubtotal, List<LineItem> lineItems, String currency, Double distanceMiles
    ) {}
    public record ListResponse(List<Offer> offers) {}
}
