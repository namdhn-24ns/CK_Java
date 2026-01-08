package com.quanlyks.controller;

import com.quanlyks.db.BookingDAO;
import com.quanlyks.db.RoomDAO;
import com.quanlyks.store.RoomStore;
import javafx.application.Platform;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import com.quanlyks.UserManager;
import com.quanlyks.model.Booking;
import com.quanlyks.model.Expense;
import com.quanlyks.model.Guest;
import com.quanlyks.model.Room;
import com.quanlyks.Main;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.print.Printer;
import javafx.scene.Node;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.geometry.Insets;
import javafx.print.PrinterJob;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.layout.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.awt.*;
import javafx.scene.control.Button;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

import com.quanlyks.db.GuestDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import javafx.scene.image.ImageView;
import javafx.embed.swing.SwingFXUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import javafx.print.PrinterJob;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.scene.control.Label;

import javafx.animation.*;
import javafx.scene.paint.Color;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import static java.awt.Color.*;


public class HotelAppController {

    // Top user info
    @FXML private Button btnSwitchTheme;

    @FXML private Label lblSelectedName;
    @FXML private Label lblSelectedPhone;
    @FXML private ImageView imgSelectedAvatar;
    @FXML private TableColumn<Guest, Guest> colGuestAvatar;
    @FXML private TableColumn<Guest, String> colGuestName;
    @FXML private TableColumn<Guest, String> colGuestPhone;
    @FXML private Button btnViewHistory;
    @FXML private Button btnViewBookingHistory;


    @FXML private HBox legendBox;
    @FXML private ImageView imgLogo;
    @FXML private Label lblUser;
    @FXML private DatePicker cbCheckIn;
    @FXML private DatePicker cbCheckOut;
    @FXML
    private PieChart pieChartRevenue;

    @FXML private Label lblTotalBookings;
    @FXML private Label lblTodayCanceled;
    @FXML private Label lblBookingNotice;
    @FXML private ImageView logoImageView;


    // Guest management tab controls
    @FXML
    private TableView<Guest> tableGuests;

    @FXML
    private TableColumn<Guest, Integer> colGuestId;

    @FXML
    private TextField txtGuestName;
    @FXML
    private TextField txtGuestPhone;
    @FXML
    private TextField txtSearchGuest;
    @FXML
    private Label lblGuestMessage;

    // Booking tab controls
    @FXML
    private TableColumn<Booking, Void> vipColumn;

    @FXML
    private ComboBox<Guest> comboGuest;
    @FXML private ComboBox<Room> comboRoomType;

    @FXML
    private DatePicker dpCheckIn;
    @FXML
    private DatePicker dpCheckOut;
    @FXML
    private Label lblBookingStatus;

    // Cancel booking tab controls
    @FXML
    private TableView<Booking> tableBookings;
    @FXML
    private TableColumn<Booking, Integer> colBookingId;
    @FXML
    private TableColumn<Booking, String> colBookingGuest;
    @FXML
    private TableColumn<Booking, Integer> colBookingRoom;
    @FXML
    private TableColumn<Booking, LocalDate> colBookingCheckIn;
    @FXML
    private TableColumn<Booking, LocalDate> colBookingCheckOut;
    @FXML private Rectangle logoBackground;

    // Finance tab controls
    @FXML
    private Label lblTotalRevenue;
    @FXML
    private Label lblTotalExpense;
    @FXML
    private Label lblProfit;
    @FXML
    private TableView<Expense> tableExpenses;
    @FXML
    private TableColumn<Expense, String> colExpenseDesc;
    @FXML
    private TableColumn<Expense, Double> colExpenseAmount;
    @FXML
    private TableColumn<Expense, LocalDate> colExpenseDate;
    @FXML private TableView<Booking> bookingTable;
    @FXML private TableColumn<Booking, Integer> bookingIdColumn;
    @FXML private TableColumn<Booking, String> guestNameColumn;
    @FXML private TableColumn<Booking, Integer> roomNumberColumn;
    @FXML private TableColumn<Booking, LocalDate> checkInColumn;
    @FXML private TableColumn<Booking, LocalDate> checkOutColumn;

    @FXML
    private Label lblRoomType;
    @FXML
    private Label lblRoomPrice;
    @FXML
    private Label lblRoomFeatures;
    @FXML
    private VBox roomInfoBox;

    @FXML private ComboBox<Guest> cbBookingGuest;
    @FXML private ComboBox<Room> cbBookingRoom;
    @FXML private FlowPane monthlyPieChartContainer;
    @FXML private ToggleButton btnToggleChart;
    @FXML private ScrollPane pieScrollPane;
    @FXML private StackPane chartStack;

    @FXML private PieChart expensePieChart;
    @FXML private LineChart<String, Number> expenseLineChart;
    @FXML private ImageView roomImage;

    @FXML private DatePicker dpBookingOverview;
    @FXML private Label lblDailyQuote;

    @FXML
    private TextField txtExpenseDesc;
    @FXML
    private TextField txtExpenseAmount;

    // Chart tab controls
    @FXML
    private BarChart<String, Number> barChart;
    @FXML
    private Label lblWelcomeQuote;

    @FXML
    private CategoryAxis xAxis;
    @FXML
    private NumberAxis yAxis;

    @FXML
    private void handleViewHistory() {
        Guest selected = tableGuests.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lblGuestMessage.setText("⚠️ Vui lòng chọn khách để xem lịch sử.");
            return;
        }

