import java.math.BigDecimal;

public class Room {
    private int roomNumber;
    private int numberOfBeds;
    private BigDecimal price;
    private boolean hasBalcony;
    private boolean isSea;

    public Room(int roomNumber, int numberOfBeds, BigDecimal price, boolean hasBalcony, boolean isSea) {
        this.roomNumber = roomNumber;
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.hasBalcony = hasBalcony;
        this.isSea = isSea;
    }


    public int getRoomNumber() {
        return roomNumber;
    }


    public int getNumberOfBeds() {
        return numberOfBeds;
    }


    public BigDecimal getPrice() {
        return price;
    }

    public boolean isSea() {
        return isSea;
    }

    public boolean isHasBalcony() {
        return hasBalcony;
    }

}
