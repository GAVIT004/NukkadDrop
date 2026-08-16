package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomePageAd {

    public Parent createScene(Stage stage) {
        // --- BUTTON PANEL (Left) ---
        Text title = new Text("Admin Dashboard");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setFill(Color.web("#0D47A1"));

        Image profileImage = new Image("https://cdn-icons-png.flaticon.com/512/3135/3135715.png", 80, 80, true, true);
        ImageView profileView = new ImageView(profileImage);
        Circle clip = new Circle(40, 40, 40);
        profileView.setClip(clip);

        VBox profileSection = new VBox(10, title, profileView);
        profileSection.setAlignment(Pos.CENTER);

        Button dpButton = createStyledButton("Delivery Partner", "#1976D2");
        Button boButton = createStyledButton("Business Owner", "#1E88E5");
        Button skButton = createStyledButton("Shopkeepers", "#2196F3");
        Button logout = createStyledButton("➡️ Logout", "#D32F2F");

        // Logic for navigation (Using setRoot where possible)
        // Logic for navigation (Using setRoot)
dpButton.setOnAction(e -> {
    // Assuming Delivery_partner_page has a createScene(stage) method
    // Replace with your actual class name/method
    stage.getScene().setRoot(new Delivery_partner_page().createScene(stage));
});

boButton.setOnAction(e -> {
    // Assuming BusinessOwnerPage has a createScene(stage) method
    stage.getScene().setRoot(new BusinessOwnerPage().createScene(stage));
});

skButton.setOnAction(e -> {
    // Assuming ShopkeeperAd has a createScene(stage) method
    stage.getScene().setRoot(new ShopkeeperAd().createScene(stage));
});
        
        logout.setOnAction(e -> {
            welcomePage welcome = new welcomePage();
            stage.getScene().setRoot(welcome.createScene(stage));
        });

        VBox buttonPanel = new VBox(20, profileSection, dpButton, boButton, skButton, logout);
        buttonPanel.setPadding(new Insets(30));
        buttonPanel.setAlignment(Pos.TOP_CENTER);
        buttonPanel.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB; -fx-border-width: 0 1 0 0;");
        buttonPanel.setPrefWidth(250);

        // --- DASHBOARD CONTENT (Center) ---
        VBox card1 = createStatCard("Active Shops", "30", "#E3F2FD");
        VBox card2 = createStatCard("Delivery Partners", "10", "#E3F2FD");
        VBox card3 = createStatCard("Active Users", "120", "#E3F2FD");

        HBox statCards = new HBox(30, card1, card2, card3);
        statCards.setAlignment(Pos.CENTER);

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Days");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Revenue");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Daily Income Stats");
        barChart.setPrefHeight(350);
        barChart.setLegendVisible(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (String day : new String[] { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" }) {
            series.getData().add(new XYChart.Data<>(day, Math.random() * 30000));
        }
        barChart.getData().add(series);

        VBox revenueBox = new VBox(10, 
            new Label("Today's Income") {{ setFont(Font.font("Segoe UI", FontWeight.BOLD, 16)); setTextFill(Color.web("#0D47A1")); }},
            new Label("Current Revenue ₹ 18,000") {{ setFont(Font.font("Segoe UI", 14)); }},
            new Label("This Week's Total ₹ 2,40,000") {{ setFont(Font.font("Segoe UI", 14)); }}
        );
        revenueBox.setPadding(new Insets(15));
        revenueBox.setStyle("-fx-background-color: #E3F2FD; -fx-border-color: #BBDEFB; -fx-border-radius: 8; -fx-background-radius: 8;");

        VBox centerPanel = new VBox(25, statCards, barChart, revenueBox);
        centerPanel.setPadding(new Insets(30));
        centerPanel.setStyle("-fx-background-color: #FAFAFA;");

        BorderPane root = new BorderPane();
        root.setLeft(buttonPanel);
        root.setCenter(centerPanel);

        return root;
    }

    private Button createStyledButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand;");
        btn.setPrefSize(200, 40);
        return btn;
    }

    private VBox createStatCard(String title, String count, String bgColor) {
        Label titleLabel = new Label(title);
        Label countLabel = new Label(count);
        countLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        VBox card = new VBox(5, titleLabel, countLabel);
        card.setPadding(new Insets(15));
        card.setStyle("-fx-background-color: " + bgColor + "; -fx-border-color: #BBDEFB; -fx-border-radius: 10; -fx-background-radius: 10;");
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(180);
        return card;
    }
}