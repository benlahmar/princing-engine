package com.company.pricing.interfaces.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record BasketItemDto(
    @NotBlank @Size(max = 64) String lineId,
    @NotBlank @Size(max = 64) String productId,
    @NotNull @Positive Integer quantity,
    @Size(max = 64) String categoryId
) {}
