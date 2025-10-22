import java.time.LocalDate;

public class Guest {
    private String name;
    private String surname;
    private LocalDate dateOfBirth;

    public Guest(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.dateOfBirth = LocalDate.of(2001, 1, 1);
    }

    public Guest(String name, String surname, LocalDate dateOfBirth) {
        new Guest(name, surname);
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

}
