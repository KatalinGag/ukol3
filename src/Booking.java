import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private Room room;
    private LocalDate bookingFrom;
    private LocalDate bookingTo;
    private List<Guest> guests = new ArrayList<>();


    public Booking(Room room, LocalDate bookingFrom, LocalDate bookingTo) {
        this.room = room;
        this.bookingFrom = bookingFrom;
        this.bookingTo = bookingTo;
    }

    public Booking(Room room, LocalDate bookingFrom, LocalDate bookingTo, List<Guest> guests) {
        this.room = room;
        this.bookingFrom = bookingFrom;
        this.bookingTo = bookingTo;
        this.guests = guests;
    }

    public void addGuest(Guest guest) {
        guests.add(guest);
    }

    public List<Guest> getGuests() {
        return guests;
    }


    public Room getRoom() {
        return room;
    }

    public LocalDate getBookingFrom() {
        return bookingFrom;
    }

    public LocalDate getBookingTo() {
        return bookingTo;
    }


}
