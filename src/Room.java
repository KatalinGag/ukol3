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

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isHasBalcony() {
        return hasBalcony;
    }

    public void setHasBalcony(boolean hasBalcony) {
        this.hasBalcony = hasBalcony;
    }

    public boolean isSea() {
        return isSea;
    }

    public void setSea(boolean sea) {
        isSea = sea;
    }

    public String decodeIsSea() {
        String hodnota = "Ne";
        if (isSea == true) {
            hodnota = "Ano";
        }
        return hodnota;
    }

    public String decodeHasBalcony() {
        String hodnota = "Ne";
        if (isSea == true) {
            hodnota = "Ano";
        }
        return hodnota;
    }



}
