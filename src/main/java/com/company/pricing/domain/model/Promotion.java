package com.company.pricing.domain.model;

public record Promotion(String id, String name, PromotionScope scope, PromotionCumulRule cumulRule, int priority) {}
