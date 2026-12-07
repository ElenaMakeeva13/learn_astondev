package org.example.lesson_5.block2;

public class Main {
    public static void main(String[] args) {

        PhoneBook pb = new PhoneBook();

        pb.add("Иванов", "+7-927-111-11-11");
        pb.add("Петров", "+7-927-222-22-22");
        pb.add("Иванов", "+7-927-333-33-33");
        pb.add("Сидорова", "+7-927-444-44-44");

        pb.get("Иванов");
        pb.get("Сидорова");
        pb.get("Смирнов");
    }
}
