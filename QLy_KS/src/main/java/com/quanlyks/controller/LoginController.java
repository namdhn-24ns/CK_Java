package com.quanlyks.controller;

import com.quanlyks.UserManager;
import com.quanlyks.db.UserDAO;
import com.quanlyks.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblError;

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Vui lòng nhập đầy đủ tài khoản và mật khẩu.");
            return;
        }

        User user = UserDAO.login(username, password);
        if (user != null) {
            UserManager.setCurrentUser(user);

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/HotelApp.fxml"));
                Parent root = loader.load();

                Scene scene = new Scene(root);
                // Áp dụng giao diện style
                var cssUrl = getClass().getResource("/com/quanlyks/style.css");
                if (cssUrl != null) {
                    scene.getStylesheets().add(cssUrl.toExternalForm());
                }

                Stage stage = (Stage) txtUsername.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Quản lý khách sạn");
                stage.setResizable(true);
                stage.show();

            } catch (Exception e) {
                e.printStackTrace();
                lblError.setText("❌ Lỗi khi tải giao diện chính!");
            }

        } else {
            lblError.setText("❌ Sai tài khoản hoặc mật khẩu!");
        }
    }

    @FXML
    private void handleOpenRegister(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/Register.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            var cssUrl = getClass().getResource("/com/quanlyks/style.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }

            // ✅ Dùng lại stage hiện tại thay vì tạo mới
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.setScene(scene);
            currentStage.setTitle("Đăng ký tài khoản");
            currentStage.setResizable(false);
            currentStage.show();

        } catch (Exception e) {
            e.printStackTrace();
            lblError.setText("❌ Không thể mở cửa sổ đăng ký!");
        }
    }

}
