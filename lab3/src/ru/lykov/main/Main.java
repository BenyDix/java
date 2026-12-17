package ru.lykov.main;

import java.util.ArrayList;
import java.util.Scanner;
import ru.lykov.time.Time;
import ru.lykov.company.Employee;
import ru.lykov.company.Department;
import ru.lykov.tree.Node;
import ru.lykov.geometry.Point;
import ru.lykov.geometry.Point3D;
import ru.lykov.birds.Bird;
import ru.lykov.birds.Sparrow;
import ru.lykov.birds.Cuckoo;
import ru.lykov.birds.Parrot;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    private Scanner scanner;

    public Main() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public String toString() {
        return "Лабораторная работа №3";
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run(args);
    }

    public void run(String[] args) {
        showTime();
        showEmployees();
        showTree();
        showPoints();
        showBirdMarket();
        showPower(args);
    }

    private void showTime() {
        System.out.println("Время от начала суток:");

        long seconds = readLong("Введите количество секунд", 91800);
        Time time = new Time(seconds);
        System.out.println("Время: " + time);
    }

    private void showEmployees() {
        System.out.println("\nСотрудники и отделы:");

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

        Department otherDepartment = new Department("HR");
        Employee otherEmployee = new Employee("Иванов", otherDepartment);
        try {
            department.setManager(otherEmployee);
        } catch (IllegalArgumentException error) {
            System.out.println("Проверка начальника: " + error.getMessage());
        }

        System.out.println("Сотрудники отдела Петрова:");
        ArrayList<Employee> employees = petrov.getDepartmentEmployees();
        for (int i = 0; i < employees.size(); i++) {
            System.out.println(employees.get(i).getName());
        }
        System.out.println(department);
    }

    private void showTree() {
        System.out.println("\nБинарное дерево:");

        Node root = new Node();
        int[] defaultValues = {3, 5, 4, 7, 1, 2};

        for (int i = 0; i < defaultValues.length; i++) {
            int value = readInt("Введите значение " + (i + 1), defaultValues[i]);
            root.add(value);
        }

        System.out.println("Дерево: " + root);

        int searchValue = readInt("Какое значение найти", 4);
        System.out.println("Значение найдено: " + root.contains(searchValue));

        int removeValue = readInt("Какое значение удалить", 4);
        root = root.remove(removeValue);
        if (root == null) {
            System.out.println("Дерево пустое.");
        } else {
            System.out.println("Дерево после удаления: " + root);
        }
    }

    private void showPoints() {
        System.out.println("\nТочки:");

        int x1 = readInt("X первой точки", 3);
        int y1 = readInt("Y первой точки", 5);
        Point first = new Point(x1, y1);

        int x2 = readInt("X второй точки", 3);
        int y2 = readInt("Y второй точки", 5);
        Point second = new Point(x2, y2);

        System.out.println("Первая точка: " + first);
        System.out.println("Вторая точка: " + second);
        System.out.println("Точки равны: " + first.equals(second));

        int x3 = readInt("X первой 3D-точки", 1);
        int y3 = readInt("Y первой 3D-точки", 2);
        int z3 = readInt("Z первой 3D-точки", 3);
        Point3D first3D = new Point3D(x3, y3, z3);

        int x4 = readInt("X второй 3D-точки", 1);
        int y4 = readInt("Y второй 3D-точки", 2);
        int z4 = readInt("Z второй 3D-точки", 3);
        Point3D second3D = new Point3D(x4, y4, z4);

        System.out.println("Первая 3D-точка: " + first3D);
        System.out.println("Вторая 3D-точка: " + second3D);
        System.out.println("Трёхмерные точки равны: " + first3D.equals(second3D));
    }

    private void showBirdMarket() {
        System.out.println("\nПтичий рынок:");

        ArrayList<Bird> birds = new ArrayList<Bird>();
        birds.add(new Sparrow());
        birds.add(new Sparrow());
        birds.add(new Cuckoo());
        birds.add(new Cuckoo());

        String firstText = readText("Текст первого попугая", "Привет, я попугай!");
        String secondText = readText("Текст второго попугая", "Добрый день!");
        birds.add(new Parrot(firstText));
        birds.add(new Parrot(secondText));

        BirdMarket market = new BirdMarket("Птичий рынок");
        System.out.println(market);
        market.singAll(birds);
    }

    private void showPower(String[] args) {
        System.out.println("\nВозведение в степень:");

        String x;
        String y;

        if (args.length >= 2) {
            x = args[0];
            y = args[1];
        } else {
            x = readText("Введите основание X", "2");
            y = readText("Введите степень Y", "3");
        }

        try {
            double result = calculatePower(x, y);
            System.out.println(x + " в степени " + y + " = " + result);
        } catch (NumberFormatException error) {
            System.out.println("X и Y должны быть целыми числами.");
        }
    }

    private double calculatePower(String x, String y) {
        int numberX = parseInt(x);
        int numberY = parseInt(y);
        return pow(numberX, numberY);
    }

    private String readText(String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            return defaultValue;
        }
        return value;
    }

    private int readInt(String prompt, int defaultValue) {
        while (true) {
            System.out.print(prompt + " [" + defaultValue + "]: ");
            String value = scanner.nextLine().trim();

            if (value.isEmpty()) {
                return defaultValue;
            }

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException error) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private long readLong(String prompt, long defaultValue) {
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
            } catch (NumberFormatException error) {
                System.out.println("Введите целое неотрицательное число.");
                continue;
            }

            System.out.println("Количество секунд не может быть отрицательным.");
        }
    }
}
