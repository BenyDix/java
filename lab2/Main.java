import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private Scanner scanner;

    public Main() {
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    private void run() {
        showNames();
        showEmployees();
        showTime();
        scanner.close();
    }

    private void showNames() {
        System.out.println("Имена:");

        Name cleopatra = new Name(
                readText("Личное имя Клеопатры", "Клеопатра"));

        Name pushkin = new Name(
                readText("Фамилия Пушкина", "Пушкин"),
                readText("Личное имя Пушкина", "Александр"),
                readText("Отчество Пушкина", "Сергеевич"));

        Name mayakovsky = new Name(
                readText("Фамилия Маяковского", "Маяковский"),
                readText("Личное имя Маяковского", "Владимир"));

        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(mayakovsky);
        System.out.println();
    }

    private void showEmployees() {
        System.out.println("Сотрудники и отделы:");

        Department department = new Department(
                readText("Название отдела", "IT"));

        Employee petrov = new Employee(
                readText("Первый сотрудник", "Петров"), department);
        Employee kozlov = new Employee(
                readText("Второй сотрудник", "Козлов"), department);
        Employee sidorov = new Employee(
                readText("Третий сотрудник", "Сидоров"), department);

        department.addEmployee(petrov);
        department.addEmployee(kozlov);
        department.addEmployee(sidorov);
        department.setManager(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);
        System.out.println(department);

        System.out.println("Сотрудники отдела:");
        ArrayList<Employee> employees = petrov.getDepartmentEmployees();

        for (int i = 0; i < employees.size(); i++) {
            System.out.println(employees.get(i).getName());
        }
        System.out.println();
    }

    private void showTime() {
        System.out.println("Время:");

        long seconds = readNonNegativeLong("Количество секунд", 10000);
        Time timeFromSeconds = new Time(seconds);
        System.out.println("Время: " + timeFromSeconds);

        int hours = readIntInRange("Часы", 2, 0, 23);
        int minutes = readIntInRange("Минуты", 3, 0, 59);
        int secondsPart = readIntInRange("Секунды", 5, 0, 59);

        Time timeFromParts = new Time(hours, minutes, secondsPart);
        System.out.println("Время: " + timeFromParts);

        long hourValue = readNonNegativeLong(
                "Секунды для определения часа", 34056);
        long minuteValue = readNonNegativeLong(
                "Секунды для определения минут", 4532);
        long secondValue = readNonNegativeLong(
                "Секунды для определения секунд", 123);

        Time hourTime = new Time(hourValue);
        Time minuteTime = new Time(minuteValue);
        Time secondTime = new Time(secondValue);

        System.out.println("Час: " + hourTime.getHour());
        System.out.println("Минуты: " + minuteTime.getMinute());
        System.out.println("Секунды: " + secondTime.getSecond());
    }

    private String readText(String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            return defaultValue;
        }
        return value;
    }

    private long readNonNegativeLong(String prompt, long defaultValue) {
        while (true) {
            System.out.print(prompt + " [" + defaultValue + "]: ");
            String value = scanner.nextLine().trim();

            if (value.isEmpty()) {
                return defaultValue;
            }

            try {
                long number = Long.parseLong(value);
                if (number >= 0) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое неотрицательное число.");
                continue;
            }

            System.out.println("Введите целое неотрицательное число.");
        }
    }

    private int readIntInRange(String prompt, int defaultValue,
                               int minimum, int maximum) {
        while (true) {
            System.out.print(prompt + " [" + defaultValue + "]: ");
            String value = scanner.nextLine().trim();

            if (value.isEmpty()) {
                return defaultValue;
            }

            try {
                int number = Integer.parseInt(value);
                if (number >= minimum && number <= maximum) {
                    return number;
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число от "
                        + minimum + " до " + maximum + ".");
                continue;
            }

            System.out.println("Введите целое число от "
                    + minimum + " до " + maximum + ".");
        }
    }

    @Override
    public String toString() {
        return "Главный класс программы";
    }

}
