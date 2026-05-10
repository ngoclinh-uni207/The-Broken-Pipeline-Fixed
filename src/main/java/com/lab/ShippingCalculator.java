package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShippingCalculator {
  private static final Logger logger = LoggerFactory.getLogger(ShippingCalculator.class);

  public double calculate(double weight, String type) {
    // 1. Kiểm tra cân nặng (Phải test cả Case > 0 và <= 0)
    if (weight <= 0) {
      logger.error("Weight invalid: {}", weight);
      throw new IllegalArgumentException("Weight must be positive");
    }

    // 2. Kiểm tra Express
    if ("EXPRESS".equals(type)) {
      double cost = weight * 5000 + 20000;
      logger.info("Express shipping: {}", cost);
      return cost;
    }

    // 3. Kiểm tra Standard
    if ("STANDARD".equals(type)) {
      double cost = weight * 3000;
      logger.info("Standard shipping: {}", cost);
      return cost;
    }

    // 4. Các trường hợp còn lại (Bao gồm null hoặc sai tên)
    logger.error("Unknown type: {}", type);
    throw new IllegalArgumentException("Unknown type: " + type);
  }
}