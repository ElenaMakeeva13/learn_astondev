package org.example.lesson_3.block2;

public class Les3Block2Main {

    public static void main(String[] args) {
        GeometricFigure circle = new Circle(5);
        GeometricFigure rectangle = new Rectangle(4, 6);
        GeometricFigure triangle = new Triangle(3, 4, 5, 6);

        circle.printInfo("красный", "синий");
        rectangle.printInfo("жёлтый", "чёрный");
        triangle.printInfo("зелёный", "белый");
    }
}
