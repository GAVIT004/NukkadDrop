package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class notification extends Application {

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(20); // Spacing between elements
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: #E3F2FD;");

        // --- Title ---
        Label titleLabel = new Label("Payment Reminders");
        titleLabel.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #0D47A1;");
        HBox titleBox = new HBox(titleLabel);
        titleBox.setAlignment(Pos.CENTER);
        root.getChildren().add(titleBox);

        // --- Notification Cards ---
        VBox notificationList = new VBox(20);
        notificationList.getChildren().addAll(
                createNotificationCard("B1", "Payment Reminder", "₹ 2500.00", "25/07/2025"),
                createNotificationCard("B2", "Payment Reminder", "₹ 1500.00", "20/07/2025"),
                createNotificationCard("B3", "Payment Reminder", "₹ 5000.00", "30/07/2025"));

        ScrollPane scrollPane = new ScrollPane(notificationList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        root.getChildren().add(scrollPane);

        // --- Back Button at Bottom Center ---
        javafx.scene.control.Button backButton = new javafx.scene.control.Button("Back");
        backButton.setStyle(
                "-fx-background-color: #1565C0; -fx-text-fill: white; -fx-font-size: 14px; -fx-padding: 10 25; -fx-background-radius: 8;");
        backButton.setOnAction(e -> {
            Stage currentStage = (Stage) backButton.getScene().getWindow();
            homepage home = new homepage();
            home.start(currentStage);
        });

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.CENTER);
        root.getChildren().add(backBox);

        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Shopkeeper Notifications");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createNotificationCard(String businessName, String message, String amount, String dueDate) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(15));
        card.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), Insets.EMPTY)));
        card.setEffect(new DropShadow(5, Color.GRAY));
        card.setStyle("-fx-border-color: #BBDEFB; -fx-border-radius: 10;");

        Label fromLabel = new Label("From: " + businessName);
        fromLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #546E7A;");

        Label messageLabel = new Label(message);
        messageLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #1976D2;");

        Label amountLabel = new Label(amount);
        amountLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #0D47A1;");

        Label dueDateLabel = new Label("Due: " + dueDate);
        dueDateLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #757575;");

        card.getChildren().addAll(fromLabel, messageLabel, amountLabel, dueDateLabel);
        return card;
    }

    public static void show(Stage stage) {
        notification page = new notification(); // create instance
        page.start(stage); // show the page
    }
}
