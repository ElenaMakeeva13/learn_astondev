package org.example;

import org.testng.annotations.Test;

import static org.example.Constants.ZERO_DIVIDE_EXCEPTION_MESSAGE;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertThrows;

public class ArithmeticTest {

    private final Arithmetic arithmetic = new Arithmetic();

    @Test
    public void testPositiveAdd() {
        assertEquals(arithmetic.add(2, 3), 5, "2 + 3 должно быть 5");
    }

    @Test
    public void testNegativeAdd() {
        assertEquals(arithmetic.add(-2, -3), -5, "-2 + (- 3) должно быть -5");
    }

    @Test
    public void testSubtractPositive() {
        assertEquals(arithmetic.subtract(7, 2), 5, "7 - 2 должно быть 5");
    }

    @Test
    public void testSubtractNegative() {
        assertEquals(arithmetic.subtract(7, 10), -3, "7 - 10 должно быть -3");
    }

    @Test
    public void testMultiplyEqualSign() {
        assertEquals(arithmetic.multiply(4, 3), 12, "4 * 3 должно быть 12");
    }

    @Test
    public void testMultiplyDifferentSign() {
        assertEquals(arithmetic.multiply(4, -3), -12, "4 * -3 должно быть -12");
    }

    @Test
    public void testMultiplyZeroValue() {
        assertEquals(arithmetic.multiply(4, 0), 0, "4 * 0 должно быть 0");
    }

    @Test
    public void testSuccessDivide() {
        assertEquals(arithmetic.divide(6, 3), 2, "6 / 3 должно быть 2");
    }

    @Test
    public void testDivideZero() {
        assertThrows(ZERO_DIVIDE_EXCEPTION_MESSAGE, MyArithmeticException.class, () -> arithmetic.divide(6, 0));
    }
}