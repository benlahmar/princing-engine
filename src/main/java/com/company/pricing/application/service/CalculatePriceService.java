package com.company.pricing.application.service;

import com.company.pricing.application.usecase.CalculatePriceUseCase;
import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.model.PricingResultView;

public class CalculatePriceService implements CalculatePriceUseCase {
  @Override
  public PricingResultView handle(CalculatePriceCommand command) {
    throw new UnsupportedOperationException("Skeleton: no implementation");
  }
}
