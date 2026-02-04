package com.company.pricing.application.service;

import com.company.pricing.application.usecase.ApplyPromotionsUseCase;
import com.company.pricing.application.model.ApplyPromotionsCommand;
import com.company.pricing.application.model.PricingResultView;

public class ApplyPromotionsService implements ApplyPromotionsUseCase {
  @Override
  public PricingResultView handle(ApplyPromotionsCommand command) {
    throw new UnsupportedOperationException("Skeleton: no implementation");
  }
}
