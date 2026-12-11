package com.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalciTest {

    @Test
    public void testAddition() {
        assertEquals(15, Calci.add(10, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, Calci.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, Calci.multiply(10, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(2, Calci.divide(10, 5));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> Calci.divide(10, 0));
    }
}
