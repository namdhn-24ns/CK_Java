package com.quanlyks.db;

import com.quanlyks.model.Room;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RoomDAO {

    public static List<Room> getAllRooms() {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM Rooms";

        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int number = rs.getInt("number");
                String type = rs.getString("type");
                double price = rs.getDouble("price");
                String status = rs.getString("status");

                Room room = new Room(number, type, price);
                room.setStatus(status);
                rooms.add(room);
            }

        } catch (SQLException e) {
            System.err.println("❌ Lỗi lấy danh sách phòng: " + e.getMessage());
        }

        return rooms;
    }

    public static Room getRoomByNumber(int roomNumber) {
        String sql = "SELECT * FROM Rooms WHERE number = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, roomNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String type = rs.getString("type");
                double price = rs.getDouble("price");
                String status = rs.getString("status");

                Room room = new Room(roomNumber, type, price);
                room.setStatus(status);
                return room;
            }

        } catch (SQLException e) {
            System.err.println("❌ Lỗi lấy phòng theo số: " + e.getMessage());
        }

        return null;
    }

    public static boolean updateRoomStatus(int number, String status) {
        String sql = "UPDATE Rooms SET status = ? WHERE number = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, number);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi cập nhật trạng thái phòng: " + e.getMessage());
        }

        return false;
    }

    public static boolean increaseRoomPrices(double percentage) {
        String sql = "UPDATE Rooms SET price = price * ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, 1 + percentage / 100);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi tăng giá phòng: " + e.getMessage());
        }

        return false;
    }

    public static boolean decreaseRoomPrices(double percentage) {
        String sql = "UPDATE Rooms SET price = price * ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, 1 - percentage / 100);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("❌ Lỗi giảm giá phòng: " + e.getMessage());
        }

        return false;
    }

    public static boolean addRoom(Room room) {
        String sql = "INSERT INTO Rooms (number, type, price, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, room.getNumber());
            stmt.setString(2, room.getType());
            stmt.setDouble(3, room.getPrice());
            stmt.setString(4, room.getStatus());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean deleteRoom(int number) {
        String sql = "DELETE FROM Rooms WHERE number = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, number);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean updateRoom(Room room) {
        String sql = "UPDATE Rooms SET type=?, price=?, status=? WHERE number=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, room.getType());
            stmt.setDouble(2, room.getPrice());
            stmt.setString(3, room.getStatus());
            stmt.setInt(4, room.getNumber());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

}
