package com.quanlyks.store;

import com.quanlyks.db.RoomDAO;
import com.quanlyks.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Comparator;

public class RoomStore {

    private static final ObservableList<Room> roomList = FXCollections.observableArrayList();

    static {
        refresh();
    }

    public static ObservableList<Room> getRoomList() {
        return roomList;
    }

    public static void refresh() {
        roomList.setAll(RoomDAO.getAllRooms());
        roomList.sort(Comparator.comparingInt(Room::getNumber));
    }

    public static boolean addRoom(Room room) {
        if (RoomDAO.addRoom(room)) {
            roomList.add(room);
            roomList.sort(Comparator.comparingInt(Room::getNumber));
            return true;
        }
        return false;
    }

    public static boolean updateRoom(Room room) {
        if (RoomDAO.updateRoom(room)) {
            refresh();
            return true;
        }
        return false;
    }

    public static boolean deleteRoom(Room room) {
        if (RoomDAO.deleteRoom(room.getNumber())) {
            roomList.removeIf(r -> r.getNumber() == room.getNumber());
            return true;
        }
        return false;
    }
}
