import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private Room room;
    private Guest questBooking;
    private LocalDate bookingFrom;
    private LocalDate bookingTo;
    private StayType stayType;
    private List<Guest> guests = new ArrayList<>();


    public Booking(Room room, Guest questBooking, LocalDate bookingFrom, LocalDate bookingTo, StayType stayType, List<Guest> guests) {
        this.room = room;
        this.questBooking = questBooking;
        this.bookingFrom = bookingFrom;
        this.bookingTo = bookingTo;
        this.stayType = stayType;
        this.guests = guests;
    }

    public Guest getQuestBooking() {
        return questBooking;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getBookingFrom() {
        return bookingFrom;
    }

    public void setBookingFrom(LocalDate bookingFrom) {
        this.bookingFrom = bookingFrom;
    }

    public LocalDate getBookingTo() {
        return bookingTo;
    }

    public void setBookingTo(LocalDate bookingTo) {
        this.bookingTo = bookingTo;
    }

    public void setQuestBooking(Guest questBooking) {
        this.questBooking = questBooking;
    }

    public StayType getStayType() {
        return stayType;
    }

    public void setStayType(StayType stayType) {
        this.stayType = stayType;
    }

    public List<Guest> getGuests() {
        return guests;
    }

    public void setGuests(List<Guest> guests) {
        this.guests = guests;
    }

    public void addGuest(Guest guest) {
        guests.add(guest);
    }

    public int getGuestsCount() {
        return this.guests.size();
    }

    public int getBookingLength() {
        // počet nocí pro danou rezervaci
        long lengthLong = ChronoUnit.DAYS.between(this.bookingFrom, this.bookingTo);
        // hodnotu typu long prevedu na int
        int  length = (int) lengthLong + 1;
        return length;
    }

    public BigDecimal getTotalPrice() {
        // cena rezervace, pocet dni * cena za noc
        // prevedu int na decimal
        BigDecimal length = BigDecimal.valueOf(this.getBookingLength());
        // nasobeni pomoci multiply, * pro Bigdecimal nefunguje
        BigDecimal totalPrice = this.room.getPrice().multiply(length);
        return totalPrice;
    }

    public void



}