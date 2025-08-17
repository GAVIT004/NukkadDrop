package com.prabhat.view;
import com.prabhat.model.BusinessOwnerDataAd;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class notification_bo {
    private VBox completedOrdersList;
    private VBox pendingOrdersList;
    private ToggleGroup pendingGroup;

    public Parent createScene(Stage primaryStage) {

        BorderPane root = new BorderPane();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #161c2e 0%, #28315b 110%);" +
            "-fx-font-family: 'Segoe UI', 'Inter', Arial, sans-serif;"
        );

        // ========== Title Bar ==========
        HBox titleBar = new HBox();
        titleBar.setAlignment(Pos.CENTER_LEFT);
        titleBar.setPadding(new Insets(20));
        titleBar.setSpacing(20);
        titleBar.setStyle(
            "-fx-background-color: linear-gradient(to right, #1d2339 60%, #162036 140%);" +
            "-fx-effect: dropshadow(gaussian, rgba(33,75,137,0.25), 10, 0.1, 0, 4);"
        );

        Label titleLabel = new Label("📦 NukkadDrop Dashboard");
        titleLabel.setFont(Font.font("Inter", FontWeight.BOLD, 24));
        titleLabel.setTextFill(Color.WHITE);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button backBtn = new Button("← Back");
        backBtn.setFont(Font.font("Inter", FontWeight.BOLD, 15));
        backBtn.setStyle(
            "-fx-background-color: #222e54;" +
            "-fx-text-fill: #59caff;" +
            "-fx-background-radius: 10;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        );
        backBtn.setOnMouseEntered(e -> backBtn.setStyle(
            "-fx-background-color: #183c68;" +
            "-fx-text-fill: #fff;" +
            "-fx-background-radius: 10;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));
        backBtn.setOnMouseExited(e -> backBtn.setStyle(
            "-fx-background-color: #222e54;" +
            "-fx-text-fill: #59caff;" +
            "-fx-background-radius: 10;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
        ));

        backBtn.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            Scene homeScene = new Scene(home.createHomePage(primaryStage), 1550, 800);
            primaryStage.setScene(homeScene);
        });

        titleBar.getChildren().addAll(titleLabel, spacer, backBtn);
        root.setTop(titleBar);

        // ========== Completed Orders ==========
        Label completedOrdersLabel = new Label("✅ Orders Completed");
        completedOrdersLabel.setFont(Font.font("Inter", FontWeight.BOLD, 16));
        completedOrdersLabel.setTextFill(Color.web("#d1eaff"));

        completedOrdersList = new VBox(8);
        completedOrdersList.getChildren().addAll(
            styledLabel("• Order #123 - Delivered"),
            styledLabel("• Order #124 - Delivered")
        );

        VBox completedOrdersBox = new VBox(10, completedOrdersLabel, completedOrdersList);
        completedOrdersBox.setPadding(new Insets(15));
        completedOrdersBox.setStyle(
            "-fx-background-color: linear-gradient(to right, #1e3558 60%, #203069 100%);" +
            "-fx-background-radius: 12;" +
            "-fx-effect: dropshadow(gaussian, #12315e55,10,0.09,0,2);"
        );
        completedOrdersBox.setPrefWidth(400);

        // ========== Pending Orders ==========
        Label pendingOrdersLabel = new Label("🕒 Pending Orders");
        pendingOrdersLabel.setFont(Font.font("Inter", FontWeight.BOLD, 16));
        pendingOrdersLabel.setTextFill(Color.web("#fff7d6"));

        pendingOrdersList = new VBox(10);
        pendingGroup = new ToggleGroup();

        addPendingOrder("Order #125 - Awaiting");
        addPendingOrder("Order #126 - Waiting for pickup");
        addPendingOrder("Order #127 - To be packed");

        Button acceptBtn = new Button("✅ Accept");
        Button rejectBtn = new Button("❌ Reject");
        styleActionButton(acceptBtn, "#23dc8b", "#181f38");
        styleActionButton(rejectBtn, "#de5846", "#fff");

        acceptBtn.setOnAction(e -> {
            RadioButton selected = (RadioButton) pendingGroup.getSelectedToggle();
            if (selected != null) {
                String orderText = selected.getText();
                pendingOrdersList.getChildren().remove(selected);
                completedOrdersList.getChildren().add(styledLabel("• " + orderText.replace("Awaiting", "Delivered")));
                BusinessOwnerDataAd.addAcceptedOrder();

                FillDeliveryInfo fillInfo = new FillDeliveryInfo();
                Scene deliveryScene = new Scene(fillInfo.createScene(primaryStage), 1550, 800);
                primaryStage.setScene(deliveryScene);
            } else {
                showAlert("Please select an order to accept.");
            }
        });

        rejectBtn.setOnAction(e -> {
            RadioButton selected = (RadioButton) pendingGroup.getSelectedToggle();
            if (selected != null) {
                pendingOrdersList.getChildren().remove(selected);
            } else {
                showAlert("Please select an order to reject.");
            }
        });

        HBox actionButtons = new HBox(13, acceptBtn, rejectBtn);
        actionButtons.setAlignment(Pos.CENTER_LEFT);

        VBox pendingOrdersBox = new VBox(10, pendingOrdersLabel, pendingOrdersList, actionButtons);
        pendingOrdersBox.setPadding(new Insets(15));
        pendingOrdersBox.setStyle(
            "-fx-background-color: linear-gradient(to right, #222b46 70%, #18203b 120%);" +
            "-fx-background-radius: 12;" +
            "-fx-effect: dropshadow(gaussian, #133a6e33,10,0.07,0,2);"
        );
        pendingOrdersBox.setPrefWidth(400);

        HBox orderPanels = new HBox(36, completedOrdersBox, pendingOrdersBox);
        orderPanels.setAlignment(Pos.TOP_CENTER);
        orderPanels.setPadding(new Insets(24));

        // ========== Order Details Section ==========
        VBox centerPanel = new VBox(20,
            createOrderDetailBox("Order #125"),
            createOrderDetailBox("Order #126")
        );
        centerPanel.setPadding(new Insets(15));

        VBox combined = new VBox(28, orderPanels, centerPanel);
        combined.setPadding(new Insets(15, 0, 0, 0));
        root.setCenter(combined);

        return root;
    }

    // --- Helper methods for styling and logic ---

    private void addPendingOrder(String text) {
        RadioButton orderBtn = new RadioButton("• " + text);
        orderBtn.setToggleGroup(pendingGroup);
        orderBtn.setWrapText(true);
        orderBtn.setFont(Font.font("Roboto", FontWeight.BOLD, 13));
        orderBtn.setTextFill(Color.web("#d8deff"));
        orderBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 7 7;" +
            "-fx-font-weight: bold;"
        );
        orderBtn.setOnMouseEntered(e -> orderBtn.setStyle(
            "-fx-background-color: #16244b;" +
            "-fx-background-radius: 9;" +
            "-fx-font-weight: bold;"
        ));
        orderBtn.setOnMouseExited(e -> orderBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background-radius: 8;" +
            "-fx-font-weight: bold;"
        ));
        pendingOrdersList.getChildren().add(orderBtn);
    }

    private Label styledLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Roboto", FontWeight.BOLD, 13));
        label.setTextFill(Color.web("#7fffd9"));
        return label;
    }

    private VBox createOrderDetailBox(String orderTitle) {
        Label title = new Label(orderTitle);
        title.setFont(Font.font("Inter", FontWeight.BOLD, 15));
        title.setTextFill(Color.web("#27e0f5"));

        Label detail = new Label("• Product: Spices\n• Quantity: 5 kg\n• ETA: 2 days");
        detail.setWrapText(true);
        detail.setFont(Font.font("Roboto", 13));
        detail.setTextFill(Color.web("#eaf4fb"));

        VBox box = new VBox(10, title, detail);
        box.setPadding(new Insets(18));
        box.setStyle(
            "-fx-background-color: #202c43;" +
            "-fx-background-radius: 12;" +
            "-fx-effect: dropshadow(gaussian, #1b2040cc,4,0.05,0,1);"
        );
        return box;
    }

    private void styleActionButton(Button btn, String bgColor, String fgColor) {
        btn.setFont(Font.font("Inter", FontWeight.BOLD, 14));
        btn.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-text-fill: " + fgColor + ";" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #141e3d;" +
            "-fx-text-fill: #21ffe8;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-text-fill: " + fgColor + ";" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;"
        ));
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
