import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // část hosté
        Guest host1 = new Guest("Karel", "Dvořák", LocalDate.of(1990, 5, 15));
        Guest host2 = new Guest("Karel", "Dvořák", LocalDate.of(1979, 1, 3));
        Guest host3 = new Guest("Karolína","Tmavá",LocalDate.of(2000, 1, 1));
        Guest host4 = new Guest("Klient","Fyzioterapie");


        // část pokoje
        Room room1 = new Room(1, 1, new BigDecimal("1000"), true, true);
        Room room2 = new Room(2, 1, new BigDecimal("1000"), true, true);
        Room room3 = new Room(3, 3, new BigDecimal("2400"), false, true);


        //část booking, vytvorim seznam rezervaci
        List<Booking> bookingList = new ArrayList<>();
        List<Guest> guestList = new ArrayList<>();

        guestList.add(host1);
        bookingList.add(new Booking(room3, host1,
                LocalDate.of(2023, 6, 1),
                LocalDate.of(2023, 6, 7),StayType.rekreacni, guestList));

        guestList.remove(host1);
        guestList.add(host2);
        bookingList.add(new Booking(room2, host2,
                LocalDate.of(2023, 7, 18),
                LocalDate.of(2023, 7, 21),StayType.rekreacni, guestList));

        guestList.remove(host2);
        guestList.add(host3);
        guestList.add(host1);

        Booking booking = new Booking(room3, host3,
                LocalDate.of(2023, 8, 1),
                LocalDate.of(2023, 8, 31),StayType.pracovni, guestList);

        LocalDate date_od = LocalDate.of(2023, 8, 1);
        LocalDate date_do = date_od;

        guestList.remove(host1);
        guestList.remove(host3);
        guestList.add(host4);

        for (int i = 0; i<10; i++) {
            date_do = date_od.plusDays(1);
            bookingList.add(new Booking(room2, host2, date_od, date_do, StayType.rekreacni, guestList));
            date_od = date_do.plusDays(1);

        }


    }












}

