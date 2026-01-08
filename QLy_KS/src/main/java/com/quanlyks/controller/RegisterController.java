package com.quanlyks.controller;

import com.quanlyks.db.UserDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class RegisterController {

    @FXML
    private TextField txtNewUsername;

    @FXML
    private PasswordField txtNewPassword;

    @FXML
    private PasswordField txtConfirmPassword;

    @FXML
    private Label lblMessage;

    @FXML
    private void handleRegister(ActionEvent event) {
        String username = txtNewUsername.getText().trim();
        String password = txtNewPassword.getText().trim();
        String confirm = txtConfirmPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
            lblMessage.setText("Vui lòng điền đầy đủ thông tin!");
            return;
        }

        if (!password.equals(confirm)) {
            lblMessage.setText("Mật khẩu không khớp!");
            return;
        }

        boolean exists = UserDAO.checkUsernameExists(username);
        if (exists) {
            lblMessage.setText("Tên đăng nhập đã tồn tại!");
            return;
        }

        boolean success = UserDAO.register(username, password);
        if (success) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Thông báo");
            alert.setHeaderText(null);
            alert.setContentText("Đăng ký thành công! Hãy đăng nhập.");
            alert.showAndWait();

            // 🔁 Quay lại giao diện đăng nhập
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/Login.fxml"));
                Parent loginRoot = loader.load();

                Scene loginScene = new Scene(loginRoot);
                var cssUrl = getClass().getResource("/com/quanlyks/style.css");
                if (cssUrl != null) {
                    loginScene.getStylesheets().add(cssUrl.toExternalForm());
                }

                Stage currentStage = (Stage) txtNewUsername.getScene().getWindow();
                currentStage.setScene(loginScene);
                currentStage.setTitle("Đăng nhập");
                currentStage.show();

            } catch (IOException e) {
                e.printStackTrace();
                lblMessage.setText("❌ Không thể chuyển về đăng nhập.");
            }
        } else {
            lblMessage.setText("Lỗi đăng ký! Vui lòng thử lại.");
        }
    }

    @FXML
    private void handleBackToLogin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/Login.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            var cssUrl = getClass().getResource("/com/quanlyks/style.css");
            if (cssUrl != null) {
                scene.getStylesheets().add(cssUrl.toExternalForm());
            }

            Stage stage = (Stage) txtNewUsername.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Đăng nhập");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            lblMessage.setText("❌ Không thể quay lại đăng nhập.");
        }
    }
}
