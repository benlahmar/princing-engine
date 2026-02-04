package com.company.pricing.domain.model;

public record TraceStep(
    int step,
    String stage,
    String message,
    Money beforeTotal,
    Money afterTotal,
    String promotionId
) {}
