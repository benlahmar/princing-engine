package com.company.pricing.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.company.pricing.infrastructure.persistence.entity.PromotionEntity;

public interface PromotionRepository extends JpaRepository<PromotionEntity, String> {}
