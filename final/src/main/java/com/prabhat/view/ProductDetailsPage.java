package com.prabhat.view;

import java.io.File; 

import com.prabhat.model.Product;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform; 
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert; 
import javafx.scene.control.Button;
import javafx.scene.control.Label; 
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ProductDetailsPage {

    private Product product;

    public ProductDetailsPage(Product product) {
        this.product = product;
    }

    public Parent createScene(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f5f7fa; -fx-font-family: 'Arial', sans-serif;");

        // --- TOP BAR ---
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(20, 30, 20, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        
        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-padding: 8 15; -fx-cursor: hand;");
        backBtn.setOnMouseEntered(e -> backBtn.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #94a3b8; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #0f172a; -fx-font-weight: bold; -fx-padding: 8 15; -fx-cursor: hand;"));
        backBtn.setOnMouseExited(e -> backBtn.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-padding: 8 15; -fx-cursor: hand;"));
        
        backBtn.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            if (stage.getScene() != null) {
                stage.getScene().setRoot(home.createHomePage(stage));
            }
        });
        
        topBar.getChildren().add(backBtn);
        root.setTop(topBar);

        // --- MAIN CONTENT ---
        VBox container = new VBox(30);
        container.setPadding(new Insets(20, 60, 60, 60));
        container.setAlignment(Pos.TOP_CENTER);
        container.setMaxWidth(900);

        // Product Card Container
        HBox productCard = new HBox(40);
        productCard.setPadding(new Insets(40));
        productCard.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 20, 0, 0, 5);");

        // Image Side
        StackPane imageBox = new StackPane();
        imageBox.setPrefSize(350, 350);
        imageBox.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12;");
        
        ImageView productImage = new ImageView();
        try {
            String imageUrl = product.getImage();
            
            if (imageUrl != null && !imageUrl.isEmpty()) {
                String cleanPath = imageUrl.startsWith("/") ? imageUrl.substring(1) : imageUrl;
                File localDiskFile = new File("src/main/resources/" + cleanPath);
                
                if (localDiskFile.exists()) {
                    productImage.setImage(new Image(localDiskFile.toURI().toString()));
                } 
                else if (getClass().getResourceAsStream(imageUrl) != null) {
                    productImage.setImage(new Image(getClass().getResourceAsStream(imageUrl)));
                } 
                else {
                    productImage.setImage(new Image(imageUrl));
                }
            } else {
                productImage.setImage(new Image("https://via.placeholder.com/300"));
            }
        } catch (Exception e) {
            System.err.println("Product Details Image Loading Failed: " + e.getMessage());
            productImage.setImage(new Image("https://via.placeholder.com/300"));
        }
        
        productImage.setFitWidth(300);
        productImage.setPreserveRatio(true);
        imageBox.getChildren().add(productImage);

        // Details Side
        VBox detailsBox = new VBox(15);
        detailsBox.setAlignment(Pos.CENTER_LEFT);
        
        String rawCategory = product.getProductCategory();
        Text category = new Text((rawCategory != null && !rawCategory.isEmpty()) ? rawCategory : "Product Overview");
        category.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        category.setFill(Color.web("#3498db"));
        
        Text name = new Text(product.getProductName());
        name.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 32));
        name.setFill(Color.web("#0f172a"));

        Text price = new Text("₹" + product.getProductPrice());
        price.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        price.setFill(Color.web("#10b981"));

        Separator sep = new Separator();
        
        Text descTitle = new Text("Description");
        descTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        descTitle.setFill(Color.web("#334155"));

        Text desc = new Text(product.getProductDescription());
        desc.setFont(Font.font("Arial", 15));
        desc.setFill(Color.web("#64748b"));
        desc.setWrappingWidth(400);
        desc.setLineSpacing(5);

        // Action Buttons HBox
        HBox actions = new HBox(15);
        actions.setPadding(new Insets(20, 0, 0, 0));
        
        Button editAction = new Button("Edit Details");
        editAction.setStyle("-fx-background-color: linear-gradient(to right, #3498db, #2980b9); -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 25; -fx-background-radius: 8; -fx-cursor: hand;");
        
        Button deleteAction = new Button("Delete Product");
        deleteAction.setStyle("-fx-background-color: white; -fx-border-color: #ef4444; -fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-padding: 10 25; -fx-background-radius: 8; -fx-border-radius: 8; -fx-cursor: hand;");

        deleteAction.setOnAction(e -> {
            deleteAction.setText("Deleting...");
            deleteAction.setDisable(true);
            editAction.setDisable(true);

            new Thread(() -> {
                try {
                    String documentId = product.getProductName().toLowerCase()
                                               .replaceAll("[^a-z0-9_ ]", "")
                                               .replace(" ", "_");

                    com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                    db.collection("Product").document(documentId).delete().get();

                    Platform.runLater(() -> {
                        homePage_bo home = new homePage_bo();
                        if (stage.getScene() != null) {
                            stage.getScene().setRoot(home.createHomePage(stage));
                        }
                    });

                } catch (Exception ex) {
                    System.err.println("Firestore Delete Interrupted: " + ex.getMessage());
                    Platform.runLater(() -> {
                        deleteAction.setText("Delete Product");
                        deleteAction.setDisable(false);
                        editAction.setDisable(false);
                        
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Database Connection Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Failed to delete product database node: " + ex.getMessage());
                        alert.showAndWait();
                    });
                }
            }).start();
        });

        // ==========================================
        // ✅ 100% DYNAMIC FIRESTORE-DRIVEN OWNER CHECK
        // ==========================================
        String currentSessionUser = welcomePage.userEmail;
        String productOwnerUser = product.getUploadedBy(); // Fetched dynamically from Firestore

        if (currentSessionUser != null && productOwnerUser != null && 
            currentSessionUser.trim().equalsIgnoreCase(productOwnerUser.trim())) {
            
            // Authorized -> Render interactive modification tools
            actions.getChildren().addAll(editAction, deleteAction);
        } else {
            // Unauthorized -> Display dynamic, read-only placeholder state
            Label secureMarker = new Label("🔒 View Only Mode (Owned by another vendor)");
            secureMarker.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            secureMarker.setTextFill(Color.web("#64748b"));
            secureMarker.setPadding(new Insets(10, 0, 0, 0));
            actions.getChildren().add(secureMarker);
        }

        detailsBox.getChildren().addAll(category, name, price, sep, descTitle, desc, actions);
        
        productCard.getChildren().addAll(imageBox, detailsBox);
        container.getChildren().add(productCard);
        
        root.setCenter(container);

        // --- Animations ---
        root.setOpacity(0);
        root.setTranslateY(20);
        FadeTransition ft = new FadeTransition(Duration.millis(500), root);
        ft.setToValue(1.0);
        TranslateTransition tt = new TranslateTransition(Duration.millis(500), root);
        tt.setToY(0);
        ft.play(); tt.play();

        return root;
    }
}