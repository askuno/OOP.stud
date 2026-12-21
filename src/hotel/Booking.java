package hotel;

public class Booking {

    private int bookingId;
    private int nights;
    private double totalPrice;
    private boolean paid;

    // no-argument constructor
    public Booking() {
        this.bookingId = 0;
        this.nights = 1;
        this.totalPrice = 0;
        this.paid = false;
    }

    // parameterized constructor
    public Booking(int bookingId, int nights, double totalPrice, boolean paid) {
        this.bookingId = bookingId;
        setNights(nights);
        this.totalPrice = totalPrice;
        this.paid = paid;
    }

    // returns a value: price with 3% city tax
    public double getPriceWithTax() {
        return totalPrice + totalPrice * 0.03;
    }

    // changes the state: booking becomes paid
    public void pay() {
        if (paid) {
            System.out.println("Booking #" + bookingId + " is already paid.");
        } else {
            paid = true;
            System.out.println("Booking #" + bookingId + " is paid. Thank you!");
        }
    }

    // changes the state: guest stays longer
    public void extendStay(int extraNights, double pricePerNight) {
        if (extraNights > 0) {
            nights = nights + extraNights;
            totalPrice = totalPrice + extraNights * pricePerNight;
        }
    }

    public void printInfo() {
        String status;
        if (paid) {
            status = "paid";
        } else {
            status = "not paid";
        }
        System.out.println("Booking #" + bookingId + " | nights: " + nights
                + " | price: " + totalPrice + " tg | " + status);
    }

    // getters and setters
    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getNights() {
        return nights;
    }

    // setter with validation
    public void setNights(int nights) {
        if (nights > 0) {
            this.nights = nights;
        } else {
            System.out.println("Error: number of nights must be at least 1!");
            this.nights = 1;
        }
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
