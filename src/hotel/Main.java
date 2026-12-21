package hotel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Room room1 = new Room(101, "Standard", 25000, true);
        Room room2 = new Room(202, "Deluxe", 40000, true);
        Room room3 = new Room();
        room1.printInfo();
        room2.printInfo();
        room3.printInfo();

        System.out.print("Enter guest name: ");
        String name = scanner.nextLine();
        System.out.print("Enter guest age: ");
        int age = scanner.nextInt();
        Guest guest1 = new Guest(name, age, 0);
        Guest guest2 = new Guest();
        guest1.printInfo();
        guest2.printInfo();

        System.out.println("\nBefore:");
        room3.printInfo();
        room3.setNumber(303);
        room3.setType("Suite");
        room3.setPrice(70000);
        room3.setPrice(-100);
        System.out.println("After:");
        room3.printInfo();

        System.out.println("\nRoom methods:");
        System.out.println("3 nights in room 202: " + room2.calculateCost(3) + " tg");
        room2.book();
        room2.book();

        System.out.println("\nGuest methods:");
        System.out.println("Discount: " + guest1.getDiscount() + "%");
        guest1.addBonus(600);
        guest1.printInfo();
        System.out.println("Discount: " + guest1.getDiscount() + "%");

        System.out.println("\nBooking methods:");
        Booking booking1 = new Booking(1, 2, room1.calculateCost(2), false);
        Booking booking2 = new Booking();
        booking1.printInfo();
        booking2.printInfo();
        System.out.println("Total with tax: " + booking1.getTotalWithTax() + " tg");
        booking1.pay();
        booking1.pay();

        System.out.println("\nAll rooms:");
        Room[] rooms = {room1, room2, room3};
        for (int i = 0; i < rooms.length; i++) {
            rooms[i].printInfo();
        }

        System.out.println("\nTotal rooms: " + Room.getCount());
    }
}
