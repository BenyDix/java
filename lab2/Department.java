import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Department {
    private final String name;
    private Employee manager;
    private final List<Employee> employees;

    public Department(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название отдела не должно быть пустым.");
        }
        this.name = name.trim();
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Employee getManager() {
        return manager;
    }

    public void addEmployee(Employee employee) {
        Objects.requireNonNull(employee, "Сотрудник не должен быть пустым.");
        if (employee.getDepartment() != this) {
            throw new IllegalArgumentException("Сотрудник относится к другому отделу.");
        }
        if (!employees.contains(employee)) {
            employees.add(employee);
        }
    }

    public void setManager(Employee manager) {
        if (manager != null && (manager.getDepartment() != this || !employees.contains(manager))) {
            throw new IllegalArgumentException("Начальник должен быть сотрудником этого отдела.");
        }
        this.manager = manager;
    }

    public List<Employee> getEmployees() {
        return Collections.unmodifiableList(new ArrayList<>(employees));
    }

    @Override
    public String toString() {
        String managerName = manager == null ? "не назначен" : manager.getName();
        String employeeNames = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        return "Отдел " + name + ", начальник: " + managerName
                + ", сотрудники: " + (employeeNames.isEmpty() ? "нет" : employeeNames);
    }
}
