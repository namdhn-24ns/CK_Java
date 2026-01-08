package com.quanlyks.db;

import com.quanlyks.model.Booking;
import com.quanlyks.model.Guest;
import com.quanlyks.model.Room;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public static List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Bookings")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int guestId = rs.getInt("guest_id");
                int roomNumber = rs.getInt("room_number");
                LocalDate checkIn = rs.getDate("check_in").toLocalDate();
                LocalDate checkOut = rs.getDate("check_out").toLocalDate();
                double totalCost = rs.getDouble("total_cost");

                Guest guest = GuestDAO.getGuestById(guestId);
                Room room = RoomDAO.getRoomByNumber(roomNumber);

                if (guest != null && room != null) {
                    Booking booking = new Booking(id, guest, room, checkIn, checkOut);
                    booking.setTotalCost(totalCost); // ✅ load từ DB
                    bookings.add(booking);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookings;
    }

    public static boolean addBooking(Booking booking) {
        if (booking == null || booking.getGuest() == null || booking.getRoom() == null) {
            return false;
        }

        // ✅ Đảm bảo tính totalCost đúng (số đêm x giá phòng)
        booking.setTotalCost(booking.calculateTotalCost());

        String sql = "INSERT INTO Bookings (guest_id, room_number, check_in, check_out, total_cost) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, booking.getGuest().getId());
            stmt.setInt(2, booking.getRoom().getNumber());
            stmt.setDate(3, Date.valueOf(booking.getCheckIn()));
            stmt.setDate(4, Date.valueOf(booking.getCheckOut()));
            stmt.setDouble(5, booking.getTotalCost());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteBooking(int bookingId) {
        String sql = "DELETE FROM Bookings WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookingId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
