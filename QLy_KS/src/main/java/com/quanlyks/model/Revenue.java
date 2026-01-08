package com.quanlyks.model;

import java.time.LocalDate;

public class Revenue {
    private static int nextId = 1;
    private int id;
    private String source;
    private double amount;
    private LocalDate date;

    public Revenue(String source, double amount, LocalDate date) {
        this.id = nextId++;
        this.source = source;
        this.amount = amount;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getSource() {
        return source;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }
}
