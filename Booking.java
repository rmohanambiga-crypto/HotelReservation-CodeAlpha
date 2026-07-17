public class Booking {
    String guestName;
    int roomNumber;
    String checkInDate;
    String checkOutDate;

    public Booking(String guestName, int roomNumber, String checkInDate, String checkOutDate) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public void displayBooking() {
        System.out.println("Guest: " + guestName + " | Room: " + roomNumber + " | CheckIn: " + checkInDate + " | CheckOut: " + checkOutDate);
    }
}