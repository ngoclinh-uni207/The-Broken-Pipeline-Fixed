package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShippingCalculator {
  private static final Logger logger = LoggerFactory.getLogger(ShippingCalculator.class);

  public double calculate(double weight, String type) {
    if (weight <= 0) {
      logger.error("Weight invalid: {}", weight);
      throw new IllegalArgumentException("Weight must be positive");
    }

    if ("EXPRESS".equals(type)) {
      double cost = weight * 5000 + 20000;
      logger.info("Express shipping calculated: {}", cost);
      return cost;
    } else if ("STANDARD".equals(type)) {
      double cost = weight * 3000;
      logger.info("Standard shipping calculated: {}", cost);
      return cost;
    } else {
      logger.error("Unknown shipping type: {}", type);
      throw new IllegalArgumentException("Unknown type: " + type);
    }
  }
}
