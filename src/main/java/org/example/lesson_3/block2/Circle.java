package org.example.lesson_3.block2;

class Circle implements GeometricFigure {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void printInfo(String fillColor, String borderColor) {
        System.out.println("Фигура: треугольник");
        GeometricFigure.super.printInfo(fillColor, borderColor);
    }
}