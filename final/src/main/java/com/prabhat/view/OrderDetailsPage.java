package com.prabhat.view;

import java.util.ArrayList;
import java.util.List;
import com.prabhat.dao.OrderDAO;
import com.prabhat.model.OrderData;
import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class OrderDetailsPage {

    public static Parent createView(Stage stage, OrderData order, Runnable onBack) {
        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30, 50, 30, 50));
        mainContainer.setStyle("-fx-background-color: #F8FAFC;");

        HBox header = new HBox(20);
        header.setAlignment(Pos.CENTER_LEFT);
        Button backBtn = new Button("← Back to Orders");
        backBtn.setStyle("-fx-background-color: #E2E8F0; -fx-padding: 8 15; -fx-cursor: hand;");
        backBtn.setOnAction(e -> onBack.run());
        
        Label title = new Label("Order Details: " + order.getOrderId());
        title.setFont(Font.font("System", FontWeight.BOLD, 22));
        header.getChildren().addAll(backBtn, title);

        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(20);
        detailsGrid.setVgap(15);
        detailsGrid.setStyle("-fx-background-color: white; -fx-padding: 25; -fx-background-radius: 10; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");

        addDetailRow(detailsGrid, 0, "Customer Email:", order.getUserEmail());
        addDetailRow(detailsGrid, 1, "Order Date:", order.getDate());
        addDetailRow(detailsGrid, 2, "Items:", String.join(", ", order.getItems()));
        addDetailRow(detailsGrid, 3, "Quantity:", String.valueOf(order.getQuantity()));
        addDetailRow(detailsGrid, 4, "Total Amount:", order.getTotalAmount());
        addDetailRow(detailsGrid, 5, "Address:", order.getLocation());
        addDetailRow(detailsGrid, 6, "Phone:", order.getPhone());
        addDetailRow(detailsGrid, 7, "Status:", order.getStatus());

        Button assignBtn = new Button("Assign Delivery Partner");
        assignBtn.setStyle("-fx-background-color: #4F46E5; -fx-text-fill: white; -fx-padding: 12 25; -fx-background-radius: 8; -fx-cursor: hand;");
        
        // Direct navigation to the partner list
        assignBtn.setOnAction(e -> {
            DeliveryPartnerListPage partnerPage = new DeliveryPartnerListPage();
            partnerPage.setOrderIdToAssign(order.getOrderId()); // Pass the ID
            stage.getScene().setRoot(partnerPage.createScene(stage));
        });

        mainContainer.getChildren().addAll(header, detailsGrid, assignBtn);
        return new ScrollPane(mainContainer) {{ setFitToWidth(true); setStyle("-fx-background: transparent;"); }};
    }

    private static void addDetailRow(GridPane grid, int row, String label, String value) {
        Label lbl = new Label(label);
        lbl.setTextFill(Color.web("#64748B"));
        grid.add(lbl, 0, row);
        grid.add(new Text(value != null ? value : "N/A") {{ setFont(Font.font("System", FontWeight.BOLD, 14)); }}, 1, row);
    }
}