package org.example.lesson_3.block1;

public class Bowl {

    private int level;

    public Bowl(int initLevel) {
        this.level = initLevel;
    }

    public int getLevel() {
        return level;
    }

    public boolean reduceLevel(int reduceValue) {

        int resultLevel = level - reduceValue;
        if (resultLevel < 0) {
            return false;
        }

        level = resultLevel;

        return true;
    }

    public void addFood(int addLevel) {
        if (addLevel <= 0) {
            return;
        }

        this.level += addLevel;
    }
}
