package org.example.lesson_3.block1;

public class Les3Block1Main {

    public static void main(String[] args) {
        Bowl bowl = new Bowl(20);

        Cat[] cats = new Cat[3];
        cats[0] = new Cat("Viki", 5);
        cats[1] = new Cat("Rem", 10);
        cats[2] = new Cat("Kiti", 8);

        System.out.println("Первый круг еды ");
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        for (Cat cat : cats) {
            if (cat.satiety()) {
                System.out.println(cat.getName() + ": сытый");
            } else {
                System.out.println(cat.getName() + ": голодный");
            }
        }

        bowl.addFood(10);

        System.out.println("\nВторой круг еды (после добавки)");
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\nИтог сытости");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + ": " + (cat.satiety() ? "сытый" : "голодный"));
        }

        System.out.println("\nПроверка бега ");
        for (Cat cat : cats) {
            cat.run(50);
        }

        Dog dogBobik = new Dog("Бобик");
        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(5);
        dogBobik.swim(15);
        cats[0].swim(10);

        System.out.println("\n--- Статистика ---");
        System.out.println("Всего животных: " + Animal.getCountAnimals());
        System.out.println("Котов: " + Cat.getCountCats());
        System.out.println("Собак: " + Dog.getCountDogs());
    }
}



