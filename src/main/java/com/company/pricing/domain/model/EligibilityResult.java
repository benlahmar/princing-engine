package com.company.pricing.domain.model;

import java.util.List;

public record EligibilityResult(
    List<Promotion> eligible,
    List<RejectedPromotion> rejected
) {}
