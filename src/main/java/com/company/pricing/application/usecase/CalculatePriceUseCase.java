package com.company.pricing.application.usecase;

import com.company.pricing.application.model.CalculatePriceCommand;
import com.company.pricing.application.model.PricingResultView;

public interface CalculatePriceUseCase {
  PricingResultView handle(CalculatePriceCommand command);
}
