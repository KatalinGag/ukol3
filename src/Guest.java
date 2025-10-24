import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Guest {
    private String name;
    private String surname;
    private LocalDate dateOfBirth;

    public Guest(String name, String surname) {
        this(name, surname, LocalDate.of(2001, 1, 1));
    }


    public Guest(String name, String surname, LocalDate dateOfBirth) {
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    @Override
    public String toString() {
        DateTimeFormatter mujFormatovac = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String guestTisk = name + " " + surname + " "  + dateOfBirth.format(mujFormatovac);
        return guestTisk;
    }
}
