package com.safelite.autoglass.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public final class CommonDTO {
    private CommonDTO() {}

    public record Vehicle(Integer year, String make, String model) {}
    public record TimeWindow(Instant start, Instant end) {}
    public record LineItem(String code, BigDecimal amount) {}
    public record Shop(String name, String address, Double distanceMiles) {}
    public record Technician(String name, String phone) {}
    public record PricingSnapshot(BigDecimal subtotal, BigDecimal covered, BigDecimal customerOwed,
                                  List<LineItem> items) {}
}