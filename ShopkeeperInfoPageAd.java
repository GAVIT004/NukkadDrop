package com.prabhat.view;

import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.beans.property.ReadOnlyStringWrapper;

public class ShopkeeperInfoPageAd {

    public static void show(Stage stage, String name, String contact, String email) {
        Label title = new Label("Shopkeeper Details");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));

        ImageView userIcon = new ImageView(
                new Image("https://cdn-icons-png.flaticon.com/128/3135/3135715.png", 70, 70, true, true));

        VBox iconBox = new VBox(userIcon);
        iconBox.setAlignment(Pos.TOP_LEFT);
        iconBox.setPadding(new Insets(10, 20, 10, 10));

        Label nameLabel = new Label("Name: " + name);
        Label contactLabel = new Label("Contact: " + contact);
        Label emailLabel = new Label("Email: " + email);
        VBox detailsBox = new VBox(10, nameLabel, contactLabel, emailLabel);
        detailsBox.setAlignment(Pos.TOP_LEFT);

        Label shopLabel = new Label("Shop Name: Local Mart");
        Label addressLabel = new Label("Address: 123 Bazaar Street, Delhi");
        VBox shopBox = new VBox(10, shopLabel, addressLabel);
        shopBox.setAlignment(Pos.TOP_LEFT);
        shopBox.setPadding(new Insets(0, 0, 0, 50));

        HBox infoSection = new HBox(20, iconBox, detailsBox, shopBox);
        infoSection.setPadding(new Insets(20));
        infoSection.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #90CAF9; -fx-border-radius: 8;");
        infoSection.setAlignment(Pos.CENTER_LEFT);

        Label historyLabel = new Label("Order History");
        historyLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        historyLabel.setTextFill(Color.web("#0D47A1"));

        TableView<String[]> orderTable = new TableView<>();
        orderTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        orderTable.setPrefHeight(300);

        TableColumn<String[], String> productCol = new TableColumn<>("Product");
        productCol.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[0]));
        productCol.setCellFactory(col -> new TableCell<>() {
            private final Hyperlink link = new Hyperlink();

            {
                link.setOnAction(e -> {
                    String[] row = getTableRow().getItem();
                    if (row != null) {
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Product Feedback");
                        alert.setHeaderText(row[0] + " - " + row[3] + " ★");
                        alert.setContentText(row[4]);
                        alert.showAndWait();
                    }
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setGraphic(null);
                } else {
                    link.setText(item);
                    setGraphic(link);
                }
            }
        });

        TableColumn<String[], String> dateCol = new TableColumn<>("Order Date");
        dateCol.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[1]));

        TableColumn<String[], String> totalCol = new TableColumn<>("Total ₹");
        totalCol.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[2]));

        TableColumn<String[], String> statusCol = new TableColumn<>("Payment Status");
        statusCol.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue()[5]));

        TableColumn<String[], String> actionCol = new TableColumn<>("Action");
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button remindBtn = new Button("Remind");

            {
                styleButton(remindBtn, "#1E88E5");
                remindBtn.setOnAction(e -> {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Reminder Sent");
                    alert.setHeaderText(null);
                    alert.setContentText("Payment reminder sent successfully!");
                    alert.showAndWait();
                });
            }

            @Override
            protected void updateItem(String status, boolean empty) {
                super.updateItem(status, empty);
                if (empty || getTableRow().getItem() == null) {
                    setGraphic(null);
                } else {
                    String[] order = getTableRow().getItem();
                    if (order[5].equals("Incomplete")) {
                        setGraphic(remindBtn);
                    } else {
                        setGraphic(null);
                    }
                }
            }
        });

        orderTable.getColumns().addAll(productCol, dateCol, totalCol, statusCol, actionCol);

        orderTable.getItems().addAll(
                new String[] { "Masala Spices Combo", "2024-11-02", "₹520", "4.0",
                        "Excellent blend of traditional spices!", "Complete" },
                new String[] { "Handmade Pickle Jar", "2024-11-28", "₹330", "3.0", "Tastes like homemade goodness!",
                        "Incomplete" },
                new String[] { "Terracotta Pot Set", "2024-12-15", "₹720", "3.0", "Adds elegance to any kitchen",
                        "Complete" },
                new String[] { "Organic Honey Bottle", "2025-01-10", "₹450", "5.0", "Natural and healthy sweetness",
                        "Incomplete" });

        HBox totalRow = new HBox(10);
        totalRow.setPadding(new Insets(10));
        totalRow.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #90CAF9; -fx-border-radius: 8;");
        totalRow.setAlignment(Pos.CENTER_LEFT);

        Label totalLabel = new Label("Total Purchase Amount:");
        totalLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        Label amountLabel = new Label("₹2020");
        amountLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        amountLabel.setTextFill(Color.web("#0D47A1"));

        totalRow.getChildren().addAll(totalLabel, amountLabel);

        Button backBtn = new Button("← Back");
        styleButton(backBtn, "#0D47A1");
        backBtn.setOnAction(e -> ShopkeeperAd.show(stage));

        VBox content = new VBox(20, title, infoSection, historyLabel, orderTable, totalRow, backBtn);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #FAFAFA;");
        content.setPrefWidth(1000);

        Scene scene = new Scene(content, 1550, 800);
        stage.setScene(scene);
        stage.setTitle("Shopkeeper Info");
        stage.show();
    }

    private static void styleButton(Button button, String color) {
        button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 8, 0.5, 0, 2);"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color
                + "; -fx-text-fill: white; -fx-background-radius: 8; -fx-font-weight: bold;"));
    }
}
