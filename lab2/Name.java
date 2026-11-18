import java.util.ArrayList;
import java.util.List;

public class Name {
    private final String surname;
    private final String firstName;
    private final String patronymic;

    public Name(String surname, String firstName, String patronymic) {
        this.surname = normalize(surname);
        this.firstName = normalize(firstName);
        this.patronymic = normalize(patronymic);

        if (this.surname == null && this.firstName == null && this.patronymic == null) {
            throw new IllegalArgumentException("Нужно указать хотя бы одну часть имени.");
        }
    }

    private static String normalize(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return value.trim();
    }

    @Override
    public String toString() {
        List<String> parts = new ArrayList<>();
        if (surname != null) parts.add(surname);
        if (firstName != null) parts.add(firstName);
        if (patronymic != null) parts.add(patronymic);
        return String.join(" ", parts);
    }
}
