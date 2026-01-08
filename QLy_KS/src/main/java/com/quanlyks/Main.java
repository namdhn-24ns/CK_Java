package com.quanlyks;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static boolean isDarkMode = false; // Biến toàn cục kiểm soát chế độ

    private static Scene mainScene; // Lưu lại Scene chính để có thể thay đổi theme

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/Login.fxml"));
        Parent root = loader.load();

        mainScene = new Scene(root);
        applyTheme(mainScene); // ✅ Áp dụng theme ban đầu

        primaryStage.setScene(mainScene);
        primaryStage.setTitle("Đăng nhập");
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    // ✅ Phương thức đổi giao diện khi cần
    public static void applyTheme(Scene scene) {
        scene.getStylesheets().clear();
        if (isDarkMode) {
            scene.getStylesheets().add(Main.class.getResource("/com/quanlyks/dark-theme.css").toExternalForm());
        } else {
            scene.getStylesheets().add(Main.class.getResource("/com/quanlyks/style.css").toExternalForm());
        }
    }

    // ✅ Gọi phương thức này để chuyển đổi dark/light mode từ controller
    public static void toggleTheme() {
        isDarkMode = !isDarkMode;
        if (mainScene != null) {
            applyTheme(mainScene);
        }
    }

    // ✅ Lấy Scene hiện tại nếu cần
    public static Scene getMainScene() {
        return mainScene;
    }
}
