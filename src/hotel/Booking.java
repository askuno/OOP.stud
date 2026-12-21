package hotel;

public class Booking {
    private int id;
    private int nights;
    private double total;
    private boolean paid;

    public Booking() {
        this.id = 0;
        this.nights = 1;
        this.total = 0;
        this.paid = false;
    }

    public Booking(int id, int nights, double total, boolean paid) {
        this.id = id;
        this.nights = nights;
        this.total = total;
        this.paid = paid;
    }

    public double getTotalWithTax() {
        return total + total * 0.03;
    }

    public void pay() {
        if (paid) {
            System.out.println("Booking " + id + " is already paid");
        } else {
            paid = true;
            System.out.println("Booking " + id + " is paid");
        }
    }

    public void printInfo() {
        System.out.println("Booking " + id + ", nights " + nights + ", total " + total + " tg, paid: " + paid);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNights() {
        return nights;
    }

    public void setNights(int nights) {
        this.nights = nights;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
