package meatshop;

/**
 * A delivery order. Products are added by weight; the total grows.
 */
public class Order {

    private static final double FREE_DELIVERY_FROM = 15000;
    private static final double DELIVERY_FEE = 1000;

    private int orderId;
    private String address;
    private double totalAmount;
    private boolean delivered;

    public Order() {
        this.orderId = 0;
        this.address = "not set";
        this.totalAmount = 0;
        this.delivered = false;
    }

    public Order(int orderId, String address, double totalAmount, boolean delivered) {
        setOrderId(orderId);
        setAddress(address);
        setTotalAmount(totalAmount);
        this.delivered = delivered;
    }

    // ---------- business methods ----------

    /** Sells the product and adds its price to the order. Returns true on success. */
    public boolean addItem(Product product, double kg) {
        if (this.delivered) {
            System.out.println("! Order #" + orderId + " is already delivered.");
            return false;
        }
        if (!product.sell(kg)) {
            System.out.println("! Not enough " + product.getName() + " in stock.");
            return false;
        }
        this.totalAmount += product.calculatePrice(kg);
        return true;
    }

    /** Delivery is free for orders from 15 000 tg. */
    public double getDeliveryFee() {
        if (this.totalAmount >= FREE_DELIVERY_FROM) {
            return 0;
        }
        return DELIVERY_FEE;
    }

    /** Final price: goods minus customer discount plus delivery. */
    public double getFinalPrice(Customer customer) {
        double discount = this.totalAmount * customer.getDiscountPercent() / 100.0;
        return this.totalAmount - discount + getDeliveryFee();
    }

    public void markDelivered() {
        this.delivered = true;
    }

    public String getInfo() {
        return String.format("Order #%d | %s | goods: %.0f tg | delivery: %.0f tg | %s",
                orderId, address, totalAmount, getDeliveryFee(),
                delivered ? "DELIVERED" : "in progress");
    }

    // ---------- getters & setters ----------

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        if (orderId <= 0) {
            System.out.println("! Order id must be positive. Set to 0.");
            this.orderId = 0;
        } else {
            this.orderId = orderId;
        }
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.isBlank()) {
            this.address = "not set";
        } else {
            this.address = address.trim();
        }
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        if (totalAmount < 0) {
            System.out.println("! Total cannot be negative. Value ignored.");
        } else {
            this.totalAmount = totalAmount;
        }
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }
}
