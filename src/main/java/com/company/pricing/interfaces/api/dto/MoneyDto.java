package com.company.pricing.interfaces.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MoneyDto(
    @NotNull Double amount,
    @NotBlank String currency
) {}
