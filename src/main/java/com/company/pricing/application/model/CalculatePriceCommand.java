package com.company.pricing.application.model;

public record CalculatePriceCommand(
    String requestId,
    String channel,
    String currency,
    String promoCode
) {}
