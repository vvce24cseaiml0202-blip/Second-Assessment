package com.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Calsitest {
    private final Calsi calculator = new Calsi();

    @Test void testAdd() { assertEquals(10, calculator.add(5, 5)); }
    @Test void testSubtract() { assertEquals(5, calculator.subtract(10, 5)); }
    @Test void testMultiply() { assertEquals(20, calculator.multiply(4, 5)); }
    @Test void testDivide() { assertEquals(5, calculator.divide(10, 2)); }
    @Test void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }
}
