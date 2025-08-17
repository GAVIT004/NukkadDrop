package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import com.prabhat.controller.busscontroller;
import com.prabhat.model.Product;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class addProduct {

    Scene addScene;
    Stage addStage;

    private File selectedFile;
    private busscontroller controller = new busscontroller();
    public static List<Product> productList = new ArrayList<>();
    private ImageView imagePreview = new ImageView();

    public Parent createScene(Stage stage) {
        VBox root = new VBox(20);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #2a86feff, #2f86ffff);");
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(30));

        // Back button at the top
        Button backBtn = new Button("← Back to Dashboard");
        backBtn.setStyle("""
            -fx-background-color: transparent;
            -fx-text-fill: white;
            -fx-font-weight: bold;
            -fx-font-size: 14px;
            -fx-padding: 5 10;
            -fx-border-color: white;
            -fx-border-radius: 5;
        """);
        backBtn.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            Scene homeScene = new Scene(home.createHomePage(stage), 1550, 800);
            stage.setScene(homeScene);
           // stage.setFullScreen(true);
        });

        HBox topBar = new HBox(backBtn);
        topBar.setAlignment(Pos.TOP_LEFT);

        Label heading = new Label("➕ Add New Product");
        heading.setFont(Font.font("Arial", 20));
        heading.setStyle("-fx-text-fill: #333; -fx-font-weight: bold;");

        VBox cardBox = new VBox(15);
        cardBox.setPadding(new Insets(25));
        cardBox.setMaxWidth(500);
        cardBox.setAlignment(Pos.TOP_LEFT);
        cardBox.setStyle("""
            -fx-background-color: white;
            -fx-background-radius: 12;
            -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 8, 0, 0, 4);
        """);

        TextField productNameField = new TextField();
        productNameField.setPromptText("Product Name");

        Button uploadImageButton = new Button("📤 Upload Product Image");
        uploadImageButton.setStyle("""
            -fx-background-color: #4A8DFF;
            -fx-text-fill: white;
            -fx-padding: 10 16;
            -fx-background-radius: 8;
        """);

        imagePreview.setFitWidth(150);
        imagePreview.setFitHeight(150);
        imagePreview.setPreserveRatio(true);
        imagePreview.setStyle("-fx-border-color: #ccc; -fx-border-radius: 10; -fx-padding: 5;");

        VBox imageBox = new VBox(10, uploadImageButton, imagePreview);
        imageBox.setAlignment(Pos.CENTER_LEFT);

        uploadImageButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Product Image");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
            );
            selectedFile = fileChooser.showOpenDialog(stage);
            if (selectedFile != null) {
                imagePreview.setImage(new Image(selectedFile.toURI().toString()));
            }
        });

        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Additional Description");
        descriptionArea.setPrefRowCount(3);

        TextField priceField = new TextField();
        priceField.setPromptText("Product Price");

        TextField qtyField = new TextField();
        qtyField.setPromptText("Quantity");

        Button saveButton = new Button("💾 Save Product");
        saveButton.setStyle("""
            -fx-background-color: #4CAF50;
            -fx-text-fill: white;
            -fx-padding: 10 20;
            -fx-background-radius: 8;
        """);

        saveButton.setOnAction(e -> {
            String productName = productNameField.getText();
            String productDescription = descriptionArea.getText();
            String productPrice = priceField.getText();
            int quantity = Integer.parseInt(qtyField.getText());

            if (!productName.isEmpty() && !productPrice.isEmpty()) {
                try {
                    double price = Double.parseDouble(productPrice);

                    Map<String, Object> prodData = new HashMap<>();
                    prodData.put("productName", productName);
                    prodData.put("productDescription", productDescription);
                    prodData.put("productPrice", productPrice);
                    prodData.put("productQuantity", quantity);
                    prodData.put("image", selectedFile.toURI().toString());

                    controller.addBussinessProd(prodData);

                    homePage_bo home = new homePage_bo();
                    Scene homeScene = new Scene(home.createHomePage(stage), 1550, 800);
                    stage.setScene(homeScene);

                } catch (NumberFormatException ex) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Invalid Price");
                    alert.setHeaderText("Please enter a valid number for price.");
                    alert.showAndWait();
                }
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Missing Fields");
                alert.setHeaderText("Product name and price are required.");
                alert.showAndWait();
            }
        });

        cardBox.getChildren().addAll(
                new Label("Product Name:"), productNameField,
                new Label("Product Image:"), imageBox,
                new Label("Description:"), descriptionArea,
                new Label("Price:"), priceField,
                new Label("Quantity:"), qtyField,
                saveButton
        );

        root.getChildren().addAll(topBar, heading, cardBox);
        return root;
    }
}