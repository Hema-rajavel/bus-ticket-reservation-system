package service;

import dao.BookingDAO;
import dao.PassengerDAO;
import model.Booking;
import model.Passenger;

public class BookingService {
    private BookingDAO bookingDAO = new BookingDAO();
    private PassengerDAO passengerDAO = new PassengerDAO();

    public void bookTicket(int busId, String name, int age, String gender, int seats) {
        Passenger passenger = new Passenger(0, name, age, gender);
        int passengerId = passengerDAO.insertPassenger(passenger);

        Booking booking = new Booking(0, busId, passengerId, seats);
        bookingDAO.insertBooking(booking);

        System.out.println("Ticket Booked Successfully!");
    }
}
