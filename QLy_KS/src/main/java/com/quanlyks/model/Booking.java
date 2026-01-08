package com.quanlyks.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private int id;
    private Guest guest;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private double totalCost;

    public Booking(int id, Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.id = id;
        this.guest = guest;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Booking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        this(0, guest, room, checkIn, checkOut);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Guest getGuest() {
        return guest;
    }

    public void setGuest(Guest guest) {
        this.guest = guest;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    // ✅ Tính tổng chi phí
    public double calculateTotalCost() {
        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        if (days <= 0) days = 1; // phòng ít nhất 1 ngày
        return days * room.getPrice();
    }

    @Override
    public String toString() {
        return guest.getName() + " - Phòng " + room.getNumber();
    }

    // ✅ Các phương thức hỗ trợ hóa đơn

    public String getCustomerName() {
        return guest != null ? guest.getName() : "";
    }

    public int getRoomNumber() {
        return room != null ? room.getNumber() : 0;
    }

    public LocalDate getCheckInDate() {
        return checkIn;
    }

    public LocalDate getCheckOutDate() {
        return checkOut;
    }

    public double getTotalAmount() {
        return totalCost > 0 ? totalCost : calculateTotalCost();
    }
    public long getStayDurationDays() {
        if (checkIn != null && checkOut != null) {
            return ChronoUnit.DAYS.between(checkIn, checkOut);
        }
        return 0;
    }


}
