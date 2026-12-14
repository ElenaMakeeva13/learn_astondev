package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumberCompareTest {

    private final NumberCompare numberCompare = new NumberCompare();

    @Test
    public void testFirstGreater() {
        assertEquals("7 больше, чем 3", numberCompare.compare(7, 3));
    }

    @Test
    public void testFirstLess() {
        assertEquals("3 меньше, чем 7", numberCompare.compare(3, 7));
    }

    @Test
    public void testEqual() {
        assertEquals("5 равно 5", numberCompare.compare(5, 5));
    }
}