package org.example.lesson_3.block2;

class Rectangle implements GeometricFigure {
    double width;
    double height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public void printInfo(String fillColor, String borderColor) {
        System.out.println("Фигура: прямоугольник");
        GeometricFigure.super.printInfo(fillColor, borderColor);
    }
}
