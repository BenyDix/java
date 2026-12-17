package ru.lykov.company;

import java.util.ArrayList;

public class Department {
    String name;
    Employee manager;
    ArrayList<Employee> employees;

    public Department(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название отдела не должно быть пустым.");
        }

        this.name = name.trim();
        this.employees = new ArrayList<Employee>();
    }

    public String getName() {
        return name;
    }

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Сотрудник не должен быть пустым.");
        }
        if (employee.department != this) {
            throw new IllegalArgumentException("Сотрудник относится к другому отделу.");
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void setManager(Employee manager) {
        if (manager != null && manager.department != this) {
            throw new IllegalArgumentException("Начальник должен работать в этом отделе.");
        }
        if (manager != null && !employees.contains(manager)) {
            throw new IllegalArgumentException("Сначала добавьте начальника в список сотрудников отдела.");
        }

        this.manager = manager;
    }

    public ArrayList<Employee> getEmployees() {
        return new ArrayList<Employee>(employees);
    }

    @Override
    public String toString() {
        String result = "Отдел " + name;

        if (manager != null) {
            result += ", начальник: " + manager.getName();
        } else {
            result += ", начальник не назначен";
        }

        result += ", сотрудники: ";
        for (int i = 0; i < employees.size(); i++) {
            if (i > 0) {
                result += ", ";
            }
            result += employees.get(i).getName();
        }

        return result;
    }
}
