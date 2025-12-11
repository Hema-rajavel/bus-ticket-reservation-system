package dao;

import model.Bus;
import java.sql.*;
import java.util.*;

public class BusDAO {

    public List<Bus> getAllBuses() {
        List<Bus> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM bus");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new Bus(
                        rs.getInt("bus_id"),
                        rs.getString("bus_name"),
                        rs.getString("from_city"),
                        rs.getString("to_city"),
                        rs.getInt("total_seats")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void insertBus(Bus bus) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bus VALUES (?, ?, ?, ?, ?)"
            );
            ps.setInt(1, bus.getBusId());
            ps.setString(2, bus.getBusName());
            ps.setString(3, bus.getFromCity());
            ps.setString(4, bus.getToCity());
            ps.setInt(5, bus.getTotalSeats());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
