package hotel;

public class Room {
    private static int count = 0;

    private int number;
    private String type;
    private double price;
    private boolean free;

    public Room() {
        this.number = 0;
        this.type = "Standard";
        this.price = 0;
        this.free = true;
        count++;
    }

    public Room(int number, String type, double price, boolean free) {
        this.number = number;
        this.type = type;
        setPrice(price);
        this.free = free;
        count++;
    }

    public double calculateCost(int nights) {
        return price * nights;
    }

    public void book() {
        if (free) {
            free = false;
            System.out.println("Room " + number + " is booked");
        } else {
            System.out.println("Room " + number + " is already booked");
        }
    }

    public void printInfo() {
        System.out.println("Room " + number + ", " + type + ", " + price + " tg, free: " + free);
    }

    public static int getCount() {
        return count;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative");
        }
    }

    public boolean isFree() {
        return free;
    }

    public void setFree(boolean free) {
        this.free = free;
    }
}
