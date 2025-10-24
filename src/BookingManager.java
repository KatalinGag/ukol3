import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {
    private List<Booking> bookings = new ArrayList<>();

    public BookingManager(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void addBooking(Booking booking)  {
        bookings.add(booking);
    }

    public Booking getBooking(int ind) {
        return bookings.get(ind);
    }

    public void clearBookings() {
        // vymazani rezervaci
        int count = bookings.size();
        while (count > 0) {
            bookings.removeFirst();
            count--;
        }
    }

    public StayType getStayTypeBooking(int ind) {
           return getBooking(ind).getStayType();
    }

    public LocalDate getDateFromBooking(int ind) {
        return getBooking(ind).getBookingFrom();
    }
    public LocalDate getDateToBooking(int ind) {
        return getBooking(ind).getBookingTo();
    }

    public int getNumberOfWorkingBookings() {
        // pocet pracovnich rezervaci
        int count = 0;
        int size  = bookings.size();

        for (int i = 0; i < size; i++) {
            if (getStayTypeBooking(i)==StayType.pracovni) {count++;
            }
        }
        return count;
    }

    public double getAverageGuests() {
        // prumer hostu na rezervaci
        int count= 0;
        for (Booking booking : bookings) {
            count += booking.getGuestsCount();
        }

        if (count != 0 && !bookings.isEmpty()) {
            return (double) count/bookings.size();
        }
        else
            {
            return 0;
            }
    }

    public List<Booking> getTopNHolidayBookings(int size) {
        // vyberL prnich size rezervaci do seznamu
        int count = 0;
        List<Booking> bookings1 = new ArrayList<>();

        if (bookings.size() < size) {
            size = bookings.size();
        }

        for (Booking booking : bookings) {

             if (count < size)  {
                 if (booking.getStayType()==StayType.rekreacni) {
                     bookings1.add(booking);
                     count++;
                 }
             }
        }
        return bookings1;

    }

    public void printGuestStatistics() {
        int count1 = 0;
        int count2 = 0;
        int count  = 0;

        for (Booking booking : bookings) {
            switch (booking.getGuestsCount()) {
               case 1: count1++; break;
               case 2: count2++; break;
               default: count++; break;
            }
        }
        System.out.println("Celkový počet rezervací s jedním hostem: "+count1);
        System.out.println("Celkový počet rezervací se dvěma hosty: "+count2);
        System.out.println("Celkový celkový počet rezervací s více než dvěma hosty: "+count);

    }

    public int getSize() {
        return bookings.size();
    }

}


