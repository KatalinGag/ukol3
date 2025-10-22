import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // část hosté
        Guest hostA = new Guest("Adéla", "Malíková", LocalDate.of(1993, 3, 13));
        Guest hostJ = new Guest("Jan", "Dvořáček", LocalDate.of(1995, 5, 5));
        hostJ.setDateOfBirth(LocalDate.of(1995, 4, 5));
        System.out.println(hostJ.getName() + " " + hostJ.getSurname() + " (" + hostJ.getDateOfBirth() + ")");

        // část pokoje, rovnou vytvorim seznam pokojů
        List<Room> roomList = new ArrayList<>();
        roomList.add(new Room(1, 1, new BigDecimal("1000"), true, true));
        roomList.add(new Room(2, 1, new BigDecimal("1000"), true, true));
        roomList.add(new Room(3, 3, new BigDecimal("2400"), false, true));

        //část booking, zkusím seznam v seznamu
        List<Booking> bookingList = new ArrayList<>();

        Booking booking1 = new Booking(roomList.getFirst(), LocalDate.of(2021, 7, 19), LocalDate.of(2021, 7, 26));
        booking1.addGuest(hostA);
        bookingList.add(booking1);


        Booking booking2 = new Booking(roomList.get(2), LocalDate.of(2021, 9, 1), LocalDate.of(2021, 9, 14));
        booking2.addGuest(hostA);
        booking2.addGuest(hostJ);
        bookingList.add(booking2);

        for ( Booking host : bookingList) {

            //vraci ident. pokoje a hosta, ne cislo a jmeno
            //System.out.println(b.getRoom() + " " + host.getBookingFrom() + " " + host.getBookingTo() + " " + host.getGuests());
            Room room = host.getRoom();
            List<Guest> guestList = host.getGuests();

            System.out.println("Pokoj č." + room.getRoomNumber() + " Počet lůžek " + room.getNumberOfBeds()
                    + " Cena/noc " + room.getPrice() + "Kč " + " Balkón " + room.isHasBalcony()
                    + " Výhled na moře " + room.isSea()
                    + " Rezervace: "+ host.getBookingFrom() + " - " + host.getBookingTo());

            // nove pres override
            //for (Guest d : guestList) {
            //    System.out.println("Host: " + d.getName()+ " "+ d.getSurname() + " Dat.nar. " + d.getDateOfBirth());

            guestList.forEach(System.out::println);
            }
        }

    }
