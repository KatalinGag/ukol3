import java.math.BigDecimal;

public class Room {
    private int roomNumber;
    private int numberOfBeds;
    private BigDecimal price;
    private boolean isBalcony;
    private boolean isSea;

    public Room(int roomNumber, int numberOfBeds, BigDecimal price, boolean isBalcony, boolean isSea) {
        this.roomNumber = roomNumber;
        this.numberOfBeds = numberOfBeds;
        this.price = price;
        this.isBalcony = isBalcony;
        this.isSea = isSea;
    }

    public Room() {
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

    public boolean isBalcony() {
        return isBalcony;
    }

}
