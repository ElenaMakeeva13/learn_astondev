package org.example.lesson_5.block1;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student("Анна", "ИТ-21", 1, new int[]{5, 5, 4}));
        students.add(new Student("Борис", "ИТ-21", 1, new int[]{2, 3, 2}));
        students.add(new Student("Виктор", "ИТ-22", 2, new int[]{4, 3, 4}));
        students.add(new Student("Галина", "ИТ-22", 2, new int[]{2, 2, 3}));
        students.add(new Student("Иван", "ИТ-22", 3, new int[]{3, 3, 3}));

        System.out.println("\nСтуденты 1 курса:");
        printStudents(students, 1);

        System.out.println("\nСтуденты 2 курса:");
        printStudents(students, 2);

        System.out.println("\nСтуденты 3 курса:");
        printStudents(students, 3);

        removeBadStudents(students);
        promoteStudents(students);

        System.out.println("\nПосле отчисления и перевода:");
        for (Student s : students) {
            System.out.println(s.getName() + ", группа: " + s.getGroup() + " — курс " + s.getCourse() + ", ср. балл " + s.average());
        }
    }

    public static void removeBadStudents(Set<Student> students) {
        Set<Student> toRemove = new HashSet<>();

        for (Student s : students) {
            if (s.average() < 3) {
                toRemove.add(s);
            }
        }

        students.removeAll(toRemove);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student s : students) {
            if (s.average() >= 3) {
                s.setCourse(s.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        for (Student s : students) {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        }
    }
}