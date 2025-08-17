package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class HistoryPageFinal extends Application {

    private final String[] productNames = {
            "Handmade Basket", "Eco Clay Pot", "Wooden Spoon", "Jute Bag",
            "Neem Comb", "Bamboo Lamp", "Terracotta Vase", "Spice Set"
    };

    private final String[] productDates = {
            "2024-11-12", "2025-01-03", "2025-03-15", "2025-06-22",
            "2025-04-19", "2025-05-11", "2025-02-02", "2025-03-30"
    };

    private final String[] productImages = {
            "/Assets/image/basket.png.png",      
            "/Assets/image/claypot.png",         
            "/Assets/image/spoon.jpg",         
            "/Assets/image/Jute Bag.png",             
            "/Assets/image/Neem Comb.png",            
            "/Assets/image/bamboo lamp.png",          
            "/Assets/image/Terracotta Vase.png",      
            "/Assets/image/spiceset.jpeg"             
    };

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0D47A1;");

        Label title = new Label("🛍️ Your Purchase History");
        title.setFont(Font.font("Arial", 30));
        title.setTextFill(Color.WHITE);
        title.setStyle("-fx-font-weight: bold;");

        VBox topBox = new VBox(title);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(30, 0, 20, 0));
        root.setTop(topBox);

        GridPane grid = new GridPane();
        grid.setHgap(30);
        grid.setVgap(30);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < productNames.length; i++) {
            VBox card = createHistoryProductCard(productNames[i], productDates[i], productImages[i]);
            grid.add(card, i % 2, i / 2); 
        }

        ScrollPane scrollPane = new ScrollPane(grid);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        root.setCenter(scrollPane);

        Button backBtn = new Button("← Back");
        backBtn.setStyle(
                "-fx-background-color: white; -fx-text-fill: #0D47A1; -fx-font-size: 14px; -fx-background-radius: 20px;");
        backBtn.setOnAction(e -> {
            Stage currentStage = (Stage) backBtn.getScene().getWindow();
            homepage home = new homepage();
            home.start(currentStage);
        });

        VBox bottomBox = new VBox(backBtn);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(20));
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Purchase History - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createHistoryProductCard(String titleText, String dateText, String imagePath) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(15));
        card.setPrefWidth(400);
        card.setStyle(
                "-fx-background-color: #1976D2; -fx-background-radius: 15px; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);");

        ImageView img = new ImageView();
        try {
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            img.setImage(image);
            img.setFitWidth(100);
            img.setFitHeight(100);
            img.setPreserveRatio(true);
        } catch (Exception e) {
            System.err.println("Error loading image: " + imagePath);
            Label errorLabel = new Label("Image not found");
            errorLabel.setTextFill(Color.RED);
            card.getChildren().add(errorLabel);
        }

        Label name = new Label(titleText);
        name.setFont(Font.font("Arial", 16));
        name.setTextFill(Color.WHITE);
        name.setWrapText(true);
        name.setAlignment(Pos.CENTER);

        Label date = new Label("Purchased on: " + dateText);
        date.setFont(Font.font("Arial", 13));
        date.setTextFill(Color.LIGHTGRAY);

        HBox stars = new HBox(3);
        stars.setAlignment(Pos.CENTER);

        final int[] rating = { 0 };
        Button[] starButtons = new Button[5];

        for (int i = 0; i < 5; i++) {
            int starIndex = i;
            Button star = new Button("☆");
            star.setFont(Font.font(18));
            star.setStyle("-fx-background-color: transparent; -fx-text-fill: gold;");
            star.setOnAction(e -> {
                rating[0] = starIndex + 1;
                for (int j = 0; j < 5; j++) {
                    starButtons[j].setText(j <= starIndex ? "★" : "☆");
                }
            });
            starButtons[i] = star;
            stars.getChildren().add(star);
        }

        Button feedbackBtn = new Button("Give Feedback");
        feedbackBtn.setStyle("-fx-background-color: #BBDEFB; -fx-text-fill: #0D47A1; -fx-background-radius: 12px;");
        feedbackBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Feedback Submitted");
            alert.setContentText("You rated \"" + titleText + "\" with " + rating[0] + " stars. Thank you!");
            alert.show();
        });

        if (img.getImage() != null) {
            card.getChildren().addAll(img, name, date, stars, feedbackBtn);
        } else {
            card.getChildren().addAll(name, date, stars, feedbackBtn);
        }
        
        return card;
    }
}