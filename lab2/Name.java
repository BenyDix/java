public class Name {
    private String surname;
    private String firstName;
    private String patronymic;

    public Name(String firstName) {
        setParts(null, firstName, null);
    }

    public Name(String surname, String firstName) {
        setParts(surname, firstName, null);
    }

    public Name(String surname, String firstName, String patronymic) {
        setParts(surname, firstName, patronymic);
    }

    private void setParts(String surname, String firstName, String patronymic) {
        if (surname == null || surname.trim().isEmpty()) {
            this.surname = null;
        } else {
            this.surname = surname.trim();
        }

        if (firstName == null || firstName.trim().isEmpty()) {
            this.firstName = null;
        } else {
            this.firstName = firstName.trim();
        }

        if (patronymic == null || patronymic.trim().isEmpty()) {
            this.patronymic = null;
        } else {
            this.patronymic = patronymic.trim();
        }

        if (this.surname == null && this.firstName == null
                && this.patronymic == null) {
            throw new IllegalArgumentException(
                    "Нужно указать хотя бы одну часть имени.");
        }
    }

    @Override
    public String toString() {
        String result = "";

        if (surname != null) {
            result = surname;
        }

        if (firstName != null) {
            if (!result.isEmpty()) {
                result += " ";
            }
            result += firstName;
        }

        if (patronymic != null) {
            if (!result.isEmpty()) {
                result += " ";
            }
            result += patronymic;
        }

        return result;
    }
}
