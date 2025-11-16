package org.technical;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    @Test
    void testAdd() {
        assertEquals(8, Calculator.add(3, 5), 0.001);
        assertNotEquals(10, Calculator.add(3, 5), 0.001);
    }

    @Test
    void testSub() {
        assertEquals(2, Calculator.sub(7, 5), 0.001);
        assertNotEquals(0, Calculator.sub(7, 5), 0.001);
    }

    @Test
    void testMul() {
        assertEquals(15, Calculator.mul(3, 5), 0.001);
        assertNotEquals(10, Calculator.mul(3, 5), 0.001);
    }

    @Test
    void testDiv() {
        assertEquals(2, Calculator.div(10, 5), 0.001);
        assertNotEquals(3, Calculator.div(10, 5), 0.001);
    }

    @Test
    void testDiv_ByZero_ShouldThrowException() {
        assertThrows(ArithmeticException.class, () -> Calculator.div(10, 0));
    }
}
