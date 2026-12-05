package org.example.lesson_3.block2;

// Интерфейс с базовыми методами
interface GeometricFigure {

    // Дефолтный метод для вывода характеристик фигуры
    default void printInfo(String fillColor, String borderColor) {
        System.out.println("Периметр: " + perimeter());
        System.out.println("Площадь: " + area());
        System.out.println("Цвет фона: " + fillColor);
        System.out.println("Цвет границы: " + borderColor);
        System.out.println();
    }

    // Методы, которые обязаны реализовать все фигуры
    double perimeter();

    double area();
}