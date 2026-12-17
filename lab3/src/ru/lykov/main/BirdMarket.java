package ru.lykov.main;

import java.util.ArrayList;
import ru.lykov.birds.Bird;

public class BirdMarket {
    private String name;

    public BirdMarket(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название не должно быть пустым.");
        }
        this.name = name.trim();
    }

    public void singAll(ArrayList<Bird> birds) {
        for (int i = 0; i < birds.size(); i++) {
            birds.get(i).sing();
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
