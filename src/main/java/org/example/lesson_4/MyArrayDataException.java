package org.example.lesson_4;

public class MyArrayDataException extends RuntimeException {

    public MyArrayDataException(String message, Exception e) {
        super(message, e);
    }
}
