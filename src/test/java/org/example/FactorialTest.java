package org.example;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FactorialTest {

    private final Factorial factorial = new Factorial();

    @Test
    public void testFactorial5() {
        assertEquals(120, factorial.factorial(5));
    }

    @Test
    public void testFactorialOfZero() {
        assertEquals(1, factorial.factorial(0), "0! должно быть 1");
    }

    @Test
    public void testFactorialOfOne() {
        assertEquals(1, factorial.factorial(1), "1! должно быть 1");
    }
}



