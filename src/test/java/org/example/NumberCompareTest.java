package org.example;

import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class NumberCompareTest {

    private final NumberCompare numberCompare = new NumberCompare();

    @Test
    public void testFirstGreater() {
        assertEquals(numberCompare.compare(7, 3), "7 больше, чем 3");
    }

    @Test
    public void testFirstLess() {
        assertEquals(numberCompare.compare(3, 7), "3 меньше, чем 7");
    }

    @Test
    public void testEqual() {
        assertEquals(numberCompare.compare(5, 5), "5 равно 5");
    }
}