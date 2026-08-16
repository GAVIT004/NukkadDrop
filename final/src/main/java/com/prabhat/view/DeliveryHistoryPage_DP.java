package com.prabhat.view;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.DeliveryModel_DP;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class DeliveryHistoryPage_DP {

    private VBox historyList = new VBox(15);

    public VBox getContent() {
        VBox main = new VBox(15);
        main.setPadding(new Insets(30, 40, 30, 40));
        
        Label title = new Label("Delivery History");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 24));
        
        ScrollPane scrollPane = new ScrollPane(historyList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent;");
        
        main.getChildren().addAll(title, scrollPane);
        fetchHistory();
        return main;
    }

    private void fetchHistory() {
        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                // Query only Completed orders
                db.collection("orders")
                    .whereEqualTo("assignedDriverEmail", welcomePage.userEmail)
                    .whereEqualTo("status", "Completed")
                    .get().get().forEach(doc -> {
                        DeliveryModel_DP del = new DeliveryModel_DP(
                            doc.getId(), null, null, null, null, "COMPLETED", 
                            doc.getString("pickupLocation"), doc.getString("location")
                        );
                        Platform.runLater(() -> historyList.getChildren().add(createHistoryCard(del)));
                    });
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private HBox createHistoryCard(DeliveryModel_DP delivery) {
        HBox card = new HBox(20);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #E2E8F0; -fx-border-width: 1;");
        card.getChildren().add(new Label("ORDER ID: " + delivery.getDeliveryId() + " | STATUS: COMPLETED"));
        return card;
    }
}