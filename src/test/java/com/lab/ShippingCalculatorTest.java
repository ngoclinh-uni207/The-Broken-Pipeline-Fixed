package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ShippingCalculatorTest {
  ShippingCalculator calc = new ShippingCalculator();

  @Test
  void testCalculateExpress() {
    assertEquals(25000, calc.calculate(1, "EXPRESS"));
  }

  @Test
  void testCalculateStandard() {
    assertEquals(6000, calc.calculate(2, "STANDARD"));
  }

  @Test
  void testInvalidWeight() {
    assertThrows(IllegalArgumentException.class, () -> calc.calculate(-1, "STANDARD"));
  }

  @Test
  void testUnknownType() {
    assertThrows(IllegalArgumentException.class, () -> calc.calculate(1, "ECONOMY"));
  }
}
