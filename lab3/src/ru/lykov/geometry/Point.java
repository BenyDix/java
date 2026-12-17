package ru.lykov.geometry;

public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }

        Point point = (Point) object;
        return x == point.x && y == point.y;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
}
