package com.company.pricing.interfaces.api.dto;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public record BasketRequestDto(
    @Size(max = 64) String requestId,
    @NotBlank @Size(max = 30) String channel,
    @NotBlank @Size(max = 3) String currency,
    @Size(max = 40) String promoCode,
    @NotEmpty @Valid List<BasketItemDto> items
) {}
