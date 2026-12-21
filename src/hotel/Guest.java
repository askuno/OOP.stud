package hotel;

public class Guest {

    private String name;
    private int age;
    private int bonusPoints;

    // no-argument constructor
    public Guest() {
        this.name = "Unknown";
        this.age = 18;
        this.bonusPoints = 0;
    }

    // parameterized constructor
    public Guest(String name, int age, int bonusPoints) {
        this.name = name;
        setAge(age);
        this.bonusPoints = bonusPoints;
    }

    // returns a value: discount in percent
    public int getDiscount() {
        if (bonusPoints >= 1000) {
            return 10;
        } else if (bonusPoints >= 500) {
            return 5;
        } else {
            return 0;
        }
    }

    // changes the state: adds bonus points
    public void addBonusPoints(int points) {
        if (points > 0) {
            bonusPoints = bonusPoints + points;
        }
    }

    public void printInfo() {
        System.out.println("Guest: " + name + " | age: " + age
                + " | bonus points: " + bonusPoints + " | discount: " + getDiscount() + "%");
    }

    // getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    // setter with validation: only adults can book a room
    public void setAge(int age) {
        if (age >= 18 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Error: guest must be 18 or older!");
            this.age = 18;
        }
    }

    public int getBonusPoints() {
        return bonusPoints;
    }

    public void setBonusPoints(int bonusPoints) {
        this.bonusPoints = bonusPoints;
    }
}
