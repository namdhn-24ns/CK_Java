package com.quanlyks.test;

import com.quanlyks.db.DatabaseConnector;

import java.sql.Connection;

public class TestSQLConnect {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnector.getConnection()) {
            System.out.println("✅ Kết nối thành công với SQL Server!");
        } catch (Exception e) {
            System.err.println("❌ Kết nối thất bại: " + e.getMessage());
        }
    }
}
