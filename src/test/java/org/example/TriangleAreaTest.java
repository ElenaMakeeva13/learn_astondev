package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TriangleAreaTest {

    private final TriangleArea triangleArea = new TriangleArea();

    @Test
    public void testArea() {
        assertEquals(20, triangleArea.area(10, 4));
    }
}