package com.prabhat.view;

import java.util.ArrayList;
import java.util.List;

import com.prabhat.dao.OrderDAO;
import com.prabhat.model.OrderData;

import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class notification_bo {
    private VBox completedOrdersList = new VBox(15);
    private VBox pendingOrdersList = new VBox(15);
    private VBox acceptedOrdersList = new VBox(15);
    private Label pendingCountLabel = new Label("0");
    private Label acceptedCountLabel = new Label("0");
    private Label completedCountLabel = new Label("0");
    private Stage mainStage;
    private VBox profilePopup;
    private boolean isProfileVisible = false;

    public Parent createScene(Stage primaryStage) {
        this.mainStage = primaryStage;

        VBox mainArea = new VBox();
        HBox.setHgrow(mainArea, Priority.ALWAYS);
        mainArea.setStyle("-fx-background-color: #F8FAFC;");

        // --- Top Bar ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(20, 40, 20, 40));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: white; -fx-border-color: #E2E8F0; -fx-border-width: 0 0 1 0;");
        
        Text pageTitle = new Text("Order Management");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        pageTitle.setFill(Color.web("#0F172A"));
        
        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        Button profileBtn = new Button("👤 Profile");
        profileBtn.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 8; -fx-padding: 8 16; -fx-cursor: hand; -fx-font-weight: bold;");
        profileBtn.setOnAction(e -> toggleProfilePopup());

        topBar.getChildren().addAll(pageTitle, topSpacer, profileBtn);

        // --- Stats ---
        HBox statsRow = new HBox(25, 
            createStatCard("Pending", pendingCountLabel, "⏳", "#F59E0B"),
            createStatCard("Accepted", acceptedCountLabel, "🚚", "#3B82F6"),
            createStatCard("Delivered", completedCountLabel, "✅", "#10B981")
        );
        statsRow.setPadding(new Insets(30, 40, 0, 40));

        // --- Order Sections ---
        loadOrdersFromDatabase();

        HBox columns = new HBox(25, 
            createColumn("Action Required", "#F59E0B", pendingOrdersList),
            createColumn("Recently Accepted", "#3B82F6", acceptedOrdersList),
            createColumn("Recently Delivered", "#10B981", completedOrdersList)
        );
        columns.setPadding(new Insets(30, 40, 40, 40));

        ScrollPane scrollPane = new ScrollPane(new VBox(statsRow, columns));
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        
        mainArea.getChildren().addAll(topBar, scrollPane);

        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, new ArrayList<>());
        BorderPane unifiedFramework = SidebarContainer.wrapWithSidebar(mainStage, mainArea, "Order Requests");
        
        StackPane overlayStack = new StackPane(unifiedFramework, profilePopup);
        return overlayStack;
    }

    private void loadOrdersFromDatabase() {
        Task<Void> task = new Task<>() {
            @Override
            protected Void call() {
                OrderDAO dao = new OrderDAO();
                String email = welcomePage.userEmail;
                
                List<OrderData> pending = dao.getOrdersForOwner(email);
                List<OrderData> accepted = dao.getOrdersForAccepted(email);
                List<OrderData> delivered = dao.getOrdersByStatus(email, "Received");
                
                Platform.runLater(() -> {
                    pendingOrdersList.getChildren().clear();
                    pendingCountLabel.setText(String.valueOf(pending.size()));
                    for (OrderData o : pending) addOrderCard(pendingOrdersList, o, "Pending");

                    acceptedOrdersList.getChildren().clear();
                    acceptedCountLabel.setText(String.valueOf(accepted.size()));
                    for (OrderData o : accepted) addOrderCard(acceptedOrdersList, o, "Accepted");

                    completedOrdersList.getChildren().clear();
                    completedCountLabel.setText(String.valueOf(delivered.size()));
                    for (OrderData o : delivered) addOrderCard(completedOrdersList, o, "Received");
                });
                return null;
            }
        };
        new Thread(task).start();
    }

    private void addOrderCard(VBox list, OrderData o, String status) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-border-color: #E2E8F0; -fx-border-radius: 8; -fx-cursor: hand;");
        
        // --- Navigation Logic ---
        card.setOnMouseClicked(e -> {
    // 1. Call the static createView method
    // 2. For the 'onBack' Runnable, we return to the current notification_bo scene
    Parent detailsView = OrderDetailsPage.createView(mainStage, o, () -> {
        // This is what happens when you click "Back to Orders"
        mainStage.setScene(new Scene(createScene(mainStage), 1550, 800));
    });
    
    // 3. Set the scene
    mainStage.setScene(new Scene(detailsView, 1550, 800));
});
        
        card.getChildren().addAll(
            new Text(o.getOrderId()){{setStyle("-fx-font-weight:bold; -fx-fill: #1E293B; -fx-font-size: 14px;");}}, 
            new Text((o.getItems() != null ? String.join(", ", o.getItems()) : "No items") 
                      + " • Qty: " + o.getQuantity()){{setStyle("-fx-fill: #64748B;");}}
        );
        
        // --- Action Buttons ---
        if (status.equals("Pending")) {
            Button acceptBtn = new Button("Accept Order");
            acceptBtn.setMaxWidth(Double.MAX_VALUE);
            acceptBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
            
            acceptBtn.setOnAction(e -> {
                e.consume(); // CRITICAL: This stops the card click from firing
                new Thread(() -> {
                    new OrderDAO().updateOrderStatus(o.getOrderId(), "Accepted");
                    Platform.runLater(this::loadOrdersFromDatabase);
                }).start();
            });
            card.getChildren().add(acceptBtn);
            
        } else if (status.equals("Received")) {
            Button confirmBtn = new Button("✔ Order Received & Rated");
            confirmBtn.setMaxWidth(Double.MAX_VALUE);
            confirmBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
            
            confirmBtn.setOnAction(e -> {
                e.consume(); // CRITICAL: This stops the card click from firing
                new Thread(() -> {
                    new OrderDAO().updateOrderStatus(o.getOrderId(), "Completed");
                    Platform.runLater(this::loadOrdersFromDatabase);
                }).start();
            });
            card.getChildren().add(confirmBtn);
        }
        
        list.getChildren().add(card);
    }

    private VBox createColumn(String title, String colorHex, VBox list) {
        Text t = new Text(title);
        t.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        t.setFill(Color.web(colorHex));
        VBox col = new VBox(15, t, list);
        col.setPrefWidth(350);
        return col;
    }

    private VBox createStatCard(String title, Label val, String icon, String colorHex) {
        Text t = new Text(icon + " " + title);
        t.setFill(Color.web("#64748B"));
        val.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 22));
        VBox card = new VBox(5, t, val);
        card.setPadding(new Insets(20));
        card.setPrefWidth(220);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #E2E8F0; -fx-border-width: 1;");
        return card;
    }

    private void toggleProfilePopup() {
        isProfileVisible = !isProfileVisible;
        ProfilePopupFactory.togglePopup(profilePopup, isProfileVisible);
    }
}