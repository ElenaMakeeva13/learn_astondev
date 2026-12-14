package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FactorialTest {

    private final Factorial factorial = new Factorial();

    @Test
    public void testFactorialOfFive() {
        assertEquals(factorial.factorial(5), 120, "5! должно быть 120");
    }

    @Test
    public void testFactorialOfZero() {
        assertEquals(factorial.factorial(0), 1, "0! должно быть 1");
    }

    @Test
    public void testFactorialOfOne() {
        assertEquals(factorial.factorial(1), 1, "1! должно быть 1");
    }
}