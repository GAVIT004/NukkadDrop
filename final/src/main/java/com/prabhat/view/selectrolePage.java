package com.prabhat.view;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

public class selectrolePage extends Application {

    public static String selectedRole = null;
    private Stage primaryStage;
    
    // Store cards to manage selection highlights
    private final List<VBox> cardList = new ArrayList<>();
    private Button continueBtn;

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        Scene scene = new Scene(createScene(primaryStage), 1550, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("NukkadDrop | Select Role");
        primaryStage.show();
    }

    public Parent createScene(Stage stage) {
        this.primaryStage = stage;
        selectedRole = null; // Reset selection on load

        // --- BACKGROUND ---
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0D1F4B, #1A2A6C);");

        // --- BACK BUTTON (Top Left) ---
        Button backBtn = new Button("← Back to Login");
        backBtn.setFont(Font.font("System", FontWeight.BOLD, 14));
        backBtn.setTextFill(Color.WHITE);
        backBtn.setStyle("-fx-background-color: transparent; -fx-cursor: hand;");
        backBtn.setOnMouseEntered(e -> backBtn.setTextFill(Color.web("#4facfe")));
        backBtn.setOnMouseExited(e -> backBtn.setTextFill(Color.WHITE));
        backBtn.setOnAction(e -> {
            welcomePage welcome = new welcomePage();
            primaryStage.getScene().setRoot(welcome.createScene(primaryStage));
        });
        
        StackPane.setAlignment(backBtn, Pos.TOP_LEFT);
        StackPane.setMargin(backBtn, new Insets(30, 0, 0, 40));

        // --- MAIN LAYOUT ---
        VBox mainLayout = new VBox(25);
        mainLayout.setAlignment(Pos.CENTER);
        mainLayout.setMaxWidth(1000);

        // --- HEADER SECTION ---
        VBox headerBox = new VBox(10);
        headerBox.setAlignment(Pos.CENTER);
        
        Text logo = new Text("NukkadDrop");
        logo.setFill(Color.WHITE);
        logo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 36));
        
        Text subtitle = new Text("Smart B2B Delivery Platform");
        subtitle.setFill(Color.web("#A0B2C6"));
        subtitle.setFont(Font.font("Arial", 18));
        
        headerBox.getChildren().addAll(logo, subtitle);
        VBox.setMargin(headerBox, new Insets(0, 0, 30, 0));

        // --- MAIN HEADING ---
        VBox headingBox = new VBox(5);
        headingBox.setAlignment(Pos.CENTER);
        
        Text selectRoleHeading = new Text("Choose Your Role 👇");
        selectRoleHeading.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        selectRoleHeading.setFill(Color.web("#4facfe"));
        
        Text subHeading = new Text("Select how you want to continue to setup your account");
        subHeading.setFont(Font.font("Arial", 16));
        subHeading.setFill(Color.WHITE);
        
        headingBox.getChildren().addAll(selectRoleHeading, subHeading);
        VBox.setMargin(headingBox, new Insets(0, 0, 20, 0));

        // --- ROLE CARDS ---
        HBox cardsBox = new HBox(40);
        cardsBox.setAlignment(Pos.CENTER);

        VBox ownerCard = createRoleCard(
                "Business Owner", 
                "Manage multiple shops and track enterprise deliveries.",
                "Assets/image/bussinessowner.jpg", 
                "-fx-background-color: linear-gradient(to bottom right, #1E88E5, #1565C0);", 
                "Business_Owner"
        );
        
        VBox shopkeeperCard = createRoleCard(
                "Shopkeeper", 
                "Connect with owners and request stock deliveries easily.",
                "Assets/image/shopkeeper.jpg", 
                "-fx-background-color: linear-gradient(to bottom right, #8E24AA, #6A1B9A);", 
                "Shopkeeper"
        );
        
        VBox deliveryCard = createRoleCard(
                "Delivery Partner", 
                "Deliver local goods and track your daily earnings.",
                "Assets/image/delevarypart.jpg", 
                "-fx-background-color: linear-gradient(to bottom right, #E53935, #C62828);", 
                "Delivery_Partner"
        );

        cardsBox.getChildren().addAll(ownerCard, shopkeeperCard, deliveryCard);

        // --- CONTINUE BUTTON ---
        continueBtn = new Button("Continue →");
        continueBtn.setFont(Font.font("System", FontWeight.BOLD, 18));
        continueBtn.setPrefWidth(250);
        continueBtn.setPrefHeight(50);
        continueBtn.setDisable(true); // Disabled initially
        updateContinueButtonStyle(false); // Apply disabled style

        continueBtn.setOnAction(e -> {
            if (selectedRole != null) {
                navigateToRegistration(selectedRole);
            }
        });

        VBox.setMargin(continueBtn, new Insets(40, 0, 0, 0));

        // Assemble Main Layout
        mainLayout.getChildren().addAll(headerBox, headingBox, cardsBox, continueBtn);
        root.getChildren().addAll(mainLayout, backBtn);

        // --- PAGE FADE-IN ANIMATION ---
        root.setOpacity(0);
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1), root);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        return root;
    }

    private VBox createRoleCard(String title, String description, String imagePath, String gradientStyle, String roleId) {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30, 20, 30, 20));
        card.setPrefSize(280, 320);
        card.setMaxSize(280, 320);
        
        // Base styling for the card
        String baseStyle = gradientStyle + " -fx-background-radius: 20; -fx-cursor: hand;";
        card.setStyle(baseStyle);

        // Drop Shadow
        DropShadow shadow = new DropShadow(15, Color.color(0, 0, 0, 0.4));
        card.setEffect(shadow);

        // Image handling with fallback
        ImageView imgView;
        try {
            imgView = new ImageView(new Image(getClass().getResourceAsStream("/" + imagePath)));
        } catch (Exception e) {
            imgView = new ImageView(); 
            System.err.println("Could not load image: " + imagePath);
        }
        imgView.setFitHeight(100);
        imgView.setFitWidth(100);

        // Text elements
        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        titleText.setFill(Color.WHITE);

        Text descText = new Text(description);
        descText.setFont(Font.font("Arial", 14));
        descText.setFill(Color.web("#E0E0E0"));
        descText.setWrappingWidth(230);
        descText.setTextAlignment(TextAlignment.CENTER);

        card.getChildren().addAll(imgView, titleText, descText);
        cardList.add(card);

        // Scale Animation setup
        ScaleTransition scaleIn = new ScaleTransition(Duration.millis(200), card);
        scaleIn.setToX(1.05);
        scaleIn.setToY(1.05);
        
        ScaleTransition scaleOut = new ScaleTransition(Duration.millis(200), card);
        scaleOut.setToX(1.0);
        scaleOut.setToY(1.0);

        // Interactions
        card.setOnMouseEntered(e -> {
            if (!roleId.equals(selectedRole)) {
                scaleIn.playFromStart();
                card.setEffect(new DropShadow(25, Color.color(0, 0, 0, 0.6)));
            }
        });

        card.setOnMouseExited(e -> {
            if (!roleId.equals(selectedRole)) {
                scaleOut.playFromStart();
                card.setEffect(shadow);
            }
        });

        card.setOnMouseClicked(e -> {
            // Update selected role
            selectedRole = roleId;
            
            // Enable Continue Button
            continueBtn.setDisable(false);
            updateContinueButtonStyle(true);

            // Reset all cards to unselected state
            for (VBox c : cardList) {
                c.setScaleX(1.0);
                c.setScaleY(1.0);
                c.setStyle(c.getStyle().replace(" -fx-border-color: white; -fx-border-width: 3; -fx-border-radius: 20;", ""));
                c.setEffect(new DropShadow(15, Color.color(0, 0, 0, 0.4)));
            }

            // Apply selected styling to clicked card
            card.setScaleX(1.08);
            card.setScaleY(1.08);
            card.setStyle(baseStyle + " -fx-border-color: white; -fx-border-width: 3; -fx-border-radius: 20;");
            card.setEffect(new DropShadow(30, Color.web("#4facfe", 0.6)));
        });

        return card;
    }

    private void updateContinueButtonStyle(boolean isEnabled) {
        if (isEnabled) {
            String normalStyle = "-fx-background-color: linear-gradient(to right, #4facfe, #00f2fe); -fx-text-fill: white; -fx-background-radius: 25; -fx-cursor: hand;";
            String hoverStyle = "-fx-background-color: linear-gradient(to right, #3aa0eb, #00d4df); -fx-text-fill: white; -fx-background-radius: 25; -fx-cursor: hand;";
            
            continueBtn.setStyle(normalStyle);
            continueBtn.setOnMouseEntered(e -> continueBtn.setStyle(hoverStyle));
            continueBtn.setOnMouseExited(e -> continueBtn.setStyle(normalStyle));
            continueBtn.setEffect(new DropShadow(15, Color.web("#4facfe", 0.4)));
        } else {
            continueBtn.setStyle("-fx-background-color: #3A4C6B; -fx-text-fill: #8A9BB5; -fx-background-radius: 25;");
            continueBtn.setOnMouseEntered(null);
            continueBtn.setOnMouseExited(null);
            continueBtn.setEffect(null);
        }
    }

    private void navigateToRegistration(String role) {
        System.out.println("Selected Role: " + role);

        try {
            if (role.equals("Business_Owner")) {
                boRegistration boReg = new boRegistration();
                primaryStage.getScene().setRoot(boReg.createContent(primaryStage));
            } else if (role.equals("Shopkeeper")) {
                shopRegistration skReg = new shopRegistration();
                primaryStage.getScene().setRoot(skReg.createContent(primaryStage));
            } else if (role.equals("Delivery_Partner")) {
                dpRegistration dpReg = new dpRegistration();
                primaryStage.getScene().setRoot(dpReg.createContent(primaryStage));
            }
        } catch (Exception ex) {
            System.err.println("Error navigating to registration: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}