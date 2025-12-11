package model;

public class Booking {
    private int bookingId;
    private int busId;
    private int passengerId;
    private int seats;

    public Booking(int bookingId, int busId, int passengerId, int seats) {
        this.bookingId = bookingId;
        this.busId = busId;
        this.passengerId = passengerId;
        this.seats = seats;
    }

    public int getBookingId() { return bookingId; }
    public int getBusId() { return busId; }
    public int getPassengerId() { return passengerId; }
    public int getSeats() { return seats; }
}
