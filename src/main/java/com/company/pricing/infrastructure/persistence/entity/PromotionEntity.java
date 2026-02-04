package com.company.pricing.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PromotionEntity {
  @Id
  private String id;
}
