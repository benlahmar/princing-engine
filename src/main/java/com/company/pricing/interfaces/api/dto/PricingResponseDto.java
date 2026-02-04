package com.company.pricing.interfaces.api.dto;

import java.util.List;

public record PricingResponseDto(
    String quoteId,
    String requestId,
    MoneyDto baseTotal,
    MoneyDto discountTotal,
    MoneyDto finalTotal,
    List<PromotionLineDto> appliedPromotions,
    List<PromotionLineDto> rejectedPromotions,
    List<TraceStepDto> trace
) {}
