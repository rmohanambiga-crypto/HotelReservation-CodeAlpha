public class Room {
    int roomNumber;
    String category;
    double price;
    boolean isBooked;

    public Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.isBooked = false;
    }

    public void displayRoom() {
        String status = isBooked ? "Booked" : "Available";
        System.out.println("Room " + roomNumber + " | " + category + " | ₹" + price + "/night | " + status);
    }
}