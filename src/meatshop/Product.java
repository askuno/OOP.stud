package meatshop;

/**
 * A meat product sold in the shop (beef, lamb, chicken, dumplings...).
 */
public class Product {

    // static field: shared by all Product objects
    private static int totalProducts = 0;

    // instance attributes
    private String name;
    private double pricePerKg;
    private double stockKg;
    private boolean frozen;

    public Product() {
        this.name = "Unknown";
        this.pricePerKg = 0;
        this.stockKg = 0;
        this.frozen = false;
        totalProducts++;
    }

    public Product(String name, double pricePerKg, double stockKg, boolean frozen) {
        setName(name);
        setPricePerKg(pricePerKg);
        setStockKg(stockKg);
        this.frozen = frozen;
        totalProducts++;
    }

    // ---------- business methods ----------

    /** Returns the price for the given weight (does not change the object). */
    public double calculatePrice(double kg) {
        if (kg <= 0) {
            return 0;
        }
        return kg * this.pricePerKg;
    }

    /** Sells kg of product: reduces stock. Returns true if there was enough. */
    public boolean sell(double kg) {
        if (kg <= 0 || kg > this.stockKg) {
            return false;
        }
        this.stockKg -= kg;
        return true;
    }

    /** Adds kg of product to the stock. */
    public void restock(double kg) {
        if (kg > 0) {
            this.stockKg += kg;
        }
    }

    public boolean isInStock() {
        return this.stockKg > 0;
    }

    public String getInfo() {
        return String.format("%-18s %8.0f tg/kg | stock: %6.2f kg | %s",
                name, pricePerKg, stockKg, frozen ? "frozen" : "fresh");
    }

    // ---------- static method ----------

    public static int getTotalProducts() {
        return totalProducts;
    }

    // ---------- getters & setters ----------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("! Name cannot be empty. Set to \"Unknown\".");
            this.name = "Unknown";
        } else {
            this.name = name.trim();
        }
    }

    public double getPricePerKg() {
        return pricePerKg;
    }

    public void setPricePerKg(double pricePerKg) {
        if (pricePerKg < 0) {
            System.out.println("! Price cannot be negative. Value ignored.");
        } else {
            this.pricePerKg = pricePerKg;
        }
    }

    public double getStockKg() {
        return stockKg;
    }

    public void setStockKg(double stockKg) {
        if (stockKg < 0) {
            System.out.println("! Stock cannot be negative. Value ignored.");
        } else {
            this.stockKg = stockKg;
        }
    }

    public boolean isFrozen() {
        return frozen;
    }

    public void setFrozen(boolean frozen) {
        this.frozen = frozen;
    }
}
