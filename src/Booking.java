import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private Room room;
    private Guest booker;
    private LocalDate bookingFrom;
    private LocalDate bookingTo;
    private StayType stayType;
    private List<Guest> guests = new ArrayList<>();


   // DateTimeFormatter mujFormatovac = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public Booking(Room room, Guest booker, LocalDate bookingFrom, LocalDate bookingTo, StayType stayType, List<Guest> guests) {
        this.room = room;
        this.booker = booker;
        this.bookingFrom = bookingFrom;
        this.bookingTo = bookingTo;
        this.stayType = stayType;
        this.guests = guests;
    }


    public Guest getBooker() {
        return booker;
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

    public void setBooker(Guest booker) {
        this.booker = booker;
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

    // pocet hostu na rezervaci
    public int getGuestsCount() {
        return guests.size();
    }

    public int getBookingLength() {
        // počet nocí pro danou rezervaci
        long lengthLong = ChronoUnit.DAYS.between(bookingFrom, bookingTo);
        // hodnotu typu long prevedu na int
        int  length = (int) lengthLong + 1;
        return length;
    }

    public BigDecimal getTotalPrice() {
        // cena rezervace, pocet dni * cena za noc
        // prevedu int na decimal
        BigDecimal length = BigDecimal.valueOf(getBookingLength());
        // nasobeni pomoci multiply, * pro Bigdecimal nefunguje
        BigDecimal totalPrice = room.getPrice().multiply(length);
        return totalPrice;
    }

    public String getPrintFormat(char typ) {
        // priprava vypisu
        DateTimeFormatter mujFormatovac = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String printString = bookingFrom.format(mujFormatovac) + " až " + bookingTo.format(mujFormatovac)
                + ": " + booker.toString()
                + " [ " + getGuestsCount() + ", " + room.decodeIsSea() + " ]"
                + " za " + getTotalPrice() + " Kč";
        if (typ == 'L') {
            printString = printString + ("  ( balkon:  "+ room.decodeHasBalcony()
                    + ", pobyt: " +stayType.name()
                    + ", počet lůžek: " + room.getNumberOfBeds()
                    + " )");
            }

        return printString;
    }

    public void getFormattedSummary() {
        // priprava vypisu

        System.out.println(getPrintFormat(' '));
    }

    public void getFormattedSummaryLong() {
        // priprava vypisu dopl.
        System.out.println(getPrintFormat('L'));

    }


}


