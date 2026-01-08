package com.quanlyks.model;

public class Guest {
    private int id;
    private String name;
    private String phone;

    // Constructor có ID (dành cho dữ liệu từ database)
    public Guest(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Constructor không ID (dành cho khi người dùng thêm mới)
    public Guest(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters và Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    @Override
    public String toString() {
        return id + " | " + name + " - " + phone;
    }

}

