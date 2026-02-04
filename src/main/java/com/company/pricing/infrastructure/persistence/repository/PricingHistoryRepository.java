package com.company.pricing.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.pricing.infrastructure.persistence.entity.PricingHistoryEntity;

public interface PricingHistoryRepository extends JpaRepository<PricingHistoryEntity, String> {}
