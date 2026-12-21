package hotel;

public class Room {

    // static field - one for the whole class, counts all created rooms
    private static int roomCount = 0;

    private int roomNumber;
    private String type;
    private double pricePerNight;
    private boolean available;

    // no-argument constructor
    public Room() {
        this.roomNumber = 0;
        this.type = "Standard";
        this.pricePerNight = 0;
        this.available = true;
        roomCount++;
    }

    // parameterized constructor
    public Room(int roomNumber, String type, double pricePerNight, boolean available) {
        this.roomNumber = roomNumber;
        this.type = type;
        setPricePerNight(pricePerNight);
        this.available = available;
        roomCount++;
    }

    // returns a value: price for several nights
    public double calculateCost(int nights) {
        return pricePerNight * nights;
    }

    // changes the state: room becomes occupied
    public void bookRoom() {
        if (available) {
            available = false;
            System.out.println("Room " + roomNumber + " is booked.");
        } else {
            System.out.println("Room " + roomNumber + " is already occupied!");
        }
    }

    // changes the state: room becomes free again
    public void freeRoom() {
        available = true;
        System.out.println("Room " + roomNumber + " is free now.");
    }

    public void printInfo() {
        String status;
        if (available) {
            status = "free";
        } else {
            status = "occupied";
        }
        System.out.println("Room " + roomNumber + " | " + type + " | "
                + pricePerNight + " tg per night | " + status);
    }

    // static method
    public static int getRoomCount() {
        return roomCount;
    }

    // getters and setters
    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    // setter with validation
    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight >= 0) {
            this.pricePerNight = pricePerNight;
        } else {
            System.out.println("Error: price cannot be negative!");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
