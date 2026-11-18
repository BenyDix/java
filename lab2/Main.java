import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            showNames(scanner);
            showEmployees(scanner);
            showTime(scanner);
        }
    }

    private static void showNames(Scanner scanner) {
        System.out.println("Имена:");

        Name cleopatra = new Name(
                readOptional(scanner, "Фамилия Клеопатры (Enter — нет): "),
                readText(scanner, "Личное имя Клеопатры", "Клеопатра"),
                readOptional(scanner, "Отчество Клеопатры (Enter — нет): "));

        Name pushkin = new Name(
                readText(scanner, "Фамилия Пушкина", "Пушкин"),
                readText(scanner, "Личное имя Пушкина", "Александр"),
                readText(scanner, "Отчество Пушкина", "Сергеевич"));

        Name mayakovsky = new Name(
                readText(scanner, "Фамилия Маяковского", "Маяковский"),
                readText(scanner, "Личное имя Маяковского", "Владимир"),
                readOptional(scanner, "Отчество Маяковского (Enter — нет): "));

        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(mayakovsky);
        System.out.println();
    }

    private static void showEmployees(Scanner scanner) {
        System.out.println("Сотрудники и отделы:");

        Department department = new Department(readText(scanner, "Название отдела", "IT"));
        Employee petrov = new Employee(readText(scanner, "Первый сотрудник", "Петров"), department);
        Employee kozlov = new Employee(readText(scanner, "Второй сотрудник", "Козлов"), department);
        Employee sidorov = new Employee(readText(scanner, "Третий сотрудник", "Сидоров"), department);

        department.addEmployee(petrov);
        department.addEmployee(kozlov);
        department.addEmployee(sidorov);
        department.setManager(kozlov);

        System.out.println(petrov);
        System.out.println(kozlov);
        System.out.println(sidorov);
        System.out.println(department);

        System.out.println("Сотрудники отдела:");
        List<Employee> employees = petrov.getDepartmentEmployees();
        for (Employee employee : employees) {
            System.out.println(employee.getName());
        }
        System.out.println();
    }

    private static void showTime(Scanner scanner) {
        System.out.println("Время:");

        long seconds = readNonNegativeLong(scanner, "Количество секунд", 10000);
        Time timeFromSeconds = new Time(seconds);
        System.out.println("Время: " + timeFromSeconds);

        int hours = readIntInRange(scanner, "Часы", 2, 0, 23);
        int minutes = readIntInRange(scanner, "Минуты", 3, 0, 59);
        int remainingSeconds = readIntInRange(scanner, "Секунды", 5, 0, 59);
        Time timeFromParts = new Time(hours, minutes, remainingSeconds);
        System.out.println("Время: " + timeFromParts);

        long hourCheck = readNonNegativeLong(scanner, "Секунды для определения часа", 34056);
        long minuteCheck = readNonNegativeLong(scanner, "Секунды для определения минут", 4532);
        long secondCheck = readNonNegativeLong(scanner, "Секунды для определения секунд", 123);

        System.out.println("Час: " + new Time(hourCheck).getHour());
        System.out.println("Минуты: " + new Time(minuteCheck).getMinute());
        System.out.println("Секунды: " + new Time(secondCheck).getSecond());
    }

    private static String readText(Scanner scanner, String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? defaultValue : value;
    }

    private static String readOptional(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() || value.equals("-") ? null : value;
    }

    private static long readNonNegativeLong(Scanner scanner, String prompt, long defaultValue) {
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
            } catch (NumberFormatException ignored) {
                // Повторный запрос при неверном вводе.
            }
            System.out.println("Введите целое неотрицательное число.");
        }
    }

    private static int readIntInRange(Scanner scanner, String prompt, int defaultValue,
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
            } catch (NumberFormatException ignored) {
                // Повторный запрос при неверном вводе.
            }
            System.out.println("Введите целое число от " + minimum + " до " + maximum + ".");
        }
    }
}
