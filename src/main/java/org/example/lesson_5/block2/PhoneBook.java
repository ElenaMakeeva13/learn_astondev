package org.example.lesson_5.block2;

import java.util.ArrayList;
import java.util.HashMap;

public class PhoneBook {

    private final HashMap<String, ArrayList<String>> book = new HashMap<>();

    public void add(String name, String phone) {
        if (book.containsKey(name)) {
            book.get(name).add(phone);
        } else {
            ArrayList<String> phones = new ArrayList<>();
            phones.add(phone);
            book.put(name, phones);
        }
    }

    public void get(String name) {
        if (book.containsKey(name)) {
            ArrayList<String> phones = book.get(name);
            System.out.println(name + ":");
            for (String phone : phones) {
                System.out.println(phone);
            }
        } else {
            System.out.println("Фамилия " + name + " не найдена");
        }
    }
}
