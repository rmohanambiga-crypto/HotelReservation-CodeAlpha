import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {
    public static void main(String[] args) {
        ArrayList<Room> rooms = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();

        // Sample rooms
        rooms.add(new Room(101, "Single Non-AC", 800));
        rooms.add(new Room(102, "Single AC", 1200));
        rooms.add(new Room(103, "Double Non-AC", 1500));
        rooms.add(new Room(104, "Double AC", 2200));
        rooms.add(new Room(105, "Deluxe Suite", 3500));

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Hotel Reservation System ===");
                System.out.println("1. View Available Rooms");
                System.out.println("2. Book Room");
                System.out.println("3. Cancel Booking");
                System.out.println("4. View All Bookings");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("\n--- Available Rooms ---");
                        boolean found = false;
                        for (Room room : rooms) {
                            if (!room.isBooked) {
                                room.displayRoom();
                                found = true;
                            }
                        }
                        if (!found) System.out.println("No rooms available!");
                        break;

                    case 2:
                        System.out.print("Enter your name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter room number to book: ");
                        int roomNum = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter check-in date (DD/MM/YYYY): ");
                        String checkIn = sc.nextLine();
                        System.out.print("Enter check-out date (DD/MM/YYYY): ");
                        String checkOut = sc.nextLine();

                        Room selectedRoom = null;
                        for (Room r : rooms) {
                            if (r.roomNumber == roomNum) {
                                selectedRoom = r;
                                break;
                            }
                        }

                        if (selectedRoom == null) {
                            System.out.println("Room not found!");
                        } else if (selectedRoom.isBooked) {
                            System.out.println("Room already booked!");
                        } else {
                            selectedRoom.isBooked = true;
                            Booking booking = new Booking(name, roomNum, checkIn, checkOut);
                            bookings.add(booking);
                            System.out.println("Room booked successfully! Total: ₹" + selectedRoom.price);
                            System.out.println("Payment successful!");
                        }
                        break;

                    case 3:
                        System.out.print("Enter room number to cancel: ");
                        int cancelNum = sc.nextInt();
                        sc.nextLine();

                        Room roomToCancel = null;
                        for (Room r : rooms) {
                            if (r.roomNumber == cancelNum) {
                                roomToCancel = r;
                                break;
                            }
                        }

                        if (roomToCancel == null || !roomToCancel.isBooked) {
                            System.out.println("Room not booked or not found!");
                        } else {
                            roomToCancel.isBooked = false;
                            bookings.removeIf(b -> b.roomNumber == cancelNum);
                            System.out.println("Booking cancelled. Refund processed!");
                        }
                        break;

                    case 4:
                        System.out.println("\n--- All Bookings ---");
                        if (bookings.isEmpty()) {
                            System.out.println("No bookings yet.");
                        } else {
                            for (Booking b : bookings) {
                                b.displayBooking();
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Thank you! Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                        break;
                }
            }
        }
    }
}