package org.example;

public class NumberCompare {

    public String compare(int a, int b) {
        if (a > b) {
            return a + " больше, чем " + b;
        } else if (a < b) {
            return a + " меньше, чем " + b;
        } else {
            return a + " равно " + b;
        }
    }
}