        // Gọi popup hiển thị lịch sử đặt phòng (tạm thời hiển thị giả)
        showBookingHistoryFor(selected);
    }
    private List<Booking> getBookingHistoryByGuest(Guest guest) {
        return bookingList.stream()
                .filter(b -> b.getGuest() != null && b.getGuest().getId() == guest.getId())
                .collect(Collectors.toList());
    }

    private void showBookingHistoryFor(Guest guest) {
        List<Booking> history = getBookingHistoryByGuest(guest);

        if (history.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("🧾 Lịch sử đặt phòng");
            alert.setHeaderText("Khách: " + guest.getName());
            alert.setContentText("❌ Khách này chưa có lịch sử đặt phòng.");
            alert.showAndWait();
            return;
        }

        // 👉 Duyệt danh sách booking thành chuỗi
        StringBuilder content = new StringBuilder();
        for (Booking booking : history) {
            content.append("• ")
                    .append(booking.getCheckInDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                    .append(" - Phòng ")
                    .append(booking.getRoomNumber())
                    .append("\n");
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("🧾 Lịch sử đặt phòng");
        alert.setHeaderText("Khách: " + guest.getName() + "\nSĐT: " + guest.getPhone());
        alert.setContentText(content.toString());
        alert.showAndWait();
    }
    private boolean isDarkMode = false;

    @FXML
    private void handleViewBookingHistory() {
        Guest selected = tableGuests.getSelectionModel().getSelectedItem();
        if (selected != null) {
            showBookingHistoryFor(selected);
        }
    }


    @FXML
    private void handleLogout() {
        // Xác nhận đăng xuất
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Xác nhận đăng xuất");
        confirm.setHeaderText("Bạn có chắc chắn muốn đăng xuất?");
        confirm.setContentText("Dữ liệu chưa lưu sẽ bị mất.");

        Optional<ButtonType> result = confirm.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                // Nếu bạn có lưu người dùng, reset (nếu cần)
                // Session.setCurrentUser(null); // nếu dùng session quản lý

                // Tải lại màn hình đăng nhập
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/Login.fxml"));
                Parent loginRoot = loader.load();

                // Lấy stage hiện tại
                Stage stage = (Stage) lblUser.getScene().getWindow();
                Scene scene = new Scene(loginRoot);

                // Đặt lại chủ đề nếu bạn có dark/light mode
                com.quanlyks.Main.applyTheme(scene);

                stage.setScene(scene);
                stage.setTitle("Đăng nhập VTuu Hotel");
            } catch (IOException e) {
                e.printStackTrace();
                Alert error = new Alert(Alert.AlertType.ERROR);
                error.setTitle("Lỗi");
                error.setHeaderText("Không thể đăng xuất");
                error.setContentText("Lỗi khi chuyển về màn hình đăng nhập.");
                error.showAndWait();
            }
        }
    }

    @FXML
    private void handleDateSelected() {
        LocalDate selectedDate = dpBookingOverview.getValue();
        if (selectedDate == null) return;

        long count = bookingList.stream()
                .filter(b -> b.getCheckIn().equals(selectedDate))
                .count();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Thông tin đặt phòng");
        alert.setHeaderText("Ngày: " + selectedDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        alert.setContentText("Số lượt đặt phòng: " + count);
        alert.showAndWait();
    }
    private void showDailyQuote() {
        String[] quotes = {
                "Quản lý tốt – Phục vụ tận tâm.",
                "Mỗi khách hàng là một niềm vui.",
                "Thành công đến từ chất lượng dịch vụ.",
                "Nụ cười của bạn là niềm tự hào của chúng tôi."
        };
        int index = (int) (Math.random() * quotes.length);
        lblDailyQuote.setText("\"" + quotes[index] + "\"");
    }
    @FXML
    private void handleToggleChart(ActionEvent event) {
        boolean isMonthly = btnToggleChart.isSelected();

        pieScrollPane.setVisible(isMonthly);
        barChart.setVisible(!isMonthly);
        legendBox.setVisible(!isMonthly); // Ẩn khi theo tháng, chỉ hiện khi theo ngày

        btnToggleChart.setText(isMonthly ? "📊 Theo tháng" : "🔁 Theo ngày");
    }



    // Data lists
    private ObservableList<Guest> guestList = FXCollections.observableArrayList();
    private ObservableList<Room> roomList = FXCollections.observableArrayList();
    private ObservableList<Booking> bookingList = FXCollections.observableArrayList();
    private ObservableList<Expense> expenseList = FXCollections.observableArrayList();
    private void loadGuestsFromDatabase() {
        guestList.clear();
        guestList.addAll(com.quanlyks.db.GuestDAO.getAllGuests());
    }
    private void updatePieChartRevenue() {
        // Gom dữ liệu doanh thu và chi phí theo tháng
        Map<String, Double> revenueByMonth = new HashMap<>();
        Map<String, Double> expenseByMonth = new HashMap<>();

        for (Booking booking : bookingList) {
            if (booking.getCheckIn() != null) {
                YearMonth month = YearMonth.from(booking.getCheckIn());
                String key = month.toString(); // Ví dụ: 2025-04
                revenueByMonth.put(key, revenueByMonth.getOrDefault(key, 0.0) + booking.getTotalCost());
            }
        }

        for (Expense expense : expenseList) {
            YearMonth month = YearMonth.from(expense.getDate());
            String key = month.toString();
            expenseByMonth.put(key, expenseByMonth.getOrDefault(key, 0.0) + expense.getAmount());
        }

        // Hiển thị biểu đồ tròn cho từng tháng
        monthlyPieChartContainer.getChildren().clear();

        for (String month : revenueByMonth.keySet()) {
            double rev = revenueByMonth.get(month);
            double exp = expenseByMonth.getOrDefault(month, 0.0);
            double profit = rev - exp;

            ObservableList<PieChart.Data> data = FXCollections.observableArrayList(
                    new PieChart.Data("Doanh thu", rev),
                    new PieChart.Data("Chi phí", exp)

            );
            // Sau khi tạo PieChart chart = new PieChart(data);
            Platform.runLater(() -> {
                for (PieChart.Data d : data) {
                    String label = d.getName().toLowerCase();
                    if (label.contains("doanh thu")) {
                        d.getNode().setStyle("-fx-pie-color: #e17055;"); // cam
                    } else if (label.contains("chi phí")) {
                        d.getNode().setStyle("-fx-pie-color: #fdcb6e;"); // vàng
                    }
                }
            });


            PieChart chart = new PieChart(data);
            chart.setTitle("📅 " + month + "\n💰 Lợi nhuận: " + String.format("%,.0f", profit) + " VND");
            chart.setLegendVisible(true);
            chart.setPrefSize(320, 320); // to hơn
            chart.setLabelsVisible(false);

// 🌟 Hiệu ứng phóng to khi hover từng phần
            for (PieChart.Data d : chart.getData()) {
                Node sliceNode = d.getNode();
                sliceNode.setOnMouseEntered(event -> {
                    ScaleTransition st = new ScaleTransition(Duration.millis(200), sliceNode);
                    st.setToX(1.1);
                    st.setToY(1.1);
                    st.play();
                });
                sliceNode.setOnMouseExited(event -> {
                    ScaleTransition st = new ScaleTransition(Duration.millis(200), sliceNode);
                    st.setToX(1.0);
                    st.setToY(1.0);
                    st.play();
                });

                Tooltip tooltip = new Tooltip(d.getName() + ": " + String.format("%,.0f", d.getPieValue()) + " VND");
                Tooltip.install(sliceNode, tooltip);
            }


            chart.setTitle("📅 " + month + "\n💰 Lợi nhuận: " + String.format("%,.0f", profit) + " VND");
            chart.setLegendVisible(true);
            chart.setPrefSize(250, 250);

            monthlyPieChartContainer.getChildren().add(chart);
        }
    }

    @FXML
    private void handleToggleChart() {
        boolean isPieVisible = pieScrollPane.isVisible();
        pieScrollPane.setVisible(!isPieVisible);
        barChart.setVisible(isPieVisible);

        if (isPieVisible) {
            btnToggleChart.setText("🔁 Theo ngày");
        } else {

            btnToggleChart.setText("🔁 Theo tháng");
            updatePieChartRevenue(); // đảm bảo luôn cập nhật đúng dữ liệu
        }
    }



     @FXML
    public void initialize() {
         tableGuests.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
             if (selected != null) {
                 lblSelectedName.setText("Tên: " + selected.getName());
                 lblSelectedPhone.setText("SĐT: " + selected.getPhone());
                 // imgSelectedAvatar.setImage(...); nếu có
             }
         });

         lblTotalBookings.setText("Tổng lượt đặt: " + bookingList.size());
         bookingTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
         Platform.runLater(() -> {
             // Pie chart legend
             for (Node n : expensePieChart.lookupAll(".chart-legend-item")) {
                 if (n instanceof Label label) {
                     label.setTextFill(Color.WHITE);
                 }
             }

             // Line chart legend
             for (Node n : expenseLineChart.lookupAll(".chart-legend-item")) {
                 if (n instanceof Label label) {
                     label.setTextFill(Color.WHITE);
                 }
             }

             // Axis labels
             Label xAxisLabel = (Label) expenseLineChart.getXAxis().lookup(".axis-label");
             if (xAxisLabel != null) xAxisLabel.setTextFill(Color.WHITE);

             Label yAxisLabel = (Label) expenseLineChart.getYAxis().lookup(".axis-label");
             if (yAxisLabel != null) yAxisLabel.setTextFill(Color.WHITE);

             // Axis tick labels
             expenseLineChart.getXAxis().lookupAll(".axis-tick-label").forEach(n -> {
                 if (n instanceof Label label) label.setTextFill(Color.WHITE);
             });

             expenseLineChart.getYAxis().lookupAll(".axis-tick-label").forEach(n -> {
                 if (n instanceof Label label) label.setTextFill(Color.WHITE);
             });

             // Pie chart label
             for (Node n : expensePieChart.lookupAll(".chart-pie-label")) {
                 if (n instanceof Label label) {
                     label.setTextFill(Color.WHITE);
                 }
             }
         });

         // ✅ An toàn khi load ảnh
         InputStream imageStream = getClass().getResourceAsStream("/com/quanlyks/images/phong101.jpg");

         if (imageStream != null) {
             Image image = new Image(imageStream, 0, 0, true, true); // Không scale kích thước
             roomImage.setImage(image);
             roomImage.setSmooth(true); // Khử răng cưa khi resize
             roomImage.setPreserveRatio(false); // Cho phép kéo full nếu ImageView đã đặt fitWidth
         }


