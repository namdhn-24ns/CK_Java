package com.quanlyks.controller;

import com.quanlyks.db.RoomDAO;
import com.quanlyks.model.Room;
import com.quanlyks.store.RoomStore;
import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.Duration;

public class RoomManagerController {

    @FXML private TableView<Room> roomTable;
    @FXML private TableColumn<Room, Integer> colNumber;
    @FXML private TableColumn<Room, String> colType;
    @FXML private TableColumn<Room, Double> colPrice;
    @FXML private TableColumn<Room, String> colStatus;

    @FXML private TextField txtNumber;
    @FXML private TextField txtType;
    @FXML private TextField txtPrice;
    @FXML private ComboBox<String> cbStatus;
    @FXML private Label lblMessage;
    @FXML private Button btnSwitchTheme;

    private boolean isDarkMode = false;

    @FXML
    public void initialize() {
        // Cột dữ liệu
        colNumber.setCellValueFactory(cell -> new SimpleIntegerProperty(cell.getValue().getNumber()).asObject());
        colType.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getType()));
        colPrice.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().getPrice()).asObject());
        colStatus.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatus()));

        // Tùy chỉnh trạng thái với màu theo CSS
        colStatus.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || status == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                Label statusLabel = new Label(status);
                if (status.equalsIgnoreCase("Trống")) {
                    statusLabel.getStyleClass().add("status-trong");
                } else if (status.equalsIgnoreCase("Đã đặt")) {
                    statusLabel.getStyleClass().add("status-dadat");
                }
                setGraphic(statusLabel);
                setText(null);
            }
        });

        // ComboBox trạng thái
        cbStatus.setItems(FXCollections.observableArrayList("Trống", "Đã đặt", "Bảo trì"));

        // Load dữ liệu
        RoomStore.refresh();
        roomTable.setItems(RoomStore.getRoomList());

        // Bắt sự kiện click
        roomTable.setOnMouseClicked(e -> {
            Room selected = roomTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                txtNumber.setText(String.valueOf(selected.getNumber()));
                txtType.setText(selected.getType());
                txtPrice.setText(String.valueOf(selected.getPrice()));
                cbStatus.setValue(selected.getStatus());
                lblMessage.setText("");
            }
        });

        // Áp dụng style mặc định
        Platform.runLater(() -> {
            Scene scene = roomTable.getScene();
            if (scene != null) {
                scene.getStylesheets().clear();
                scene.getStylesheets().add(getClass().getResource("/com/quanlyks/style.css").toExternalForm());
            }
        });
    }

    @FXML
    private void handleSwitchTheme() {
        switchTheme(btnSwitchTheme.getScene());
    }

    private void switchTheme(Scene scene) {
        if (scene == null) return;

        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), scene.getRoot());
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        fadeOut.setOnFinished(e -> {
            scene.getStylesheets().clear();
            if (isDarkMode) {
                scene.getStylesheets().add(getClass().getResource("/com/quanlyks/style.css").toExternalForm());
            } else {
                scene.getStylesheets().add(getClass().getResource("/com/quanlyks/style-dark.css").toExternalForm());
            }

            FadeTransition fadeIn = new FadeTransition(Duration.millis(250), scene.getRoot());
            fadeIn.setFromValue(0.0);
            fadeIn.setToValue(1.0);
            fadeIn.play();

            isDarkMode = !isDarkMode;
        });

        fadeOut.play();
    }

    @FXML
    private void handleAddRoom() {
        try {
            int number = Integer.parseInt(txtNumber.getText().trim());
            String type = txtType.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            String status = cbStatus.getValue();

            if (type.isEmpty() || status == null) {
                lblMessage.setText("Vui lòng điền đầy đủ thông tin!");
                return;
            }

            if (RoomDAO.getRoomByNumber(number) != null) {
                lblMessage.setText("⚠️ Phòng đã tồn tại!");
                return;
            }

            Room room = new Room(number, type, price);
            room.setStatus(status);

            if (RoomDAO.addRoom(room)) {
                RoomStore.refresh();
                clearForm();
                lblMessage.setText("✅ Thêm phòng thành công.");
            } else {
                lblMessage.setText("❌ Thêm phòng thất bại.");
            }

        } catch (NumberFormatException e) {
            showAlert("Lỗi dữ liệu", "Vui lòng nhập đúng định dạng số.");
        }
    }

    @FXML
    private void handleUpdateRoom() {
        try {
            int number = Integer.parseInt(txtNumber.getText().trim());
            String type = txtType.getText().trim();
            double price = Double.parseDouble(txtPrice.getText().trim());
            String status = cbStatus.getValue();

            if (type.isEmpty() || status == null) {
                lblMessage.setText("Vui lòng điền đầy đủ thông tin!");
                return;
            }

            Room updated = new Room(number, type, price);
            updated.setStatus(status);

            if (RoomDAO.updateRoom(updated)) {
                RoomStore.refresh();
                clearForm();
                lblMessage.setText("✅ Cập nhật thành công.");
            } else {
                lblMessage.setText("❌ Cập nhật thất bại.");
            }

        } catch (NumberFormatException e) {
            showAlert("Lỗi dữ liệu", "Vui lòng nhập đúng định dạng số.");
        }
    }

    @FXML
    private void handleDeleteRoom() {
        Room selected = roomTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (RoomDAO.deleteRoom(selected.getNumber())) {
                RoomStore.refresh();
                clearForm();
                lblMessage.setText("🗑️ Đã xóa phòng.");
            } else {
                lblMessage.setText("❌ Không thể xóa phòng.");
            }
        } else {
            lblMessage.setText("Vui lòng chọn phòng để xóa.");
        }
    }

    private void clearForm() {
        txtNumber.clear();
        txtType.clear();
        txtPrice.clear();
        cbStatus.setValue(null);
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
