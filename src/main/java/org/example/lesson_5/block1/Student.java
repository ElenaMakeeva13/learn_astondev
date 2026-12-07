package org.example.lesson_5.block1;

public class Student {

    private String name;      // имя
    private String group;     // группа
    private int course;       // курс
    private int[] grades;     // оценки по предметам

    public Student(String name, String group, int course, int[] grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public double average() {
        int sum = 0;
        for (int grade : grades) {
            sum = sum + grade;
        }
        return (double) sum / grades.length;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public int getCourse() {
        return course;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }
}