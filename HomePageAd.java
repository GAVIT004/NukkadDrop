package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class HomePageAd extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        show(stage);
    }

    public static void show(Stage stage) {
        Text title = new Text("Admin Dashboard");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        title.setFill(Color.web("#0D47A1"));

        Image profileImage = new Image(
                "https://cdn-icons-png.flaticon.com/512/3135/3135715.png",
                80, 80, true, true);
        ImageView profileView = new ImageView(profileImage);
        Circle clip = new Circle(40, 40, 40);
        profileView.setClip(clip);

        VBox profileSection = new VBox(10, title, profileView);
        profileSection.setAlignment(Pos.CENTER);

        Button dpButton = createStyledButton("Delivery Partner", "#1976D2");
        Button boButton = createStyledButton("Business Owner", "#1E88E5");
        Button skButton = createStyledButton("Shopkeepers", "#2196F3");
        Button logout = createStyledButton("➡️ Logout", "#2196F3");

        dpButton.setOnAction(e -> Delivery_partner_page.show(stage));
        boButton.setOnAction(e -> BusinessOwnerPage.show(stage));
        skButton.setOnAction(e -> ShopkeeperAd.show(stage));
        
        // Fixed logout action - removed fullscreen mode
        logout.setOnAction(e -> {
            welcomePage welcome = new welcomePage();
            Stage welcomeStage = new Stage();
            Scene welcomeScene = new Scene(welcome.createScene(welcomeStage), 1550, 800);
            welcomeStage.setScene(welcomeScene);
            welcomeStage.setTitle("NukkadDrop - Login");
            welcomeStage.show();  // Removed setFullScreen(true)
            stage.close();
        });

        VBox buttonPanel = new VBox(20, profileSection, dpButton, boButton, skButton, logout);
        buttonPanel.setPadding(new Insets(30));
        buttonPanel.setAlignment(Pos.TOP_CENTER);
        buttonPanel.setStyle("-fx-background-color: #E3F2FD;");

        VBox card1 = createStatCard("Active Subscribers", "350", "#E3F2FD");
        VBox card2 = createStatCard("Delivery Partners", "75", "#E3F2FD");
        VBox card3 = createStatCard("Active Users", "1200", "#E3F2FD");

        HBox statCards = new HBox(30, card1, card2, card3);
        statCards.setAlignment(Pos.CENTER);
        statCards.setPadding(new Insets(0, 0, 20, 0));

        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("Days");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("Revenue");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        barChart.setTitle("Daily Income Stats");
        barChart.setPrefHeight(350);
        barChart.setLegendVisible(false);
        barChart.setStyle("-fx-background-color: white; -fx-border-radius: 8; -fx-background-radius: 8;");

        XYChart.Series<String, Number> series = new XYChart.Series<>();
        for (String day : new String[] { "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun" }) {
            series.getData().add(new XYChart.Data<>(day, Math.random() * 30000));
        }
        barChart.getData().add(series);

        Label revenueTitle = new Label("Today's Income");
        revenueTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        revenueTitle.setTextFill(Color.web("#0D47A1"));

        Label currentRevenue = new Label("Current Revenue ₹ 18,000");
        currentRevenue.setFont(Font.font("Segoe UI", 14));

        Label monthRevenue = new Label("This Week's Total ₹ 2,40,000");
        monthRevenue.setFont(Font.font("Segoe UI", 14));

        VBox revenueBox = new VBox(10, revenueTitle, currentRevenue, monthRevenue);
        revenueBox.setPadding(new Insets(15));
        revenueBox.setStyle(
                "-fx-background-color: #E3F2FD; " +
                        "-fx-border-color: #BBDEFB; " +
                        "-fx-border-radius: 8; " +
                        "-fx-background-radius: 8;");
        revenueBox.setAlignment(Pos.TOP_LEFT);

        VBox centerPanel = new VBox(25, statCards, barChart, revenueBox);
        centerPanel.setPadding(new Insets(30));
        centerPanel.setAlignment(Pos.TOP_LEFT);
        centerPanel.setStyle("-fx-background-color: #FAFAFA;");

        BorderPane root = new BorderPane();
        root.setLeft(buttonPanel);
        root.setCenter(centerPanel);

        Scene scene = new Scene(root, 1550, 800);
        stage.setTitle("NukkadDrop | Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    private static Button createStyledButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;");
        btn.setPrefSize(200, 40);
        btn.setOnMouseEntered(e -> btn.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 4);"));
        btn.setOnMouseExited(e -> btn.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"));
        return btn;
    }

    private static VBox createStatCard(String title, String count, String bgColor) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        titleLabel.setTextFill(Color.web("#0D47A1"));

        Label countLabel = new Label(count);
        countLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        countLabel.setTextFill(Color.web("#0D47A1"));

        VBox card = new VBox(5, titleLabel, countLabel);
        card.setPadding(new Insets(15));
        card.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                        "-fx-border-color: #BBDEFB;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-radius: 10;");
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(180);
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}