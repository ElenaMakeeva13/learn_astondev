package org.example;

public class Main {

    public static void main(String[] args) {

        Factorial factorial = new Factorial();
        System.out.println("Факториал 5 = " + factorial.factorial(5));

        TriangleArea triangleArea = new TriangleArea();
        System.out.println("Площадь треугольника = " + triangleArea.area(10, 4));

        Arithmetic arithmetic = new Arithmetic();
        System.out.println("2 + 3 = " + arithmetic.add(2, 3));
        System.out.println("2 - 3 = " + arithmetic.subtract(2, 3));
        System.out.println("2 * 3 = " + arithmetic.multiply(2, 3));
        System.out.println("6 / 3 = " + arithmetic.divide(6, 3));
        try {
            arithmetic.divide(6, 0);
        } catch (MyArithmeticException e) {
            System.out.println("Возникла ошибка деления: " + e.getMessage());
        }

        NumberCompare numberCompare = new NumberCompare();
        System.out.println(numberCompare.compare(7, 12));
    }
}