// ✨ Hiệu ứng Glow + ColorAdjust cho logo
        Glow glow = new Glow(0.3);
        ColorAdjust colorAdjust = new ColorAdjust();
        colorAdjust.setInput(glow);

// ✅ Đảm bảo imgLogo không null
        if (imgLogo != null) {
            imgLogo.setEffect(colorAdjust);
        }
        // Gán hiệu ứng tổng cho logo

        for (Node n : expensePieChart.lookupAll(".chart-legend-item")) {
            if (n instanceof Label) {
                ((Label) n).setTextFill(Color.WHITE); // dùng javafx.scene.paint.Color
            }
        }

        for (Node n : expenseLineChart.lookupAll(".chart-legend-item")) {
            if (n instanceof Label) {
                ((Label) n).setTextFill(Color.WHITE);
            }
        }

// ✅ Fix trục X/Y
        Label xAxisLabel = (Label) xAxis.lookup(".axis-label");
        if (xAxisLabel != null) xAxisLabel.setTextFill(Color.WHITE);

        Label yAxisLabel = (Label) yAxis.lookup(".axis-label");
        if (yAxisLabel != null) yAxisLabel.setTextFill(Color.WHITE);

        xAxis.lookupAll(".axis-tick-label").forEach(t -> {
            if (t instanceof Label) ((Label) t).setTextFill(Color.WHITE);
        });
        yAxis.lookupAll(".axis-tick-label").forEach(t -> {
            if (t instanceof Label) ((Label) t).setTextFill(Color.WHITE);
        });

// Hiệu ứng lấp lánh sáng mờ (Glow)
        Timeline glowTimeline = new Timeline(
                new KeyFrame(Duration.seconds(0), new KeyValue(glow.levelProperty(), 0.3)),
                new KeyFrame(Duration.seconds(1.5), new KeyValue(glow.levelProperty(), 0.85)),
                new KeyFrame(Duration.seconds(3), new KeyValue(glow.levelProperty(), 0.3))
        );
        glowTimeline.setCycleCount(Animation.INDEFINITE);
        glowTimeline.setAutoReverse(true);
        glowTimeline.play();

