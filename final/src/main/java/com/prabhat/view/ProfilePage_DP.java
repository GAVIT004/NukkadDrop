package com.prabhat.view;

import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ProfilePage_DP {

    // THIS IS THE METHOD WELCOMEPAGE_DP IS LOOKING FOR
    public VBox getContent() {
        VBox wrapper = new VBox();
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setStyle("-fx-background-color: #F8FAFC;");
        wrapper.getChildren().add(new Label("Loading Profile..."));

        new Thread(() -> {
            try {
                Firestore db = FirestoreClient.getFirestore();
                DocumentSnapshot doc = db.collection("Delivery Partner").document(welcomePage.userEmail).get().get();
                if (doc.exists()) {
                    Platform.runLater(() -> {
                        wrapper.getChildren().clear();
                        wrapper.getChildren().add(createProfileCard(doc));
                    });
                }
            } catch (Exception e) { e.printStackTrace(); }
        }).start();

        return wrapper;
    }

    public VBox createProfileCard(DocumentSnapshot doc) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(40));
        card.setAlignment(Pos.CENTER);
        // Set max width to make it look like a floating card
        card.setMaxWidth(450); 
        card.setStyle("-fx-background-color: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);");

        // 1. Avatar Section
        StackPane avatarContainer = new StackPane();
        Circle circle = new Circle(50, Color.web("#E2E8F0"));
        Label initials = new Label(doc.getString("username") != null ? doc.getString("username").substring(0, 1).toUpperCase() : "P");
        initials.setFont(Font.font("Segoe UI", FontWeight.BOLD, 40));
        initials.setTextFill(Color.web("#64748B"));
        avatarContainer.getChildren().addAll(circle, initials);
        
        // 2. Identity Section
        Label name = new Label(doc.getString("username") != null ? doc.getString("username") : "Partner");
        name.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        
        Label email = new Label(doc.getString("email") != null ? doc.getString("email") : "N/A");
        email.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 14px;");

        VBox headerBox = new VBox(5, avatarContainer, name, email);
        headerBox.setAlignment(Pos.CENTER);

        // 3. Grid for Details (Aligned Left)
        GridPane detailsGrid = new GridPane();
        detailsGrid.setHgap(40);
        detailsGrid.setVgap(25);
        detailsGrid.setAlignment(Pos.CENTER);

        detailsGrid.add(createDetailBox("MOBILE", doc.getString("mobile")), 0, 0);
        detailsGrid.add(createDetailBox("VEHICLE", doc.getString("vehicleType")), 1, 0);
        detailsGrid.add(createDetailBox("VEHICLE NO", doc.getString("vehicleNo")), 0, 1);
        detailsGrid.add(createDetailBox("ADDRESS", doc.getString("address")), 1, 1);

        // 4. Buttons
        Button editBtn = new Button("Edit Profile");
        editBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 25; -fx-cursor: hand;");
        
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #EF4444; -fx-font-weight: bold; -fx-padding: 10 30; -fx-cursor: hand;");

        logoutBtn.setOnAction(e -> {
    try {
        // 1. Clear session data
        welcomePage.userEmail = null;

        // 2. Get the current stage from the button
        Stage currentStage = (Stage) logoutBtn.getScene().getWindow();

        // 3. Load the Login Page (Ensure 'welcomePage' is your Login class name)
        welcomePage loginPage = new welcomePage();
        Stage loginStage = new Stage();
        loginStage.setScene(new Scene(loginPage.createScene(loginStage), 1550, 800));

        // 4. Close current and show login
        currentStage.close();
        loginStage.show();
    } catch (Exception ex) {
        ex.printStackTrace();
    }
});
        HBox buttons = new HBox(20, editBtn, logoutBtn);
        buttons.setAlignment(Pos.CENTER);

        card.getChildren().addAll(headerBox, new Separator(), detailsGrid, buttons);
        return card;
    }

    private VBox createDetailBox(String label, String value) {
        VBox box = new VBox(4);
        box.setAlignment(Pos.CENTER_LEFT);
        Label l = new Label(label);
        l.setStyle("-fx-font-size: 10px; -fx-text-fill: #94A3B8; -fx-font-weight: 800; -fx-letter-spacing: 0.5px;");
        Label v = new Label(value != null ? value : "N/A");
        v.setStyle("-fx-font-size: 15px; -fx-text-fill: #1E293B; -fx-font-weight: 600;");
        box.getChildren().addAll(l, v);
        return box;
    }
}