package org.example;

import org.junit.jupiter.api.Test;

import static org.example.Constants.ZERO_DIVIDE_EXCEPTION_MESSAGE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArithmeticTest {

    private final Arithmetic arithmetic = new Arithmetic();

    @Test
    public void testPositiveAdd() {
        assertEquals(5, arithmetic.add(2, 3), "2 + 3 должно быть равно 5");
    }

    @Test
    public void testNegativeAdd() {
        assertEquals(-5, arithmetic.add(-2, -3), "-2 + (- 3) должно быть -5");
    }

    @Test
    public void testSubtractPositive() {
        assertEquals(5, arithmetic.subtract(7, 2), "7 - 2 должно быть 5");
    }

    @Test
    public void testSubtractNegative() {
        assertEquals(-3, arithmetic.subtract(7, 10), "7 - 10 должно быть -3");
    }

    @Test
    public void testMultiplyEqualSign() {
        assertEquals(12, arithmetic.multiply(4, 3), "4 * 3 должно быть 12");
    }

    @Test
    public void testMultiplyDifferentSign() {
        assertEquals(-12, arithmetic.multiply(4, -3), "4 * -3 должно быть -12");
    }

    @Test
    public void testMultiplyZeroValue() {
        assertEquals(0, arithmetic.multiply(4, 0), "4 * 0 должно быть 0");
    }

    @Test
    public void testSuccessDivide() {
        assertEquals(2, arithmetic.divide(6, 3), "6 / 3 должно быть 2");
    }

    @Test
    public void testDivideZero() {
        assertThrows(MyArithmeticException.class, () -> arithmetic.divide(6, 0), ZERO_DIVIDE_EXCEPTION_MESSAGE);
    }
}