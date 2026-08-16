package com.prabhat.view;

import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.Product;
import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;

public class ProfilePopupFactory {

    public static VBox buildProfilePopup(Stage stage, List<Product> dynamicProductsList) {
        VBox profilePopup = new VBox(15);
        profilePopup.setPadding(new Insets(25));
        profilePopup.setAlignment(Pos.TOP_CENTER);
        profilePopup.setStyle("-fx-background-color: rgba(255,255,255,0.95); -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 30, 0, 0, 10);");
        profilePopup.setPrefWidth(300);
        profilePopup.setMaxWidth(300);

        // Header Section
        VBox headerBox = new VBox(5);
        headerBox.setAlignment(Pos.CENTER);

        StackPane avatarBorderContainer = new StackPane();
        avatarBorderContainer.setPrefSize(84, 84);
        avatarBorderContainer.setMaxSize(84, 84);
        avatarBorderContainer.setStyle("-fx-border-color: #3498db; -fx-border-width: 2; -fx-border-radius: 100; -fx-background-radius: 100;");

        ImageView avatar = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/147/147144.png"));
        avatar.setFitWidth(80);
        avatar.setFitHeight(80);
        avatarBorderContainer.getChildren().add(avatar);

        Text nameText = new Text("Loading...");
        nameText.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        nameText.setFill(Color.web("#1e293b"));

        Text bizText = new Text("Fetching details...");
        bizText.setFont(Font.font("Arial", FontWeight.MEDIUM, 14));
        bizText.setFill(Color.web("#64748b"));

        headerBox.getChildren().addAll(avatarBorderContainer, nameText, bizText);

        // Stats UI Elements
        Text profileProductCountText = new Text("0");
        Text orderCountText = new Text("0");
        Text revenueCountText = new Text("₹0");

        HBox statsRow = new HBox(10);
        statsRow.setAlignment(Pos.CENTER);
        statsRow.getChildren().addAll(
            createMiniStat("📦", profileProductCountText),
            createMiniStat("🛒", orderCountText),
            createMiniStat("💰", revenueCountText)
        );

        // DYNAMIC DATA FETCH
        // Ensure 'welcomePage.userEmail' is accessible. 
        // If it's not, replace with a hardcoded string or the correct way to get your logged-in email.
        String activeEmail = welcomePage.userEmail; 
        
        if (activeEmail != null) {
            new Thread(() -> {
                try {
                    Firestore db = FirestoreClient.getFirestore();
                    int pCount = db.collection("Product").whereEqualTo("uploadedBy", activeEmail).get().get().size();
                    QuerySnapshot orderQuery = db.collection("orders").whereEqualTo("sellerEmail", activeEmail).get().get();
                    
                    double totalRev = 0;
                    for (DocumentSnapshot doc : orderQuery) {
                        String raw = doc.getString("totalAmount");
                        if (raw != null) totalRev += Double.parseDouble(raw.replaceAll("[^0-9.]", ""));
                    }

                    final double finalRev = totalRev;
                    Platform.runLater(() -> {
                        profileProductCountText.setText(String.valueOf(pCount));
                        orderCountText.setText(String.valueOf(orderQuery.size()));
                        revenueCountText.setText("₹" + String.format("%,.0f", finalRev));
                        
                        // User Data
                        try {
                            DocumentSnapshot userDoc = db.collection("BussinessOwner").document(activeEmail.toLowerCase()).get().get();
                            if (userDoc.exists()) {
                                nameText.setText(userDoc.getString("ownerName"));
                                bizText.setText(userDoc.getString("productCategory"));
                            }
                        } catch (Exception ignored) {}
                    });
                } catch (Exception e) { e.printStackTrace(); }
            }).start();
        }

        // Buttons
        Button analyticsBtn = createProfileButton("📊 View Analytics", "#3498db", "#2980b9", true);
        analyticsBtn.setOnAction(e -> navigate(stage, new analyticsPage_bo().createScene(stage)));

        Button editBtn = createProfileButton("✏ Edit Profile", "#f1f5f9", "#e2e8f0", false);
        Button logoutBtn = createProfileButton("🚪 Logout", "#fee2e2", "#fca5a5", false);
        logoutBtn.setOnAction(e -> navigate(stage, new welcomePage().createScene(stage)));

        profilePopup.getChildren().addAll(headerBox, new Separator(), statsRow, new Separator(), analyticsBtn, editBtn, logoutBtn);

        StackPane.setAlignment(profilePopup, Pos.TOP_RIGHT);
        StackPane.setMargin(profilePopup, new Insets(80, 30, 0, 0));
        profilePopup.setVisible(false);
        profilePopup.setOpacity(0);
        profilePopup.setScaleX(0.8);
        profilePopup.setScaleY(0.8);

        return profilePopup;
    }

    private static Button createProfileButton(String text, String color, String hover, boolean isPrimary) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        String textColor = isPrimary ? "white" : "#334155";
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: " + textColor + "; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 8; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: " + hover + "; -fx-text-fill: " + textColor + "; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 8;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: " + textColor + "; -fx-font-weight: bold; -fx-padding: 10; -fx-background-radius: 8;"));
        return btn;
    }

    public static void togglePopup(VBox profilePopup, boolean isVisible) {
        if (isVisible) {
            profilePopup.setVisible(true);
            FadeTransition ft = new FadeTransition(Duration.millis(200), profilePopup); ft.setToValue(1);
            ScaleTransition st = new ScaleTransition(Duration.millis(200), profilePopup); st.setToX(1); st.setToY(1);
            new ParallelTransition(ft, st).play();
        } else {
            FadeTransition ft = new FadeTransition(Duration.millis(200), profilePopup); ft.setToValue(0);
            ScaleTransition st = new ScaleTransition(Duration.millis(200), profilePopup); st.setToX(0.8); st.setToY(0.8);
            ParallelTransition pt = new ParallelTransition(ft, st);
            pt.setOnFinished(e -> profilePopup.setVisible(false));
            pt.play();
        }
    }

    private static VBox createMiniStat(String icon, Text valueNode) {
        VBox stat = new VBox(2);
        stat.setAlignment(Pos.CENTER);
        stat.setPadding(new Insets(8));
        stat.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8;");
        stat.setPrefWidth(70);
        Text i = new Text(icon); 
        i.setFont(Font.font(16));
        valueNode.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        valueNode.setFill(Color.web("#1e293b"));
        stat.getChildren().addAll(i, valueNode);
        return stat;
    }

    private static void navigate(Stage stage, Parent root) {
        if (stage != null && stage.getScene() != null) stage.getScene().setRoot(root);
    }
}