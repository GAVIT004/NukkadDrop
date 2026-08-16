package com.prabhat.view;

import java.util.Map;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.DeliveryModel_DP;
import com.prabhat.view.map.LocationFormApp;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AssignedDeliveriesPage_DP {

    private VBox newSection = new VBox(15);
    private VBox activeSection = new VBox(15);
    private VBox completedSection = new VBox(15);

    public StackPane getContent() {
        // 1. Main Dashboard Layout
        VBox main = new VBox(10);
        main.setPadding(new Insets(30, 40, 30, 40));
        main.setStyle("-fx-background-color: #F8FAFC;");

        Label heading = new Label("Delivery Dashboard");
        heading.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        heading.setTextFill(Color.web("#2b5eb0"));
        Label sub = new Label("Manage and track your assigned orders");
        sub.setTextFill(Color.web("#64748B"));

        TabPane tabPane = new TabPane();
        tabPane.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);
        VBox.setVgrow(tabPane, Priority.ALWAYS);

        tabPane.getTabs().addAll(
            new Tab("  New Requests  ", new ScrollPane(newSection) {{ setFitToWidth(true); setStyle("-fx-background: transparent;"); }}),
            new Tab("  Active  ", new ScrollPane(activeSection) {{ setFitToWidth(true); setStyle("-fx-background: transparent;"); }}),
            new Tab("  Completed  ", new ScrollPane(completedSection) {{ setFitToWidth(true); setStyle("-fx-background: transparent;"); }})
        );

        main.getChildren().addAll(heading, sub, tabPane);
        
        // 2. Root Container (StackPane to overlay the profile card)
        StackPane rootStack = new StackPane();
        rootStack.getChildren().add(main);

        // 3. Fetch Data and Setup Profile Overlay
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                DocumentSnapshot doc = db.collection("Delivery Partner").document(welcomePage.userEmail).get().get();
                
                if (doc.exists()) {
                    Platform.runLater(() -> {
                        ProfilePage_DP profileGenerator = new ProfilePage_DP();
                        VBox profileCard = profileGenerator.createProfileCard(doc);
                        profileCard.setVisible(false); // Initially hidden
                        rootStack.getChildren().add(profileCard);
                    });
                }
            } catch (Exception e) { e.printStackTrace(); }
        }).start();

        fetchDeliveriesFromFirestore();

        // 4. Final configuration
        rootStack.setMaxWidth(Double.MAX_VALUE);
        rootStack.setMaxHeight(Double.MAX_VALUE);
        return rootStack;
    }

    private void fetchDeliveriesFromFirestore() {
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                String targetEmail = welcomePage.userEmail;
                
                QuerySnapshot query = db.collection("orders")
                        .whereEqualTo("assignedDriverEmail", targetEmail)
                        .get().get();

                Platform.runLater(() -> {
                    newSection.getChildren().clear();
                    activeSection.getChildren().clear();
                    completedSection.getChildren().clear();
                    
                    for (QueryDocumentSnapshot doc : query) {
    String status = doc.getString("status");
    
    // Extract and clean strings from Firestore
    String pickup = doc.getString("pickupLocation");
    String drop = doc.getString("location");
    
    // Provide safe defaults if the fields are missing or empty
    String finalPickup = (pickup == null || pickup.isEmpty()) ? "Unknown Pickup" : pickup;
    String finalDrop = (drop == null || drop.isEmpty()) ? "Unknown Destination" : drop;

    // Create model with cleaned location data
    DeliveryModel_DP del = new DeliveryModel_DP(
        doc.getId(), 
        null, null, null, null, 
        status != null ? status : "New", 
        finalPickup, 
        finalDrop
    );
    
    // Add card to the correct section based on status
    if (status != null && status.toLowerCase().contains("assigned")) {
        newSection.getChildren().add(createDeliveryCard(del, true, false));
    } else if ("Accepted".equalsIgnoreCase(status) || "Ongoing".equalsIgnoreCase(status)) {
        activeSection.getChildren().add(createDeliveryCard(del, false, false));
    } else if ("Delivered".equalsIgnoreCase(status) || "Completed".equalsIgnoreCase(status)) {
        completedSection.getChildren().add(createDeliveryCard(del, false, true));
    }
}
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private HBox createDeliveryCard(DeliveryModel_DP delivery, boolean isNew, boolean isCompleted) {
        HBox card = new HBox(20);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #E2E8F0; -fx-border-width: 1;");

        VBox info = new VBox(5);
        Label idLbl = new Label("ORDER: " + delivery.getDeliveryId());
        idLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A; -fx-font-size: 14px;");
        Label statusLbl = new Label("STATUS: " + delivery.getStatus().toUpperCase());
        statusLbl.setStyle("-fx-text-fill: " + (isNew ? "#D97706" : "#059669") + "; -fx-font-weight: 800; -fx-font-size: 11px;");
        info.getChildren().addAll(idLbl, statusLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button detailsBtn = new Button("View Details");
        detailsBtn.setStyle("-fx-background-color: #F1F5F9; -fx-text-fill: #475569; -fx-background-radius: 8; -fx-cursor: hand;");
        detailsBtn.setOnAction(e -> showFullOrderDetails(delivery.getDeliveryId()));

        card.getChildren().addAll(info, spacer, detailsBtn);

        if (!isCompleted) {
            Button actionBtn = new Button(isNew ? "Accept Delivery" : "Open Map");
            actionBtn.setStyle("-fx-background-color: #2563EB; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
            // Inside createDeliveryCard()
actionBtn.setOnAction(e -> {
    if (isNew) {
        updateStatusInFirestore(delivery.getDeliveryId(), "Accepted");
    } else {
        // Now passing the clean location strings stored in the delivery model
        LocationFormApp mapPage = new LocationFormApp(
            delivery.getPickupLocation(), 
            delivery.getDeliveryLocation()
        );
        WelcomePage_DP.loadPage(mapPage.getContent());
    }
});
            card.getChildren().add(actionBtn);

            if (!isNew) {
                Button deliverBtn = new Button("Mark Delivered");
                deliverBtn.setStyle("-fx-background-color: #059669; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
                deliverBtn.setOnAction(e -> markAsDelivered(delivery.getDeliveryId()));
                card.getChildren().add(deliverBtn);
            }
        }
        return card;
    }

    private void showFullOrderDetails(String orderId) {
        new Thread(() -> {
            try {
                DocumentSnapshot orderDoc = FirestoreClient.getFirestore().collection("orders").document(orderId).get().get();
                Map<String, Object> data = orderDoc.getData();
                Platform.runLater(() -> {
                    Stage stage = new Stage();
                    stage.initModality(Modality.APPLICATION_MODAL);
                    stage.setTitle("Order Details");
                    VBox box = new VBox(15);
                    box.setPadding(new Insets(25));
                    if (data != null) {
                        data.forEach((k, v) -> {
                            String displayLabel = k.equalsIgnoreCase("location") ? "DELIVERY LOCATION" : k.toUpperCase();
                            addDetailRow(box, displayLabel, v != null ? v.toString() : "N/A");
                        });
                    }
                    Button closeBtn = new Button("Close");
                    closeBtn.setStyle("-fx-background-color: #E2E8F0; -fx-padding: 8 20; -fx-cursor: hand;");
                    closeBtn.setOnAction(e -> stage.close());
                    box.getChildren().add(closeBtn);
                    ScrollPane scrollPane = new ScrollPane(box);
                    scrollPane.setFitToWidth(true);
                    stage.setScene(new Scene(scrollPane, 450, 500));
                    stage.show();
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private void addDetailRow(VBox parent, String label, String value) {
        VBox row = new VBox(2);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-font-size: 10px; -fx-text-fill: #64748B; -fx-font-weight: bold;");
        Label val = new Label(value);
        val.setStyle("-fx-font-size: 14px; -fx-text-fill: #0F172A; -fx-padding: 0 0 10 0;");
        row.getChildren().addAll(lbl, val);
        parent.getChildren().add(row);
    }

    private void markAsDelivered(String orderId) {
        new Thread(() -> {
            try {
                FirestoreClient.getFirestore().collection("orders").document(orderId).update("status", "Delivered").get();
                Platform.runLater(() -> {
                    showAlert("Success", "Delivery marked as completed!");
                    fetchDeliveriesFromFirestore();
                });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private void updateStatusInFirestore(String orderId, String newStatus) {
        new Thread(() -> {
            try {
                FirestoreClient.getFirestore().collection("orders").document(orderId).update("status", newStatus).get();
                Platform.runLater(this::fetchDeliveriesFromFirestore);
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}