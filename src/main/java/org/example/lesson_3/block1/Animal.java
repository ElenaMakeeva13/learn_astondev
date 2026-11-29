package org.example.lesson_3.block1;

public class Animal {

    private static int countAnimals = 0;
    private String name;
    private int maxRunDist;
    private int maxSwimDist;

    public Animal(String name, int maxRunDist, int maxSwimDist) {
        this.name = name;
        this.maxRunDist = maxRunDist;
        this.maxSwimDist = maxSwimDist;
        countAnimals++;
    }

    public static int getCountAnimals() {
        return countAnimals;
    }

    public String getName() {
        return name;
    }

    public void run(int distance) {
        if (distance <= maxRunDist) {
            System.out.println(getName() + " пробежал(а) " + distance + " м");
        } else {
            System.out.println(getName() + " не может пробежать " + distance + " м" + " потому что его максимум: " + maxRunDist);
        }
    }

    public void swim(int distance) {
        if (maxSwimDist <= 0) {
            System.out.println(getName() + " не умеет плавать");
            return;
        }

        if (distance <= maxSwimDist) {
            System.out.println(getName() + " проплыл(а) " + distance + " м");
        } else {
            System.out.println(getName() + " не может проплыть " + distance + " м" + " потому что его максимум: " + maxSwimDist);
        }
    }
}