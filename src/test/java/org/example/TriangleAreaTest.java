package org.example;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TriangleAreaTest {

    private final TriangleArea triangleArea = new TriangleArea();

    @Test
    public void testArea() {
        assertEquals(triangleArea.area(10, 4), 20, "10 * 4 / 2 должно быть 20");
    }
}