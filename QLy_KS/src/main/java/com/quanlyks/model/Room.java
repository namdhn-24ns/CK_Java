package com.quanlyks.model;

public class Room {
    private int number;
    private String type;
    private double price;
    private String status; // "Trống" hoặc "Đã đặt"
    private String description; // ✅ Thêm thuộc tính mô tả

    public Room(int number, String type, double price, String status) {
        this.number = number;
        this.type = type;
        this.price = price;
        this.status = status;
        this.description = "Phòng tiêu chuẩn, đầy đủ tiện nghi."; // ✅ giá trị mặc định
    }

    public Room(int number, String type, double price) {
        this(number, type, price, "Trống");
    }

    // ✅ Getter và Setter mới cho description
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Phòng " + number + " - " + type + " - " + price + " VNĐ";
    }
}
