package com.movieticket.dao;

import com.movieticket.model.Booking;
import com.movieticket.util.DBConnection;

import java.sql.*;

public class BookingDAO {

    public void bookSeat(Booking booking) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bookings(seat_number, customer_name) VALUES(?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, booking.getSeatNumber());
            ps.setString(2, booking.getCustomerName());

            ps.executeUpdate();

            System.out.println("Seat booked successfully!");

        } catch (Exception e) {
            System.out.println("Seat already booked.");
        }
    }

    public void cancelBooking(int seatNumber) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM bookings WHERE seat_number=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, seatNumber);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Booking cancelled.");
            else
                System.out.println("Seat not booked.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void displayBookedSeats() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bookings";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println(
                        "Seat: " + rs.getInt("seat_number") +
                                " | Customer: " + rs.getString("customer_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isSeatBooked(int seatNumber) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bookings WHERE seat_number=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, seatNumber);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}