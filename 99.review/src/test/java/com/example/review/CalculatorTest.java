package com.example.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {
  @Test
  void addsPositiveNumbers() {
    assertEquals(5, Calculator.add(2, 3));
  }

  @Test
  void addsNegativeNumber() {
    assertEquals(-2, Calculator.add(3, -5));
  }
}