// Hiệu ứng màu lấp lánh (Hue chuyển tông)
        Timeline colorTimeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(colorAdjust.hueProperty(), -0.15)),
                new KeyFrame(Duration.seconds(4), new KeyValue(colorAdjust.hueProperty(), 0.15))
        );
        colorTimeline.setCycleCount(Animation.INDEFINITE);
        colorTimeline.setAutoReverse(true);
        colorTimeline.play();

        // Initialize table columns for Guest
        colGuestId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        colGuestName.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getName()));
        colGuestPhone.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPhone()));
        tableGuests.setItems(guestList);

        // Initialize table columns for Booking (Cancel tab)
        colBookingId.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        colBookingGuest.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getGuest().getName()));
        colBookingRoom.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getRoom().getNumber()).asObject());
        colBookingCheckIn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCheckIn()));
        colBookingCheckOut.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getCheckOut()));
        tableBookings.setItems(bookingList);
         // 🌟 Hiển thị biểu tượng VIP nếu khách đặt từ 5 ngày trở lên
         colBookingGuest.setCellFactory(column -> new TableCell<Booking, String>() {
             @Override
             protected void updateItem(String guestName, boolean empty) {
                 super.updateItem(guestName, empty);
                 if (empty || guestName == null) {
                     setText(null);
                     setGraphic(null);
                 } else {
                     Booking booking = getTableView().getItems().get(getIndex());
                     long days = ChronoUnit.DAYS.between(booking.getCheckIn(), booking.getCheckOut());

                     Label nameLabel = new Label(guestName);
                     nameLabel.setStyle("-fx-font-weight: bold;");

                     if (days >= 5) {
                         Label vipIcon = new Label("👑");
                         vipIcon.setStyle("-fx-font-size: 14px; -fx-text-fill: gold;");
                         HBox box = new HBox(5, nameLabel, vipIcon);
                         box.setAlignment(Pos.CENTER_LEFT);
                         setGraphic(box);
                     } else {
                         setGraphic(nameLabel);
                     }
                 }
             }
         });


         // Initialize table columns for Expense
        colExpenseDesc.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDescription()));
        colExpenseAmount.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getAmount()));
        colExpenseDate.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleObjectProperty<>(cellData.getValue().getDate()));
        tableExpenses.setItems(expenseList);

        // Load sample data (initial guests, rooms, a booking, and an expense)
        loadSampleData();


         // Setup combo box options
         comboGuest.setItems(guestList);


// ✅ Đúng: Gán danh sách phòng thực tế vào comboBox
         comboRoomType.setItems(FXCollections.observableArrayList(RoomDAO.getAllRooms()));

         loadBookings();
         loadGuestsForBooking();
         loadRoomsForBooking();

// ✅ Gọi cập nhật thống kê và chiều cao table sau khi FXML load xong
         Platform.runLater(() -> {
             updateBookingStats();
             adjustBookingTableHeight();
             showDailyQuote(); // Phải gọi ở đây để hiển thị câu nói
         });




         // Set default dates for date pickers
        dpCheckIn.setValue(LocalDate.now());
        dpCheckOut.setValue(LocalDate.now().plusDays(1));

        // Update finance labels and chart with initial data
        updateFinanceUI();
        updatePieChartRevenue();
        // Display current logged-in username
        if (UserManager.getCurrentUser() != null) {
            lblUser.setText("Người dùng: " + UserManager.getCurrentUser().getUsername());
        }
        Platform.runLater(() -> adjustBookingTableHeight());

         RoomStore.getRoomList().addListener((ListChangeListener<Room>) change -> {
             Platform.runLater(this::loadRoomsForBooking); // tự động cập nhật combo box chọn phòng
         });

         // Load ban đầu
         loadRoomsForBooking();
         String[] quotes = {
                 "👋 Chào mừng bạn đến với hệ thống quản lý khách!",
                 "🌟 Mỗi vị khách là một hành trình thú vị.",
                 "💼 Hãy để dịch vụ bắt đầu bằng sự chuyên nghiệp!",
                 "📈 Khách hài lòng là tài sản lớn nhất của khách sạn.",
                 "🎯 Hãy tạo ra trải nghiệm đáng nhớ cho từng vị khách."
         };
         // 1. Hiển thị câu chào ngẫu nhiên
         lblWelcomeQuote.setText(quotes[new Random().nextInt(quotes.length)]);

