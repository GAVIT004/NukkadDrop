package com.prabhat.view;

import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.*;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class WelcomePage_DP {

    private VBox centerContent;
    private static WelcomePage_DP instance;
    private static Stage savedStage;
    public static List<DeliveryModel_DP> completedDeliveries = new ArrayList<>();

    public BorderPane showMain(Stage primaryStage) {
        savedStage = primaryStage;
        instance = this;
        primaryStage.setTitle("Welcome - Nukkad Drop");

        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom right, #e6fff3, #cde6ff);");

        HBox topBar = new HBox(15);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: rgba(255,255,255,0.95); -fx-border-color: #2c7be5;");

        ImageView logo = new ImageView(new Image("file:logo.png"));
        logo.setFitHeight(40);
        logo.setPreserveRatio(true);

        Label companyLabel = new Label("Nukkad Drop");
        companyLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        companyLabel.setTextFill(Color.web("#198754"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button assignedBtn = createNavButton("📦 Assigned");
        Button mapBtn = createNavButton("📍 Map");
        Button statsBtn = createNavButton("📈 Stats");
        Button supportBtn = createNavButton("⚒ Support");
        Button feedbackBtn = createNavButton("💬 Feedback");

        Label dpEmoji = new Label("👤");
        dpEmoji.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        dpEmoji.setTextFill(Color.DARKSLATEGRAY);
        dpEmoji.setMinSize(35, 35);
        dpEmoji.setAlignment(Pos.CENTER);
        dpEmoji.setStyle("-fx-background-color: #d1e7dd; -fx-background-radius: 50%;");
        dpEmoji.setCursor(Cursor.HAND);

        StackPane dpStack = new StackPane(dpEmoji);
        dpStack.setPadding(new Insets(2));
        dpStack.setClip(new Circle(17.5, 17.5, 17.5));

        Button profileBtn = new Button("", dpStack);
        profileBtn.setStyle("-fx-background-color: transparent; -fx-padding: 0;");

        topBar.getChildren().addAll(
                logo, companyLabel, spacer,
                assignedBtn, mapBtn, statsBtn, supportBtn, feedbackBtn, profileBtn
        );

        centerContent = new VBox(20);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.setPadding(new Insets(30));

        loadPage(new AssignedDeliveriesPage_DP().getContent());

        assignedBtn.setOnAction(e -> loadPage(new AssignedDeliveriesPage_DP().getContent()));
        mapBtn.setOnAction(e -> loadPage(new DeliveryMapPage_DP("18.5195", "73.8553", "18.5260", "73.8740").getContent()));
        statsBtn.setOnAction(e -> loadPage(new StatisticsPage_DP().getContent()));
        supportBtn.setOnAction(e -> loadPage(new SupportPage_DP().getContent()));
        feedbackBtn.setOnAction(e -> loadPage(new FeedbackPage_DP().getContent()));
        profileBtn.setOnAction(e -> loadPage(new ProfilePage_DP().getContent()));

        Button logoutBtn = new Button("⬅ Logout");
        logoutBtn.setStyle("-fx-background-color: #ffdddd; -fx-text-fill: #cc0000; -fx-font-size: 13px; -fx-background-radius: 10; -fx-padding: 6 12;");
        logoutBtn.setOnAction(e -> {
            try {
                welcomePage welcome = new welcomePage();
                
                Stage welcomeStage = new Stage();
                
                Scene welcomeScene = new Scene(welcome.createScene(welcomeStage), 1550, 800);
                
                welcomeStage.setScene(welcomeScene);
                welcomeStage.setTitle("NukkadDrop - Login");
                
                Stage currentStage = (Stage) logoutBtn.getScene().getWindow();
                currentStage.close();
                
                welcomeStage.show();
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Logout Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to logout properly. Please try again.");
                alert.showAndWait();
            }
        });

        HBox logoutBox = new HBox(logoutBtn);
        logoutBox.setAlignment(Pos.BOTTOM_LEFT);
        logoutBox.setPadding(new Insets(0, 0, 10, 10));

        VBox contentWrapper = new VBox(centerContent, logoutBox);
        VBox.setVgrow(centerContent, Priority.ALWAYS);

        mainLayout.setTop(topBar);
        mainLayout.setCenter(contentWrapper);

        return mainLayout;
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: linear-gradient(to right, #2c7be5, #1a66cc); " +
                "-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; " +
                "-fx-background-radius: 20; -fx-border-radius: 20; -fx-padding: 8 16;");
        return btn;
    }

    public static void loadPage(VBox content) {
        if (instance != null && instance.centerContent != null) {
            instance.centerContent.getChildren().setAll(content);
        }
    }

    public static void addCompletedDelivery(DeliveryModel_DP delivery) {
        completedDeliveries.add(delivery);
    }

    public static void show(Stage primaryStage) {
        WelcomePage_DP welcomePage = new WelcomePage_DP();
        BorderPane root = welcomePage.showMain(primaryStage);
        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Delivery Partner Dashboard");
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }
}