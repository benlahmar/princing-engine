package com.company.pricing.interfaces.api.dto;

public record TraceStepDto(
    int step,
    String stage,
    String message,
    MoneyDto beforeTotal,
    MoneyDto afterTotal,
    String promotionId
) {}
