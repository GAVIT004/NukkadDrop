package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.awt.Desktop;
import java.net.URI;

public class AboutUs {
    private Stage primaryStage;
    private Scene mainWelcomeScene;

    public void setMainWelcomeScene(Scene mainWelcomeScene) {
        this.mainWelcomeScene = mainWelcomeScene;
    }

    public VBox createAboutScene(Stage primaryStage) {
        this.primaryStage = primaryStage;
        
        VBox content = new VBox(30);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #0f172a;");
        content.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("ABOUT NUKKADDROP");
        title.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 32));
        title.setTextFill(Color.WHITE);
        title.setPadding(new Insets(0, 0, 20, 0));
        
        Separator titleSeparator = new Separator();
        titleSeparator.setPrefWidth(300);
        titleSeparator.setPadding(new Insets(0, 0, 30, 0));
        titleSeparator.setStyle("-fx-background-color: #3b82f6;");

        Label mission = new Label("Empowering Local Businesses Through Technology");
        mission.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        mission.setTextFill(Color.web("#93c5fd"));
        mission.setPadding(new Insets(0, 0, 40, 0));
        mission.setAlignment(Pos.CENTER);

        VBox founderCard = new VBox(20);
        founderCard.setPadding(new Insets(30));
        founderCard.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 15;");
        founderCard.setAlignment(Pos.CENTER);
        founderCard.setMaxWidth(800);

        Label founderHeader = new Label("OUR TEAM");
        founderHeader.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        founderHeader.setTextFill(Color.WHITE);

        HBox founderContent = new HBox(30);
        founderContent.setAlignment(Pos.CENTER);

        ImageView founderImage = new ImageView(new Image("Assets/image/OIP (4).jpg"));
        founderImage.setFitWidth(150);
        founderImage.setFitHeight(150);
        Circle clip = new Circle(75, 75, 75);
        founderImage.setClip(clip);
        
        StackPane imageContainer = new StackPane(founderImage);
        imageContainer.setStyle("-fx-border-color: #3b82f6; -fx-border-width: 3; -fx-border-radius: 100;");

        VBox founderInfo = new VBox(15);
        Label founderDesc = new Label("NukkadDrop was founded by a team passionate about empowering local businesses. "
                + "We understand the challenges faced by small shopkeepers and suppliers, "
                + "and we've built a platform that bridges the gap between them through technology.");
        founderDesc.setFont(Font.font("Arial", 16));
        founderDesc.setTextFill(Color.web("#e2e8f0"));
        founderDesc.setWrapText(true);
        founderDesc.setLineSpacing(5);
        founderDesc.setMaxWidth(500);

        HBox socials = new HBox(15);
        socials.setAlignment(Pos.CENTER);
        
        Button linkedin = createSocialButton("LinkedIn", "#0A66C2");
        Button insta = createSocialButton("Instagram", "#E1306C");
        Button yt = createSocialButton("YouTube", "#FF0000");
        
        linkedin.setOnAction(e -> openURL("https://www.linkedin.com/company/nukkaddrop"));
        insta.setOnAction(e -> openURL("https://www.instagram.com/nukkaddrop"));
        yt.setOnAction(e -> openURL("https://www.youtube.com/nukkaddrop"));
        
        socials.getChildren().addAll(linkedin, insta, yt);
        founderInfo.getChildren().addAll(founderDesc, socials);
        founderContent.getChildren().addAll(imageContainer, founderInfo);
        founderCard.getChildren().addAll(founderHeader, founderContent);

        // Platform description
        VBox platformBox = new VBox(15);
        platformBox.setPadding(new Insets(30));
        platformBox.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 15;");
        platformBox.setAlignment(Pos.CENTER);
        platformBox.setMaxWidth(800);
        
        Label platformTitle = new Label("OUR PLATFORM");
        platformTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        platformTitle.setTextFill(Color.WHITE);
        
        Label platformDesc = new Label("NukkadDrop is a revolutionary B2B platform designed specifically for small shopkeepers and suppliers. "
                + "We provide a seamless connection between local businesses, offering competitive pricing, reliable delivery, "
                + "and inventory management tools. Our mission is to give small businesses the technological edge to compete "
                + "and thrive in today's market.");
        platformDesc.setFont(Font.font("Arial", 16));
        platformDesc.setTextFill(Color.web("#e2e8f0"));
        platformDesc.setWrapText(true);
        platformDesc.setLineSpacing(5);
        platformDesc.setMaxWidth(700);
        
        platformBox.getChildren().addAll(platformTitle, platformDesc);

        // Features Section
        VBox featuresBox = new VBox(20);
        featuresBox.setPadding(new Insets(30));
        featuresBox.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 15;");
        featuresBox.setAlignment(Pos.CENTER);
        featuresBox.setMaxWidth(800);

        Label featuresTitle = new Label("KEY FEATURES");
        featuresTitle.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        featuresTitle.setTextFill(Color.WHITE);

        // Features Grid - 2 columns
        GridPane featuresGrid = new GridPane();
        featuresGrid.setHgap(30);
        featuresGrid.setVgap(30);
        featuresGrid.setAlignment(Pos.CENTER);
        featuresGrid.setPadding(new Insets(20, 0, 20, 0));

        String[][] features = {
                {"Easy Ordering", "Intuitive interface for quick ordering of shop essentials"},
                {"Competitive Pricing", "Best prices from multiple suppliers in your area"},
                {"Reliable Delivery", "On-time delivery with our trusted partner network"},
                {"Inventory Management", "Smart tools to track and optimize your stock"},
                {"24/7 Support", "Dedicated support team always available"},
                {"Business Analytics", "Insights to help grow your business"}
        };

        for (int i = 0; i < features.length; i++) {
            VBox featureCard = new VBox(10);
            featureCard.setPadding(new Insets(20, 25, 20, 25));
            featureCard.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 10;");
            featureCard.setPrefWidth(350);
            featureCard.setAlignment(Pos.CENTER_LEFT);

            Label head = new Label(features[i][0]);
            head.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            head.setTextFill(Color.web("#93c5fd"));
            
            // Icon for feature
            Label icon = new Label("•");
            icon.setFont(Font.font("Arial", FontWeight.BOLD, 24));
            icon.setTextFill(Color.web("#3b82f6"));
            
            HBox headerBox = new HBox(10, icon, head);
            headerBox.setAlignment(Pos.CENTER_LEFT);

            Label descLabel = new Label(features[i][1]);
            descLabel.setFont(Font.font("Arial", 15));
            descLabel.setTextFill(Color.web("#cbd5e1"));
            descLabel.setWrapText(true);
            descLabel.setPadding(new Insets(5, 0, 0, 30));

            featureCard.getChildren().addAll(headerBox, descLabel);
            featuresGrid.add(featureCard, i % 2, i / 2);
        }

        featuresBox.getChildren().addAll(featuresTitle, featuresGrid);

        VBox ctaBox = new VBox(20);
        ctaBox.setPadding(new Insets(30));
        ctaBox.setStyle("-fx-background-color: #1e293b; -fx-background-radius: 15;");
        ctaBox.setAlignment(Pos.CENTER);
        ctaBox.setMaxWidth(800);
        
        Label ctaTitle = new Label("READY TO TRANSFORM YOUR BUSINESS?");
        ctaTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        ctaTitle.setTextFill(Color.WHITE);
        
        Label ctaSubtitle = new Label("Join thousands of shopkeepers and suppliers already using NukkadDrop");
        ctaSubtitle.setFont(Font.font("Arial", 16));
        ctaSubtitle.setTextFill(Color.web("#e2e8f0"));
        
        HBox ctaButtons = new HBox(30);
        ctaButtons.setAlignment(Pos.CENTER);
        
        Button contactBtn = createActionButton("CONTACT US", "#3b82f6");
        Button signUpBtn = createActionButton("SIGN UP NOW", "#10b981");
        Button backBtn = createActionButton("BACK TO HOME", "#8b5cf6");
        
        contactBtn.setOnAction(e -> openURL("mailto:contact@nukkaddrop.com"));
        backBtn.setOnAction(e -> {
            if (primaryStage != null && mainWelcomeScene != null) {
                primaryStage.setScene(mainWelcomeScene);
                primaryStage.setTitle("NukkadDrop - Welcome");
            }
        });
        
        ctaButtons.getChildren().addAll(contactBtn, signUpBtn, backBtn);
        ctaBox.getChildren().addAll(ctaTitle, ctaSubtitle, ctaButtons);

        content.getChildren().addAll(title, titleSeparator, mission, founderCard, platformBox, featuresBox, ctaBox);
        
        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");
        
        VBox aboutBox = new VBox(scrollPane);
        aboutBox.setStyle("-fx-background-color: #0f172a;");
        return aboutBox;
    }

    private Button createSocialButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; " +
                     "-fx-text-fill: white; " +
                     "-fx-font-weight: bold; " +
                     "-fx-font-size: 14px; " +
                     "-fx-padding: 8 20; " +
                     "-fx-background-radius: 5;");
        
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: derive(" + color + ", 20%); " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 8 20; " +
            "-fx-background-radius: 5; " +
            "-fx-cursor: hand;"
        ));
        
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 14px; " +
            "-fx-padding: 8 20; " +
            "-fx-background-radius: 5;"
        ));
        
        return btn;
    }

    private Button createActionButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: " + color + "; " +
                     "-fx-text-fill: white; " +
                     "-fx-font-weight: bold; " +
                     "-fx-font-size: 16px; " +
                     "-fx-padding: 12 30; " +
                     "-fx-background-radius: 8;");
        
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: derive(" + color + ", 20%); " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 16px; " +
            "-fx-padding: 12 30; " +
            "-fx-background-radius: 8; " +
            "-fx-cursor: hand; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.3), 10, 0, 0, 0);"
        ));
        
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + color + "; " +
            "-fx-text-fill: white; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 16px; " +
            "-fx-padding: 12 30; " +
            "-fx-background-radius: 8;"
        ));
        
        return btn;
    }

    private void openURL(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}