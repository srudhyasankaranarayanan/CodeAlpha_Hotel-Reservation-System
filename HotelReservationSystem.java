package Java;

import java.util.ArrayList;
import java.util.Scanner;

// Room Class
class Room {

    int room_id;
    String category;
    double price;
    boolean is_available;

    Room(int room_id, String category, double price) {

        this.room_id = room_id;
        this.category = category;
        this.price = price;
        this.is_available = true;
    }

    void displayRoom() {

        System.out.println("Room ID: " + room_id);
        System.out.println("Category: " + category);
        System.out.println("Price: ₹" + price);
        System.out.println("Available: " + is_available);
        System.out.println("---------------------------");
    }
}

// Customer Class
class Customer {

    int customer_id;
    String name;

    Customer(int customer_id, String name) {

        this.customer_id = customer_id;
        this.name = name;
    }
}

// Booking Class
class Booking {

    int booking_id;
    Customer customer;
    Room room;
    String payment_status;

    Booking(int booking_id, Customer customer, Room room) {

        this.booking_id = booking_id;
        this.customer = customer;
        this.room = room;
        this.payment_status = "Paid";
    }

    void displayBooking() {

        System.out.println("\n===== BOOKING DETAILS =====");

        System.out.println("Booking ID: " + booking_id);
        System.out.println("Customer Name: " + customer.name);
        System.out.println("Room Category: " + room.category);
        System.out.println("Room ID: " + room.room_id);
        System.out.println("Amount Paid: ₹" + room.price);
        System.out.println("Payment Status: " + payment_status);

        System.out.println("----------------------------");
    }
}

// Main Class
public class HotelReservationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Room List
        ArrayList<Room> rooms = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 4000));
        rooms.add(new Room(103, "Suite", 7000));

        // Booking List
        ArrayList<Booking> bookings = new ArrayList<>();

        int bookingCounter = 1;
        int customerCounter = 1;

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");

            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Booking Details");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // View Rooms
                case 1:

                    System.out.println("\n===== AVAILABLE ROOMS =====");

                    for (Room r : rooms) {

                        r.displayRoom();
                    }

                    break;

                // Book Room
                case 2:

                    System.out.print("Enter Your Name: ");
                    sc.nextLine();
                    String name = sc.nextLine();

                    Customer customer =
                            new Customer(customerCounter++, name);

                    System.out.print("Enter Room ID: ");
                    int rid = sc.nextInt();

                    boolean found = false;

                    for (Room r : rooms) {

                        if (r.room_id == rid && r.is_available) {

                            r.is_available = false;

                            Booking b =
                                    new Booking(bookingCounter++, customer, r);

                            bookings.add(b);

                            // Payment Simulation
                            System.out.println("\nPayment Successful!");

                            b.displayBooking();

                            found = true;
                            break;
                        }
                    }

                    if (!found) {

                        System.out.println("Room not available!");
                    }

                    break;

                // Cancel Booking
                case 3:

                    System.out.print("Enter Booking ID to Cancel: ");

                    int bid = sc.nextInt();

                    boolean cancelled = false;

                    for (Booking b : bookings) {

                        if (b.booking_id == bid) {

                            b.room.is_available = true;

                            bookings.remove(b);

                            System.out.println("Booking Cancelled Successfully!");

                            cancelled = true;

                            break;
                        }
                    }

                    if (!cancelled) {

                        System.out.println("Booking not found!");
                    }

                    break;

                // View Booking Details
                case 4:

                    if (bookings.isEmpty()) {

                        System.out.println("No bookings found!");
                    } else {

                        for (Booking b : bookings) {

                            b.displayBooking();
                        }
                    }

                    break;

                // Exit
                case 5:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}