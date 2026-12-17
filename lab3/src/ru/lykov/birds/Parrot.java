package ru.lykov.birds;

import java.util.Random;

public class Parrot extends Bird {
    private String text;
    private Random random;

    public Parrot(String text) {
        super("Попугай");
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Текст попугая не должен быть пустым.");
        }
        this.text = text;
        this.random = new Random();
    }

    @Override
    public void sing() {
        int length = random.nextInt(text.length()) + 1;
        System.out.println(text.substring(0, length));
    }

    @Override
    public String toString() {
        return getName() + ": " + text;
    }
}
