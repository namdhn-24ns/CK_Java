module QuanLyKS {
    // JavaFX modules
    requires javafx.controls;
    requires javafx.fxml;

    // JDBC (Java SQL) module
    requires java.sql;
    requires java.desktop;
    requires javafx.swing;
    requires com.google.zxing;
    requires com.google.zxing.javase;
    requires jakarta.mail;

    // Mở các package cho FXML reflection
    opens com.quanlyks to javafx.fxml;
    opens com.quanlyks.controller to javafx.fxml;
    opens com.quanlyks.model to javafx.fxml;
    opens com.quanlyks.db to javafx.fxml;

    // Export các package nếu được gọi từ ngoài
    exports com.quanlyks;
    exports com.quanlyks.controller;
    exports com.quanlyks.model;
    exports com.quanlyks.db;
    exports com.quanlyks.test;
    opens com.quanlyks.test to javafx.fxml;


}
