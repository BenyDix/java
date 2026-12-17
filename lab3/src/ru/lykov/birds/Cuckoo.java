package ru.lykov.birds;

import java.util.Random;

public class Cuckoo extends Bird {
    private Random random;

    public Cuckoo() {
        super("Кукушка");
        this.random = new Random();
    }

    @Override
    public void sing() {
        int count = random.nextInt(10) + 1;
        for (int i = 0; i < count; i++) {
            System.out.println("ку-ку");
        }
    }

    @Override
    public String toString() {
        return getName();
    }
}
