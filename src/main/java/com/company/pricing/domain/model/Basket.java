package com.company.pricing.domain.model;

import java.util.List;

public record Basket(String id, List<BasketLine> lines) {}
