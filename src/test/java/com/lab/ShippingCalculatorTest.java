package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShippingCalculatorTest {
  ShippingCalculator calc = new ShippingCalculator();

  @Test
  void testAllPaths() {
    // Test Express
    assertTrue(calc.calculate(1, "EXPRESS") > 0);

    // Test Standard
    assertTrue(calc.calculate(1, "STANDARD") > 0);

    // Test Weight Error
    assertThrows(IllegalArgumentException.class, () -> calc.calculate(-1, "STANDARD"));

    // Test Type Error
    assertThrows(IllegalArgumentException.class, () -> calc.calculate(1, "UNKNOWN"));
  }
}