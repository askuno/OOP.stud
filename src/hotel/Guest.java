package hotel;

public class Guest {
    private String name;
    private int age;
    private int bonus;

    public Guest() {
        this.name = "Unknown";
        this.age = 18;
        this.bonus = 0;
    }

    public Guest(String name, int age, int bonus) {
        this.name = name;
        setAge(age);
        this.bonus = bonus;
    }

    public int getDiscount() {
        if (bonus >= 500) {
            return 10;
        } else {
            return 0;
        }
    }

    public void addBonus(int points) {
        bonus = bonus + points;
    }

    public void printInfo() {
        System.out.println("Guest " + name + ", age " + age + ", bonus " + bonus);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        } else {
            System.out.println("Guest must be 18 or older");
            this.age = 18;
        }
    }

    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }
}
