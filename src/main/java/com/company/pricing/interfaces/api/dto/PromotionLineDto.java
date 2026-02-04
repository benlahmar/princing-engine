package com.company.pricing.interfaces.api.dto;

import jakarta.validation.constraints.NotBlank;

public record PromotionLineDto(
    @NotBlank String promotionId,
    @NotBlank String name,
    @NotBlank String scope,
    MoneyDto discount
) {}
