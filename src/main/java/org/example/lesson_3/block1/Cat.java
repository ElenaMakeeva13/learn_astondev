package org.example.lesson_3.block1;

public class Cat extends Animal {
    private static int countCats = 0;
    private int hungerLevel;
    private boolean satiety;

    public Cat(String name, int hungerLevel) {
        super(name, 200, 0);
        countCats++;
        this.hungerLevel = hungerLevel;
        this.satiety = false;
    }

    public static int getCountCats() {
        return countCats;
    }

    @Override
    public void run(int distance) {
        if (!satiety) {
            System.out.println("Кот " + this.getName() + " слишком голоден и не может бежать.");
            return;
        }

        super.run(distance);
    }

    public boolean satiety() {
        return satiety;
    }

    public void eat(Bowl bowl) {
        if (satiety) {
            return;
        }

        boolean reduced = bowl.reduceLevel(hungerLevel);
        if (reduced) {
            satiety = true;
            System.out.println("Кот " + this.getName() + " поел и сыт, в миске осталось: " + bowl.getLevel());
        } else {
            System.out.println("Коту " + this.getName() + " не хватило еды.");
        }
    }
}

