public class Time {
    private static final int SECONDS_PER_MINUTE = 60;
    private static final int SECONDS_PER_HOUR = 3600;
    private static final int SECONDS_PER_DAY = 86400;

    private final int secondsOfDay;

    public Time(long totalSeconds) {
        this(normalizeSeconds(totalSeconds));
    }

    public Time(int hours, int minutes, int seconds) {
        this(toTotalSeconds(hours, minutes, seconds));
    }

    private Time(int secondsOfDay) {
        this.secondsOfDay = secondsOfDay;
    }

    private static int normalizeSeconds(long totalSeconds) {
        if (totalSeconds < 0) {
            throw new IllegalArgumentException("Количество секунд не может быть отрицательным.");
        }
        return (int) (totalSeconds % SECONDS_PER_DAY);
    }

    private static int toTotalSeconds(int hours, int minutes, int seconds) {
        if (hours < 0 || hours >= 24) {
            throw new IllegalArgumentException("Часы должны быть от 0 до 23.");
        }
        if (minutes < 0 || minutes >= 60) {
            throw new IllegalArgumentException("Минуты должны быть от 0 до 59.");
        }
        if (seconds < 0 || seconds >= 60) {
            throw new IllegalArgumentException("Секунды должны быть от 0 до 59.");
        }
        return hours * SECONDS_PER_HOUR + minutes * SECONDS_PER_MINUTE + seconds;
    }

    public int getHour() {
        return secondsOfDay / SECONDS_PER_HOUR;
    }

    public int getMinute() {
        return (secondsOfDay % SECONDS_PER_HOUR) / SECONDS_PER_MINUTE;
    }

    public int getSecond() {
        return secondsOfDay % SECONDS_PER_MINUTE;
    }

    @Override
    public String toString() {
        return String.format("%d:%02d:%02d", getHour(), getMinute(), getSecond());
    }
}
