package ru.lykov.company;

import java.util.ArrayList;

public class Employee {
    String name;
    Department department;

    public Employee(String name, Department department) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя сотрудника не должно быть пустым.");
        }
        if (department == null) {
            throw new IllegalArgumentException("Отдел не должен быть пустым.");
        }

        this.name = name.trim();
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Employee> getDepartmentEmployees() {
        return department.getEmployees();
    }

    @Override
    public String toString() {
        if (department.manager == this) {
            return name + " начальник отдела " + department.getName();
        }

        if (department.manager == null) {
            return name + " работает в отделе " + department.getName()
                    + ", начальник которого не назначен";
        }

        return name + " работает в отделе " + department.getName()
                + ", начальник которого " + department.manager.getName();
    }
}
