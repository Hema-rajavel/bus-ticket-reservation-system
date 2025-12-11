package dao;

import model.Booking;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BookingDAO {

    public void insertBooking(Booking b) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO booking(bus_id, passenger_id, seats) VALUES(?, ?, ?)"
            );
            ps.setInt(1, b.getBusId());
            ps.setInt(2, b.getPassengerId());
            ps.setInt(3, b.getSeats());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
