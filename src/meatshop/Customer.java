package meatshop;

/**
 * A customer of the delivery service. Earns bonus points for purchases.
 */
public class Customer {

    private String name;
    private String phone;
    private int bonusPoints;
    private boolean vip;

    public Customer() {
        this.name = "Guest";
        this.phone = "not set";
        this.bonusPoints = 0;
        this.vip = false;
    }

    public Customer(String name, String phone, int bonusPoints, boolean vip) {
        setName(name);
        setPhone(phone);
        setBonusPoints(bonusPoints);
        this.vip = vip;
    }

    // ---------- business methods ----------

    /** Discount in percent depending on VIP status and bonus points. */
    public int getDiscountPercent() {
        if (this.vip) {
            return 10;
        } else if (this.bonusPoints >= 500) {
            return 5;
        }
        return 0;
    }

    /** 1 bonus point for every 100 tg spent. */
    public void addBonusForPurchase(double amount) {
        if (amount > 0) {
            this.bonusPoints += (int) (amount / 100);
        }
    }

    /** Customer becomes VIP once they collect 1000+ points. */
    public void upgradeToVipIfEligible() {
        if (!this.vip && this.bonusPoints >= 1000) {
            this.vip = true;
        }
    }

    public String getInfo() {
        return String.format("%-10s %-14s bonus: %5d | VIP: %-3s | discount: %d%%",
                name, phone, bonusPoints, vip ? "yes" : "no", getDiscountPercent());
    }

    // ---------- getters & setters ----------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            this.name = "Guest";
        } else {
            this.name = name.trim();
        }
    }

    public String getPhone() {
        return phone;
    }

    /** Accepts Kazakhstan numbers like +77011234567. */
    public void setPhone(String phone) {
        if (phone != null && phone.matches("\\+7\\d{10}")) {
            this.phone = phone;
        } else {
            System.out.println("! Invalid phone \"" + phone + "\". Format: +7XXXXXXXXXX");
            this.phone = "not set";
        }
    }

    public int getBonusPoints() {
        return bonusPoints;
    }

    public void setBonusPoints(int bonusPoints) {
        if (bonusPoints < 0) {
            System.out.println("! Bonus points cannot be negative. Set to 0.");
            this.bonusPoints = 0;
        } else {
            this.bonusPoints = bonusPoints;
        }
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }
}
