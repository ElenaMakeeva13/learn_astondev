package org.example.lesson_3.block2;

class Triangle implements GeometricFigure {
    double a; // первая сторона (основание)
    double b; // вторая сторона
    double c; // третья сторона
    double h; // высота, проведённая к основанию a

    Triangle(double a, double b, double c, double h) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.h = h;
    }

    // Периметр: сумма трёх сторон
    @Override
    public double perimeter() {
        return a + b + c;
    }

    // Площадь: половина произведения основания на высоту
    @Override
    public double area() {
        return 0.5 * a * h;
    }

    @Override
    public void printInfo(String fillColor, String borderColor) {
        System.out.println("Фигура: треугольник");
        GeometricFigure.super.printInfo(fillColor, borderColor);
    }
}

