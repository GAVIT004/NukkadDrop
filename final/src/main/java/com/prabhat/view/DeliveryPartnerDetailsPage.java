package com.prabhat.view;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class DeliveryPartnerDetailsPage {

    private Stage mainStage;
    private final MockDriver driver;

    // Theme Colors
    private final String ACCENT_COLOR = "#3498db";
    private final String TEXT_DARK = "#0f172a";
    private final String TEXT_MUTED = "#64748b";
    private final String BG_COLOR = "#f8fafc";
    private final String CARD_BG = "#ffffff";
    private final String BORDER_COLOR = "#e2e8f0";

    // 1. CONSTRUCTOR
    public DeliveryPartnerDetailsPage(MockDriver d) {
        this.driver = d;
    }

    public Parent createScene(Stage stage) {
        this.mainStage = stage;

        StackPane rootStack = new StackPane();
        rootStack.setStyle("-fx-background-color: " + BG_COLOR + "; -fx-font-family: 'Arial', sans-serif;");

        BorderPane mainLayout = new BorderPane();

        // --- Left Sidebar (Simplified version for context) ---
        VBox sidebar = createSidebar();
        mainLayout.setLeft(sidebar);

        // --- Top Bar ---
        HBox topBar = createTopBar();
        mainLayout.setTop(topBar);

        // --- Main Content ---
        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(30, 50, 40, 50));
        mainContent.setMaxWidth(1100);

        // 7. BACK BUTTON
        Button backBtn = new Button("← Back to Fleet");
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + ACCENT_COLOR + "; -fx-font-weight: bold; -fx-cursor: hand; -fx-font-size: 14px;");
        backBtn.setOnAction(e -> {
            mainStage.getScene().setRoot(new DeliveryPartnerListPage().createScene(mainStage));
        });

        // 2. HEADER CARD
        VBox headerCard = createHeaderCard();

        // 4. PERFORMANCE STATS
        GridPane statsGrid = createStatsGrid();

        // Horizontal Layout for Details and History
        HBox detailRow = new HBox(25);
        
        // 3. DRIVER INFO & 5. ACTIONS
        VBox infoSection = createInfoSection();
        
        // 6. DELIVERY HISTORY
        VBox historySection = createHistorySection();

        HBox.setHgrow(historySection, Priority.ALWAYS);
        detailRow.getChildren().addAll(infoSection, historySection);

        mainContent.getChildren().addAll(backBtn, headerCard, statsGrid, detailRow);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        mainLayout.setCenter(scrollPane);

        rootStack.getChildren().add(mainLayout);

        // 9. ANIMATIONS (Fade-in)
        rootStack.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(500), rootStack);
        ft.setToValue(1.0);
        ft.play();

        return rootStack;
    }

    private VBox createHeaderCard() {
        HBox card = new HBox(25);
        card.setPadding(new Insets(30));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle("-fx-background-color: " + CARD_BG + "; -fx-background-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 15, 0, 0, 4);");

        Circle avatarClip = new Circle(45, 45, 45);
        ImageView avatar = new ImageView(new Image(driver.imageUrl));
        avatar.setFitWidth(90); avatar.setFitHeight(90);
        avatar.setClip(avatarClip);

        VBox meta = new VBox(5);
        Text name = new Text(driver.name);
        name.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        name.setFill(Color.web(TEXT_DARK));

        Text phone = new Text("📞 " + driver.phone);
        phone.setFill(Color.web(TEXT_MUTED));

        Label statusBadge = new Label(driver.status);
        statusBadge.setStyle("-fx-background-color: " + (driver.status.equals("Online") ? "#d1fae5" : "#fee2e2") + "; " +
                            "-fx-text-fill: " + (driver.status.equals("Online") ? "#059669" : "#ef4444") + "; " +
                            "-fx-padding: 5 12; -fx-background-radius: 10; -fx-font-weight: bold;");

        meta.getChildren().addAll(name, phone, statusBadge);

        card.getChildren().addAll(avatar, meta);
        return new VBox(card);
    }

    private GridPane createStatsGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(20);

        grid.add(createStatCard("Total Deliveries", driver.deliveries, "📦"), 0, 0);
        grid.add(createStatCard("Success Rate", "98.2%", "📈"), 1, 0);
        grid.add(createStatCard("Avg. Time", "22 min", "⏱"), 2, 0);
        grid.add(createStatCard("Earnings", "₹14,250", "💰"), 3, 0);

        return grid;
    }

    private VBox createStatCard(String title, String val, String icon) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(220);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.02), 10, 0, 0, 2);");

        Text iconTxt = new Text(icon); iconTxt.setFont(Font.font(20));
        Text titleTxt = new Text(title); titleTxt.setFill(Color.web(TEXT_MUTED));
        Text valTxt = new Text(val); valTxt.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        card.getChildren().addAll(iconTxt, titleTxt, valTxt);
        
        // Hover effect
        card.setOnMouseEntered(e -> card.setStyle(card.getStyle() + "-fx-border-color: " + ACCENT_COLOR + "; -fx-border-width: 0 0 3 0;"));
        card.setOnMouseExited(e -> card.setStyle(card.getStyle().replace("-fx-border-color: " + ACCENT_COLOR + "; -fx-border-width: 0 0 3 0;", "")));
        
        return card;
    }

    private VBox createInfoSection() {
        VBox container = new VBox(20);
        container.setPrefWidth(350);
        container.setPadding(new Insets(25));
        container.setStyle("-fx-background-color: white; -fx-background-radius: 12;");

        Text title = new Text("Driver Profile");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        VBox fields = new VBox(15);
        fields.getChildren().addAll(
            createInfoRow("Vehicle Info", driver.vehicle),
            createInfoRow("Rating", "⭐ " + driver.rating),
            createInfoRow("Experience", "2.5 Years (Gold Partner)")
        );

        Separator sep = new Separator();

        // 5. ACTION BUTTONS
        Button assignBtn = new Button("Assign Order");
        assignBtn.setMaxWidth(Double.MAX_VALUE);
        assignBtn.setStyle("-fx-background-color: " + ACCENT_COLOR + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12; -fx-background-radius: 8; -fx-cursor: hand;");

        Button callBtn = new Button("Call Driver");
        callBtn.setMaxWidth(Double.MAX_VALUE);
        callBtn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: " + TEXT_DARK + "; -fx-font-weight: bold; -fx-padding: 12; -fx-background-radius: 8; -fx-cursor: hand;");

        container.getChildren().addAll(title, fields, sep, assignBtn, callBtn);
        return container;
    }

    private VBox createHistorySection() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(25));
        container.setStyle("-fx-background-color: white; -fx-background-radius: 12;");

        Text title = new Text("Recent Delivery History");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));

        VBox table = new VBox(0);
        table.getChildren().addAll(
            createHistoryRow("ID #8821", "Delivered", "12:40 PM"),
            createHistoryRow("ID #8790", "Delivered", "10:15 AM"),
            createHistoryRow("ID #8655", "Delivered", "Yesterday")
        );

        container.getChildren().addAll(title, table);
        return container;
    }

    private HBox createHistoryRow(String id, String status, String time) {
        HBox row = new HBox(20);
        row.setPadding(new Insets(15, 10, 15, 10));
        row.setStyle("-fx-border-color: " + BORDER_COLOR + "; -fx-border-width: 0 0 1 0;");
        row.setAlignment(Pos.CENTER_LEFT);

        Text idT = new Text(id); idT.prefWidth(100); idT.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label stL = new Label(status); stL.setStyle("-fx-text-fill: #059669; -fx-font-weight: bold;");
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        Text tmT = new Text(time); tmT.setFill(Color.web(TEXT_MUTED));

        row.getChildren().addAll(idT, stL, sp, tmT);
        return row;
    }

    private VBox createInfoRow(String label, String value) {
        VBox v = new VBox(2);
        Text l = new Text(label); l.setFill(Color.web(TEXT_MUTED)); l.setFont(Font.font(12));
        Text val = new Text(value); val.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        v.getChildren().addAll(l, val);
        return v;
    }

    // Sidebar & Topbar stubs to match UI consistency
    private VBox createSidebar() {
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setPadding(new Insets(20));
        sidebar.setStyle("-fx-background-color: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 0);");
        Text logo = new Text("NukkadDrop.");
        logo.setFont(Font.font("Arial", FontWeight.BLACK, 22));
        logo.setFill(Color.web(ACCENT_COLOR));
        sidebar.getChildren().add(logo);
        return sidebar;
    }

    private HBox createTopBar() {
        HBox top = new HBox();
        top.setPadding(new Insets(15, 30, 15, 30));
        top.setStyle("-fx-background-color: white; -fx-border-color: " + BORDER_COLOR + "; -fx-border-width: 0 0 1 0;");
        Text t = new Text("Partner Details Dashboard");
        t.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        top.getChildren().add(t);
        return top;
    }

    // RE-USING YOUR DATA MODEL (Matches DeliveryPartnerListPage)
    public static class MockDriver {
        String name, phone, vehicle, status, rating, deliveries, imageUrl;
        public MockDriver(String name, String phone, String vehicle, String status, String rating, String deliveries, String imageUrl) {
            this.name = name; this.phone = phone; this.vehicle = vehicle;
            this.status = status; this.rating = rating; this.deliveries = deliveries; this.imageUrl = imageUrl;
        }
    }
}