package com.company.pricing.application.usecase;

import com.company.pricing.application.model.ApplyPromotionsCommand;
import com.company.pricing.application.model.PricingResultView;

public interface ApplyPromotionsUseCase {
  PricingResultView handle(ApplyPromotionsCommand command);
}
