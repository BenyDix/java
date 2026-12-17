import java.util.ArrayList;

public class Employee {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Имя сотрудника не должно быть пустым.");
        }

        if (department == null) {
            throw new IllegalArgumentException(
                    "Отдел не должен быть пустым.");
        }

        this.name = name.trim();
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public ArrayList<Employee> getDepartmentEmployees() {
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