// 2. Cài đặt hiển thị avatar cho cột colGuestAvatar
         colGuestAvatar.setCellValueFactory(data -> new ReadOnlyObjectWrapper<>(data.getValue()));

         colGuestAvatar.setCellFactory(column -> new TableCell<Guest, Guest>() {
             private final ImageView avatarView;

             {
                 // Đảm bảo ảnh tồn tại, và tránh lỗi NullPointerException
                 InputStream avatarStream = getClass().getResourceAsStream("/com/quanlyks/images/avatar.png");
                 Image avatarImg = avatarStream != null
                         ? new Image(avatarStream, 30, 30, true, true)
                         : new Image("https://via.placeholder.com/30"); // fallback nếu ảnh lỗi

                 avatarView = new ImageView(avatarImg);
                 avatarView.setFitWidth(30);
                 avatarView.setFitHeight(30);
                 avatarView.setClip(new javafx.scene.shape.Circle(15, 15, 15)); // Avatar hình tròn
             }

             @Override
             protected void updateItem(Guest guest, boolean empty) {
                 super.updateItem(guest, empty);
                 if (empty || guest == null) {
                     setGraphic(null);
                 } else {
                     Tooltip tooltip = new Tooltip("👤 " + guest.getName() + "\n📞 " + guest.getPhone());
                     Tooltip.install(avatarView, tooltip);
                     setGraphic(avatarView);
                 }
             }
         });
         // ✅ Ràng buộc ngày nhận phải trước ngày trả
         dpCheckIn.valueProperty().addListener((obs, oldVal, newVal) -> {
             LocalDate checkOutDate = dpCheckOut.getValue();
             if (newVal != null && checkOutDate != null && newVal.isAfter(checkOutDate)) {
                 Alert alert = new Alert(Alert.AlertType.WARNING);
                 alert.setTitle("Cảnh báo ngày");
                 alert.setHeaderText("❌ Ngày nhận phải trước ngày trả");
                 alert.setContentText("Vui lòng chọn lại ngày hợp lệ.");
                 alert.showAndWait();
                 dpCheckIn.setValue(checkOutDate.minusDays(1));
             }
         });

         dpCheckOut.valueProperty().addListener((obs, oldVal, newVal) -> {
             LocalDate checkInDate = dpCheckIn.getValue();
             if (newVal != null && checkInDate != null && newVal.isBefore(checkInDate)) {
                 Alert alert = new Alert(Alert.AlertType.WARNING);
                 alert.setTitle("Cảnh báo ngày");
                 alert.setHeaderText("❌ Ngày trả không được trước ngày nhận");
                 alert.setContentText("Vui lòng chọn lại ngày hợp lệ.");
                 alert.showAndWait();
                 dpCheckOut.setValue(checkInDate.plusDays(1));
             }
         });
         Platform.runLater(() -> {
             // Tự động phóng to font theo chiều rộng cửa sổ
             Scene scene = lblUser.getScene(); // lấy scene từ bất kỳ node nào

             scene.widthProperty().addListener((obs, oldWidth, newWidth) -> {
                 double w = newWidth.doubleValue();
                 double fontSize = Math.max(12, w / 100); // ví dụ 1200px → 12pt

                 // Áp dụng font cho các bảng
                 tableBookings.setStyle("-fx-font-size: " + fontSize + "px;");
                 tableGuests.setStyle("-fx-font-size: " + fontSize + "px;");
                 tableExpenses.setStyle("-fx-font-size: " + fontSize + "px;");
                 bookingTable.setStyle("-fx-font-size: " + fontSize + "px;");

                 // Label chính
                 lblUser.setStyle("-fx-font-size: " + (fontSize + 2) + "px;");
                 lblBookingNotice.setStyle("-fx-font-size: " + fontSize + "px;");
                 lblWelcomeQuote.setStyle("-fx-font-size: " + fontSize + "px;");
                 lblTotalRevenue.setStyle("-fx-font-size: " + fontSize + "px;");
                 lblTotalExpense.setStyle("-fx-font-size: " + fontSize + "px;");
                 lblProfit.setStyle("-fx-font-size: " + fontSize + "px;");
             });

             // Auto-bind width cho các cột trong bảng Hủy phòng (tableBookings)
             colBookingId.prefWidthProperty().bind(tableBookings.widthProperty().multiply(0.05));
             colBookingGuest.prefWidthProperty().bind(tableBookings.widthProperty().multiply(0.25));
             colBookingRoom.prefWidthProperty().bind(tableBookings.widthProperty().multiply(0.15));
             colBookingCheckIn.prefWidthProperty().bind(tableBookings.widthProperty().multiply(0.25));
             colBookingCheckOut.prefWidthProperty().bind(tableBookings.widthProperty().multiply(0.25));
         });
         // Giúp ảnh nền co giãn theo cửa sổ
         Platform.runLater(() -> {
             Scene scene = lblUser.getScene();
             roomImage.fitWidthProperty().bind(scene.widthProperty());
             roomImage.fitHeightProperty().bind(scene.heightProperty());
         });

         comboRoomType.setOnAction(e -> {
             Room selected = comboRoomType.getSelectionModel().getSelectedItem();
             if (selected != null) {
                 lblRoomType.setText("Loại: " + selected.getType());
                 lblRoomPrice.setText("Giá: " + selected.getPrice() + " VND");
                 lblRoomFeatures.setText("Tiện nghi: " + selected.getDescription());
                 roomInfoBox.setVisible(true);
             } else {
                 roomInfoBox.setVisible(false);
             }
         });
         Platform.runLater(() -> {
             Scene scene = btnSwitchTheme.getScene();
             if (scene != null) {
                 scene.getStylesheets().clear(); // Xoá theme cũ
                 scene.getStylesheets().add(
                         getClass().getResource("/com/quanlyks/style.css").toExternalForm()
                 ); // ✅ Áp dụng file style.css làm giao diện mặc định
             }
         });






     }

    private void adjustBookingTableHeight() {
        int rowCount = tableBookings.getItems().size();
        double rowHeight = 40; // hoặc setFixedCellSize và dùng getFixedCellSize()
        double headerHeight = 30; // tùy FXML thực tế, bạn có thể điều chỉnh

        double totalHeight = rowCount * rowHeight + headerHeight;
        double maxHeight = 400; // giới hạn tối đa để không tràn giao diện

        tableBookings.setPrefHeight(Math.min(totalHeight, maxHeight));
    }

    private void updateBookingStats() {
        // Đếm tổng số lượt đặt
        lblTotalBookings.setText(String.valueOf(bookingList.size()));

        // Đếm số đặt phòng có ngày trả là hôm nay (coi như bị hủy)
        long todayCount = bookingList.stream()
                .filter(b -> LocalDate.now().equals(b.getCheckOut()))
                .count();
        lblTodayCanceled.setText("Lượt hủy hôm nay: " + todayCount);


        // Nếu danh sách trống thì hiển thị thông báo
        if (bookingList.isEmpty()) {
            lblBookingNotice.setText("Hiện chưa có dữ liệu đặt phòng.");
        } else {
            lblBookingNotice.setText("");
        }
    }



    private void loadSampleData() {
        // Load guests from DB
        guestList.clear();
        guestList.addAll(com.quanlyks.db.GuestDAO.getAllGuests());

        // Load rooms from DB
        roomList.clear();
        roomList.addAll(com.quanlyks.db.RoomDAO.getAllRooms());

        // Load bookings from DB
        bookingList.clear();
        bookingList.addAll(com.quanlyks.db.BookingDAO.getAllBookings());

        // Load expenses from DB
        expenseList.clear();
        expenseList.addAll(com.quanlyks.db.ExpenseDAO.getAllExpenses());
    }

    private Set<String> getRoomTypes() {
        Set<String> types = new HashSet<>();
        for (Room r : roomList) {
            types.add(r.getType());
        }
        return types;
    }
    @FXML
    private void handleToggleDarkMode(ActionEvent event) {
        Scene scene = lblUser.getScene(); // Hoặc rootPane.getScene()
        if (!scene.getStylesheets().contains("/com/quanlyks/dark-theme.css")) {
            scene.getStylesheets().add(getClass().getResource("/com/quanlyks/dark-theme.css").toExternalForm());
        } else {
            scene.getStylesheets().remove(getClass().getResource("/com/quanlyks/dark-theme.css").toExternalForm());
        }
    }
    @FXML
    private void toggleTheme() {
        Main.isDarkMode = !Main.isDarkMode;
        Scene scene = lblUser.getScene(); // Lấy scene hiện tại
        Main.applyTheme(scene);           // Gọi lại hàm áp dụng theme
    }


    @FXML
    private void handleOpenRoomManager() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/quanlyks/RoomManager.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Quản lý phòng");
            stage.setScene(new Scene(root));
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private ImageView generateQRCode(String data) {
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 150, 150);
            BufferedImage bufferedImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            return new ImageView(SwingFXUtils.toFXImage(bufferedImage, null));
        } catch (Exception e) {
            e.printStackTrace();
            return new ImageView();
        }
    }




    @FXML
    private void handleAddGuest(ActionEvent event) {
        String name = txtGuestName.getText().trim();
        String phone = txtGuestPhone.getText().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            lblGuestMessage.setText("Vui lòng điền tên và SĐT khách!");
            return;
        }

        Guest newGuest = new Guest(name, phone);
        boolean success = GuestDAO.addGuest(newGuest);
        if (success) {
            lblGuestMessage.setText("Thêm khách thành công.");
            loadSampleData();         // ✅ Reload lại data
            updateFinanceUI();        // ✅ Cập nhật thống kê
            updatePieChartRevenue();  // ✅ Cập nhật biểu đồ tròn
            txtGuestName.clear();
            txtGuestPhone.clear();
            txtSearchGuest.clear();
            comboGuest.setItems(guestList);
        } else {
            lblGuestMessage.setText("Lỗi khi thêm khách.");
            System.err.println("❌ Không thể thêm khách: " + name + " - " + phone);
        }
    }




    @FXML
    private void handleDeleteGuest(ActionEvent event) {
        Guest selected = tableGuests.getSelectionModel().getSelectedItem();
        if (selected == null) {
            lblGuestMessage.setText("Hãy chọn khách để xóa!");
            return;
        }

        boolean deleted = com.quanlyks.db.GuestDAO.deleteGuest(selected.getId());
        if (deleted) {
            lblGuestMessage.setText("Đã xóa khách: " + selected.getName());
            loadSampleData();         // ✅ Reload lại data
            updateFinanceUI();        // ✅ Cập nhật thống kê
            updatePieChartRevenue();  // ✅ Cập nhật biểu đồ tròn
            txtSearchGuest.clear();
            comboGuest.setItems(guestList);
        } else {
            lblGuestMessage.setText("Xóa khách thất bại.");
        }
    }

    @FXML
    private void handleSearchGuest(ActionEvent event) {
        String keyword = txtSearchGuest.getText().trim().toLowerCase();
        if (keyword.isEmpty()) {
            loadGuestsFromDatabase();
            lblGuestMessage.setText("");
        } else {
            ObservableList<Guest> filtered = FXCollections.observableArrayList(
                    com.quanlyks.db.GuestDAO.searchGuestsByName(keyword)
            );
            tableGuests.setItems(filtered);
            lblGuestMessage.setText("Tìm thấy " + filtered.size() + " kết quả.");
        }
    }

    @FXML
    private void handleBookRoom(ActionEvent event) {
        Guest guest = comboGuest.getSelectionModel().getSelectedItem();
        Room selectedRoom = comboRoomType.getSelectionModel().getSelectedItem(); // ✅ Lấy Room

        LocalDate checkIn = dpCheckIn.getValue();
        LocalDate checkOut = dpCheckOut.getValue();

        if (guest == null || selectedRoom == null || checkIn == null || checkOut == null) {
            lblBookingStatus.setText("Vui lòng điền đầy đủ thông tin đặt phòng!");
            return;
        }

        if (!checkOut.isAfter(checkIn)) {
            lblBookingStatus.setText("Ngày trả phải sau ngày nhận!");
            return;
        }

        // ✅ Tìm phòng cùng loại còn trống và không bị trùng lịch
        Room availableRoom = null;
        String typeToBook = selectedRoom.getType();

        for (Room r : roomList) {
            if (r.getType().equals(typeToBook) && r.getStatus().equals("Trống")) {
                boolean overlaps = false;

                for (Booking b : bookingList) {
                    if (b.getRoom().equals(r)) {
                        boolean isBefore = checkOut.compareTo(b.getCheckIn()) <= 0;
                        boolean isAfter = checkIn.compareTo(b.getCheckOut()) >= 0;

                        if (!(isBefore || isAfter)) {
                            overlaps = true;
                            System.out.println("⛔ Trùng lịch với phòng: " + r.getNumber());
                            System.out.println("Phòng đã đặt từ: " + b.getCheckIn() + " đến " + b.getCheckOut());
                            break;
                        }
                    }
                }

                if (!overlaps) {
                    availableRoom = r;
                    break;
                }
            }
        }

        if (availableRoom != null) {
            Booking newBooking = new Booking(guest, availableRoom, checkIn, checkOut);
            if (BookingDAO.addBooking(newBooking)) {
                bookingList.add(newBooking);
                availableRoom.setStatus("Đã đặt");
                lblBookingStatus.setText("✅ Đã đặt phòng " + availableRoom.getNumber() + " cho " + guest.getName());

                updateFinanceUI();
                updatePieChartRevenue();
                tableBookings.refresh();
            } else {
                lblBookingStatus.setText("❌ Không thể lưu vào cơ sở dữ liệu!");
            }
        } else {
            lblBookingStatus.setText("❌ Không có phòng trống cho loại " + typeToBook);
        }
    }


    @FXML
    private void handlePrintInvoice() {
        Booking selected = bookingTable.getSelectionModel().getSelectedItem();

        // ==== Bên trái: Nội dung hóa đơn ====
        VBox infoBox = new VBox(10);
        infoBox.setPadding(new Insets(20));
        infoBox.setAlignment(Pos.TOP_LEFT);

        infoBox.setStyle("""
        -fx-background-color: white;
        -fx-border-color: #ccc;
        -fx-border-radius: 10;
        -fx-background-radius: 10;
        """);

        Label hotelName = new Label("🛏️ VTuu Hotel");
        hotelName.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label title = new Label("HÓA ĐƠN ĐẶT PHÒNG");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 10 0;");

        Label guest = new Label("👤 Khách: " + selected.getGuest().getName());
        Label room = new Label("🏨 Phòng: " + selected.getRoom().getNumber());
        Label checkin = new Label("📅 Ngày nhận: " + selected.getCheckIn());
        Label checkout = new Label("📅 Ngày trả: " + selected.getCheckOut());

        Label total = new Label("💰 Tổng tiền: " + String.format("%,.0f VNĐ", selected.calculateTotalCost()));
        total.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

        ImageView qrCode = generateQRCode("https://drive.google.com/file/d/1-e4vKLvZYWLjtFh2acy_KlMk5dPBs6cx/view?usp=drive_link");


        Label qrText = new Label("Quét mã để kiểm tra thông tin liên lạc với chủ dự án");
        qrText.setStyle("-fx-font-size: 12px; -fx-padding: 5 0 0 0;");

        Label thank = new Label(" Cảm ơn quý khách đã sử dụng VTuu Hotel");
        thank.setStyle("-fx-text-fill: #3498db; -fx-font-weight: bold; -fx-padding: 10 0 0 0;");

        infoBox.getChildren().addAll(hotelName, title, guest, room, checkin, checkout, total, qrCode, qrText, thank);

        // ==== Bên phải: logo VKU ====
        Image image = new Image(getClass().getResourceAsStream("/com/quanlyks/images/logVKU.png"));
        ImageView logo = new ImageView(image);
        logo.setFitWidth(120);
        logo.setPreserveRatio(true);

        VBox logoBox = new VBox(logo);
        logoBox.setAlignment(Pos.CENTER_RIGHT);
        logoBox.setPadding(new Insets(0, 20, 0, 10));

        // ==== Layout ngang chứa cả hóa đơn và logo ====
        HBox root = new HBox(20);
        root.setAlignment(Pos.CENTER_LEFT);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(infoBox, logoBox);

        // ==== In hóa đơn ====
        PrinterJob job = PrinterJob.createPrinterJob();
        if (job != null && job.showPrintDialog(lblUser.getScene().getWindow())) {
            if (job.printPage(root)) {
                job.endJob();
            }
        }
    }


    @FXML
    private void handleCancelBooking(ActionEvent event) {
        Booking selected = tableBookings.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Vui lòng chọn một đặt phòng để hủy!");
            alert.show();
            return;
        }

        boolean success = BookingDAO.deleteBooking(selected.getId());
        if (success) {
            // Gọi lại loadBookings để cập nhật TableView
            loadBookings();
            updateFinanceUI();
            updatePieChartRevenue();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText("✅ Đã hủy đặt phòng thành công!");
            alert.show();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("❌ Không thể hủy đặt phòng! Vui lòng thử lại.");
            alert.show();
        }
    }


    @FXML
    private void handleAddExpense(ActionEvent event) {
        String desc = txtExpenseDesc.getText().trim();
        String amountStr = txtExpenseAmount.getText().trim();
        if (desc.isEmpty() || amountStr.isEmpty()) {
            // Require both fields
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            // Invalid amount format
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Số tiền không hợp lệ!");
            alert.show();
            return;
        }
        // Add new expense
        Expense newExp = new Expense(desc, amount, LocalDate.now());
        if (com.quanlyks.db.ExpenseDAO.addExpense(newExp)) {
            loadSampleData();         // ✅ Reload lại data
            updateFinanceUI();        // ✅ Cập nhật thống kê
            updatePieChartRevenue();  // ✅ Cập nhật biểu đồ tròn
        }

        txtExpenseDesc.clear();
        txtExpenseAmount.clear();
        // Update finance totals and chart
        updateFinanceUI();
        updatePieChartRevenue();
        // Refresh expense table
        tableExpenses.refresh();
    }

    private void updateFinanceUI() {
        double totalRev = 0.0;
        for (Booking b : bookingList) {
            totalRev += b.getTotalCost();
        }

        double totalExp = 0.0;
        for (Expense ex : expenseList) {
            totalExp += ex.getAmount();
        }

        double profit = totalRev - totalExp;

        // Hiển thị tổng doanh thu, chi phí, lợi nhuận
        lblTotalRevenue.setText(String.format("%.2f", totalRev));
        lblTotalExpense.setText(String.format("%.2f", totalExp));
        lblProfit.setText(String.format("%.2f", profit));

        // --- Cập nhật BarChart: Doanh thu / Chi phí / Lợi nhuận theo ngày ---
        XYChart.Series<String, Number> seriesRevenue = new XYChart.Series<>();
        seriesRevenue.setName("Doanh thu");

        XYChart.Series<String, Number> seriesExpense = new XYChart.Series<>();
        seriesExpense.setName("Chi phí");

        XYChart.Series<String, Number> seriesProfit = new XYChart.Series<>();
        seriesProfit.setName("Lợi nhuận");

        // Gộp dữ liệu theo ngày
        Map<LocalDate, Double> revenueByDay = new TreeMap<>();
        for (Booking b : bookingList) {
            LocalDate day = b.getCheckIn();
            revenueByDay.put(day, revenueByDay.getOrDefault(day, 0.0) + b.getTotalCost());
        }

        Map<LocalDate, Double> expenseByDay = new TreeMap<>();
        for (Expense e : expenseList) {
            LocalDate day = e.getDate();
            expenseByDay.put(day, expenseByDay.getOrDefault(day, 0.0) + e.getAmount());
        }

        // Tạo danh sách ngày đầy đủ
        Set<LocalDate> allDays = new TreeSet<>();
        allDays.addAll(revenueByDay.keySet());
        allDays.addAll(expenseByDay.keySet());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        double maxY = 0;

        for (LocalDate day : allDays) {
            String label = day.format(formatter);
            double rev = revenueByDay.getOrDefault(day, 0.0);
            double exp = expenseByDay.getOrDefault(day, 0.0);
            double prof = rev - exp;

            seriesRevenue.getData().add(new XYChart.Data<>(label, rev));
            seriesExpense.getData().add(new XYChart.Data<>(label, exp));
            seriesProfit.getData().add(new XYChart.Data<>(label, prof));

            maxY = Math.max(maxY, Math.max(rev, Math.max(exp, prof)));
        }

        // Clear cũ và add mới
        barChart.getData().clear();
        barChart.getData().addAll(seriesRevenue, seriesExpense, seriesProfit);

        // Cấu hình trục Y
        yAxis.setAutoRanging(false);
        yAxis.setLowerBound(0);
        yAxis.setUpperBound(maxY + 5_000_000);
        yAxis.setTickUnit(5_000_000);

        // --- Cập nhật PieChart (Tỉ lệ chi phí) ---
        Map<String, Double> categoryTotals = new HashMap<>();
        for (Expense exp : expenseList) {
            String desc = exp.getDescription().toLowerCase();
            String category;
            if (desc.contains("điện") || desc.contains("nước") || desc.contains("internet")) {
                category = "Điện/Nước/Internet";
            } else if (desc.contains("dịch vụ") || desc.contains("giặt") || desc.contains("bảo trì")) {
                category = "Dịch vụ/Bảo trì";
            } else {
                category = "Khác";
            }
            categoryTotals.put(category, categoryTotals.getOrDefault(category, 0.0) + exp.getAmount());
        }

        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList();
        for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
            pieData.add(new PieChart.Data(entry.getKey(), entry.getValue()));
        }
        expensePieChart.setData(pieData);

        // --- Cập nhật LineChart (Chi phí theo thời gian) ---
        expenseLineChart.getData().clear();
        XYChart.Series<String, Number> expenseSeries = new XYChart.Series<>();
        expenseSeries.setName("Chi phí");

        for (Map.Entry<LocalDate, Double> entry : expenseByDay.entrySet()) {
            String dayLabel = entry.getKey().format(formatter);
            expenseSeries.getData().add(new XYChart.Data<>(dayLabel, entry.getValue()));
        }

        expenseLineChart.getData().add(expenseSeries);
    }


    private void loadBookings() {
        bookingList = FXCollections.observableArrayList(BookingDAO.getAllBookings());
        bookingTable.setItems(bookingList);

        bookingIdColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()).asObject());
        guestNameColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getGuest().getName()));
        roomNumberColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getRoom().getNumber()).asObject());
        checkInColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getCheckIn()));
        checkOutColumn.setCellValueFactory(data -> new javafx.beans.property.SimpleObjectProperty<>(data.getValue().getCheckOut()));
    }

    private void loadGuestsForBooking() {
        cbBookingGuest.setItems(FXCollections.observableArrayList(GuestDAO.getAllGuests()));
    }

    private void loadRoomsForBooking() {
        cbBookingRoom.setItems(FXCollections.observableArrayList(RoomDAO.getAllRooms()));
    }

    @FXML
    private void handleAddBooking() {
        Guest guest = cbBookingGuest.getValue();
        Room room = cbBookingRoom.getValue();
        LocalDate checkIn = cbCheckIn.getValue();
        LocalDate checkOut = cbCheckOut.getValue();

        if (guest != null && room != null && checkIn != null && checkOut != null) {
            // ❌ Kiểm tra ngày nhận phải trước ngày trả
            if (!checkIn.isBefore(checkOut)) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setHeaderText("Ngày không hợp lệ");
                alert.setContentText("❌ Ngày nhận phòng phải trước ngày trả phòng!");
                alert.show();
                return;
            }

            Booking booking = new Booking(0, guest, room, checkIn, checkOut);
            if (BookingDAO.addBooking(booking)) {
                bookingList.add(booking); // ✅ nếu lưu thành công thì mới thêm vào danh sách
                loadSampleData();         // ✅ Reload lại data
                updateFinanceUI();        // ✅ Cập nhật thống kê
                updatePieChartRevenue();  // ✅ Cập nhật biểu đồ tròn
                clearBookingForm();

                // ✅ Thông báo thành công
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setHeaderText("Thành công");
                alert.setContentText("🎉 Đặt phòng thành công!");
                alert.show();

            } else {
                // ❌ Thông báo lỗi SQL
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setHeaderText("Lỗi hệ thống");
                alert.setContentText("❌ Không thể lưu đặt phòng vào cơ sở dữ liệu.");
                alert.show();
            }
        }
    }




    @FXML
    private void handleDeleteBooking() {
        Booking selected = bookingTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (BookingDAO.deleteBooking(selected.getId())) {
                loadSampleData();         // ✅ Reload lại data
                updateFinanceUI();        // ✅ Cập nhật thống kê
                updatePieChartRevenue();  // ✅ Cập nhật biểu đồ tròn
            }
        }
    }

    private void clearBookingForm() {
        cbBookingGuest.setValue(null);
        cbBookingRoom.setValue(null);
        cbCheckIn.setValue(null);
        cbCheckOut.setValue(null);
    }
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Thông báo");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


    public Button getBtnViewHistory() {
        return btnViewHistory;
    }

    public void setBtnViewHistory(Button btnViewHistory) {
        this.btnViewHistory = btnViewHistory;
    }
    @FXML
    private void handleSwitchTheme(ActionEvent event) {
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

}
