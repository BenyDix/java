import java.util.List;
import java.util.Objects;

public class Employee {
    private final String name;
    private final Department department;

    public Employee(String name, Department department) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя сотрудника не должно быть пустым.");
        }
        this.name = name.trim();
        this.department = Objects.requireNonNull(department, "Отдел не должен быть пустым.");
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public List<Employee> getDepartmentEmployees() {
        return department.getEmployees();
    }

    @Override
    public String toString() {
        Employee manager = department.getManager();
        if (manager == this) {
            return name + " начальник отдела " + department.getName();
        }
        if (manager == null) {
            return name + " работает в отделе " + department.getName()
                    + ", начальник которого не назначен";
        }
        return name + " работает в отделе " + department.getName()
                + ", начальник которого " + manager.getName();
    }
}
