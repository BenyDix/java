package ru.lykov.time;

public class Time {
    private int secondsOfDay;

    public Time(long totalSeconds) {
        initializeTime(totalSeconds);
    }

    public Time(int hours, int minutes, int seconds) {
        if (hours < 0 || hours > 23
                || minutes < 0 || minutes > 59
                || seconds < 0 || seconds > 59) {
            throw new IllegalArgumentException("Некорректное время.");
        }

        long totalSeconds = hours * 3600L + minutes * 60L + seconds;
        initializeTime(totalSeconds);
    }

    private void initializeTime(long totalSeconds) {
        if (totalSeconds < 0) {
            throw new IllegalArgumentException("Количество секунд не может быть отрицательным.");
        }

        this.secondsOfDay = (int) (totalSeconds % 86400);
    }

    public int getHour() {
        return secondsOfDay / 3600;
    }

    public int getMinute() {
        return (secondsOfDay % 3600) / 60;
    }

    public int getSecond() {
        return secondsOfDay % 60;
    }

    @Override
    public String toString() {
        String result = getHour() + ":";

        if (getMinute() < 10) {
            result += "0";
        }
        result += getMinute() + ":";

        if (getSecond() < 10) {
            result += "0";
        }
        result += getSecond();

        return result;
    }
}
