import javax.naming.CompositeName;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Booking> bookingList = new ArrayList<>(mujpokus());
        BookingManager manager = new BookingManager(bookingList);

        System.out.println("Počet rezervací:" +bookingList.size());

        for (int i = 0; i < bookingList.size(); i++) {
            System.out.print("manager.getStayTypeBooking(i):" + manager.getStayTypeBooking(i));

            System.out.println(" Od:"+manager.getDateFromBooking(i)+ " Do: " + manager.getDateToBooking(i));
        }
        System.out.println("Celkový počet pracovních rezervací: "+manager.getNumberOfWorkingBookings());

        System.out.println("Průměrný počet hostů na rezervaci: "+manager.getAverageGuests());

        System.out.println("Statistiky hostů: ");

        System.out.println("Tisk prvních 15 rezervací" +manager.getTopNHolidayBookings(15));


    }

        public static List<Booking> mujpokus() {

            StayType pracovni = StayType.pracovni;
            StayType rekreacni = StayType.rekreacni;

            // část hosté
            Guest host1 = new Guest("Karel", "Dvořák", LocalDate.of(1990, 5, 15));
            Guest host2 = new Guest("Karel", "Dvořák", LocalDate.of(1979, 1, 3));
            Guest host3 = new Guest("Karolína", "Tmavá", LocalDate.of(2000, 1, 1));
            Guest host4 = new Guest("Klient", "Fyzioterapie");

            List<Guest> guestList1 = new ArrayList<>();
            guestList1.add(host1);
            List<Guest> guestList2 = new ArrayList<>();
            guestList2.add(host2);
            List<Guest> guestList3 = new ArrayList<>();
            guestList3.add(host3);
            guestList3.add(host1);
            List<Guest> guestList4 = new ArrayList<>();
            guestList4.add(host4);


            // část pokoje
            Room room1 = new Room(1, 1, new BigDecimal("1000"), true, true);
            Room room2 = new Room(2, 1, new BigDecimal("1000"), true, true);
            Room room3 = new Room(3, 3, new BigDecimal("2400"), false, true);


            //část booking, vytvorim seznam rezervaci
            List<Booking> bookingList = new ArrayList<>();

            bookingList.add(new Booking(room3, host1,
                    LocalDate.of(2023, 6, 1),
                    LocalDate.of(2023, 6, 7), pracovni, guestList1));

            bookingList.add(new Booking(room2, host2,
                    LocalDate.of(2023, 7, 18),
                    LocalDate.of(2023, 7, 21), rekreacni, guestList2));

            bookingList.add(new Booking(room3, host3,
                    LocalDate.of(2023, 8, 1),
                    LocalDate.of(2023, 8, 31), pracovni, guestList3));

            LocalDate date_od = LocalDate.of(2023, 8, 1);
            LocalDate date_do = date_od.plusDays(1);

            while (date_do.isBefore(LocalDate.of(2023, 9, 1))) {
                bookingList.add(new Booking(room2, host2, date_od, date_do, rekreacni, guestList4));
                date_od = date_do.plusDays(1);
                date_do = date_od.plusDays(1);
            }
            return bookingList;
    }

}


