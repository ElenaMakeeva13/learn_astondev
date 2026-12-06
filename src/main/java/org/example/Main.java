package org.example;

import org.example.lesson_4.MyArrayDataException;
import org.example.lesson_4.MyArraySizeException;

public class Main {

    public static void main(String[] args) {

        String[][] successArr = new String[][]{
                {"1", "12", "54", "2"},
                {"11", "90", "21", "34"},
                {"12", "56", "43", "77"},
                {"22", "34", "65", "78"}
        };

        String[][] wrongFirstOrderSizeArr = new String[][]{
                {"1", "12", "54", "2"},
                {"11", "90", "21", "34"},
                {"12", "56", "43", "77"}
        };

        String[][] wrongSecondOrderSizeArr = new String[][]{
                {"1", "12", "54", "2"},
                {"11", "90", "21", "34"},
                {"12", "56", "43"},
                {"22", "34", "65", "78"}
        };

        String[][] wrongDataArr = new String[][]{
                {"1", "12", "54", "2"},
                {"11", "90", "21", "34"},
                {"12", "sdf", "43", "77"},
                {"22", "34", "65", "78"}
        };

        calculateSumArrElements(successArr);
        calculateSumArrElements(wrongFirstOrderSizeArr);
        calculateSumArrElements(wrongSecondOrderSizeArr);
        calculateSumArrElements(wrongDataArr);

        try {
            throwExceptionSumArr(successArr);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Возникло исключение недопустимого индекса массива, сообщение: " + e.getMessage());
        }
    }

    private static void calculateSumArrElements(String[][] arr) {
        try {
            System.out.println("Сумма всех элементов успешного массива: " + sumElementsArray(arr));
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера массива, сообщение: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных в массиве, сообщение: " + e.getMessage());
        }
    }

    public static int sumElementsArray(String[][] inputArr) {

        if (inputArr.length != 4) {
            throw new MyArraySizeException("Не верный размер массива первого порядка");
        }

        int sum = 0;
        for (int externalArrIndex = 0; externalArrIndex < inputArr.length; externalArrIndex++) {
            String[] internalStringArr = inputArr[externalArrIndex];
            if (internalStringArr.length != 4) {
                throw new MyArraySizeException("Не верный размер массива второго порядка с индексом: " + externalArrIndex);
            }

            for (int internalArrIndex = 0; internalArrIndex < internalStringArr.length; internalArrIndex++) {
                String valueAsString = internalStringArr[internalArrIndex];

                int value;
                try {
                    value = Integer.parseInt(valueAsString);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Не верное значение в ячейке: [" + externalArrIndex + ", " + internalArrIndex + "]", e);
                }

                sum = sum + value;
            }
        }

        return sum;
    }

    public static void throwExceptionSumArr(String[][] inputArr) {
        for (int externalArrIndex = 0; externalArrIndex <= inputArr.length; externalArrIndex++) {
            String[] internalStringArr = inputArr[externalArrIndex];
            if (internalStringArr.length != 4) {
                throw new MyArraySizeException("Не верный размер массива второго порядка с индексом: " + externalArrIndex);
            }
        }
    }
}