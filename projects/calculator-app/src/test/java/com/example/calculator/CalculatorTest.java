package com.example.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsNumbers() {
        assertEquals(5.5, calculator.add(2.0, 3.5), 0.000001);
    }

    @Test
    void subtractsNumbers() {
        assertEquals(-1.0, calculator.subtract(2.0, 3.0), 0.000001);
    }

    @Test
    void multipliesNumbers() {
        assertEquals(-6.0, calculator.multiply(2.0, -3.0), 0.000001);
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), 0.000001);
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1.0, 0.0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1.0, -0.0));
    }
}
