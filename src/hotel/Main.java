package hotel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== 1. Rooms =====");
        Room room1 = new Room(101, "Standard", 25000, true);
        Room room2 = new Room(205, "Deluxe", 40000, true);
        Room room3 = new Room();   // no-argument constructor
        room1.printInfo();
        room2.printInfo();
        room3.printInfo();

        System.out.println();
        System.out.println("===== 2. Guest from keyboard =====");
        System.out.print("Enter guest name: ");
        String name = scanner.nextLine();
        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        System.out.print("Enter bonus points: ");
        int points = scanner.nextInt();
        Guest guest1 = new Guest(name, age, points);
        guest1.printInfo();

        Guest guest2 = new Guest();   // no-argument constructor
        guest2.printInfo();

        System.out.println();
        System.out.println("===== 3. Getters and setters =====");
        System.out.print("Before: ");
        room3.printInfo();
        room3.setRoomNumber(310);
        room3.setType("Suite");
        room3.setPricePerNight(70000);
        System.out.print("After:  ");
        room3.printInfo();
        room3.setPricePerNight(-100);   // validation
        System.out.println("Room 310 price: " + room3.getPricePerNight());

        System.out.print("Before: ");
        guest2.printInfo();
        guest2.setName("Aruzhan");
        guest2.setAge(15);              // validation
        guest2.setAge(20);
        guest2.setBonusPoints(600);
        System.out.print("After:  ");
        guest2.printInfo();

        System.out.println();
        System.out.println("===== 4. Room methods =====");
        System.out.println("3 nights in room 205 cost: " + room2.calculateCost(3) + " tg");
        room2.bookRoom();
        room2.bookRoom();   // already occupied
        room2.printInfo();
        room2.freeRoom();

        System.out.println();
        System.out.println("===== 5. Guest methods =====");
        System.out.println(guest2.getName() + "'s discount: " + guest2.getDiscount() + "%");
        guest2.addBonusPoints(500);
        guest2.printInfo();

        System.out.println();
        System.out.println("===== 6. Booking methods =====");
        Booking booking1 = new Booking(1, 2, room1.calculateCost(2), false);
        Booking booking2 = new Booking();   // no-argument constructor
        booking1.printInfo();
        booking2.printInfo();
        System.out.println("Price with tax: " + booking1.getPriceWithTax() + " tg");
        booking1.extendStay(1, room1.getPricePerNight());
        booking1.printInfo();
        booking1.pay();
        booking1.pay();     // already paid
        booking1.printInfo();

        System.out.println();
        System.out.println("===== 7. Array of rooms =====");
        Room[] rooms = {room1, room2, room3};
        int freeCount = 0;
        for (int i = 0; i < rooms.length; i++) {
            rooms[i].printInfo();
            if (rooms[i].isAvailable()) {
                freeCount++;
            }
        }
        System.out.println("Free rooms: " + freeCount + " of " + rooms.length);

        System.out.println();
        System.out.println("===== 8. Static method =====");
        System.out.println("Total rooms created: " + Room.getRoomCount());

        scanner.close();
    }
}
