package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class SupportPage_DP {

    private VBox chatBox;
    private ScrollPane scrollPane;

    public VBox getContent() {
        VBox mainContent = new VBox(30);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(40));
        mainContent.setStyle("-fx-background-color: white;");

        // === Header Info ===
        Label title = new Label("⚒ NukkadDrop Support");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        title.setTextFill(Color.web("#2c7be5"));

        Label subtext = new Label("Need help? Chat with us or contact us directly:");
        subtext.setFont(Font.font("Segoe UI", FontWeight.MEDIUM, 18));
        subtext.setTextFill(Color.web("#555555"));

        Label email = new Label("📧 support@nukkaddrop.com");
        email.setFont(Font.font("Segoe UI", 16));
        email.setTextFill(Color.web("#0D47A1"));

        Label phone = new Label("📞 +91-1234567890");
        phone.setFont(Font.font("Segoe UI", 16));
        phone.setTextFill(Color.web("#0D47A1"));

        // === Chat UI ===
        VBox chatSection = new VBox(15);
        chatSection.setAlignment(Pos.TOP_CENTER);
        chatSection.setPadding(new Insets(20));
        chatSection.setStyle("-fx-background-color: #E3F2FD; -fx-background-radius: 15;");
        chatSection.setMaxWidth(650);

        chatBox = new VBox(10);
        chatBox.setPadding(new Insets(10));
        chatBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        chatBox.setPrefWidth(600);

        scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(300);
        scrollPane.setStyle("-fx-background-radius: 10;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // Initial bot message
        addBotMessage("Hello, how can we help you today?");
        addSuggestedIssues(chatSection);

        // === Input Area ===
        TextField userInput = new TextField();
        userInput.setPromptText("Type your message here...");
        userInput.setPrefHeight(40);
        userInput.setPrefWidth(450);
        userInput.setStyle("-fx-background-radius: 10;");

        Button sendButton = new Button("Send");
        styleWhiteButton(sendButton);

        HBox inputBox = new HBox(10, userInput, sendButton);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(10, 0, 0, 0));

        sendButton.setOnAction(e -> {
            String msg = userInput.getText().trim();
            if (!msg.isEmpty()) {
                addUserMessage(msg);
                userInput.clear();
                scrollPane.setVvalue(1.0);
                addBotMessage("Thanks for your message. Our coordinator will reach out to you soon!");
            }
        });

        chatSection.getChildren().addAll(scrollPane, inputBox);
        mainContent.getChildren().addAll(title, subtext, email, phone, chatSection);
        return mainContent;
    }

    // === Helper Methods ===
    private void addBotMessage(String message) {
        Label label = new Label("Bot: " + message);
        label.setWrapText(true);
        label.setFont(Font.font("Arial", 16));
        label.setStyle("-fx-background-color: #e0e0e0; -fx-padding: 10; -fx-background-radius: 10;");
        label.setMaxWidth(580);
        chatBox.getChildren().add(label);
        scrollPane.setVvalue(1.0);
    }

    private void addUserMessage(String message) {
        Label label = new Label("You: " + message);
        label.setWrapText(true);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setStyle("-fx-background-color: #bbdefb; -fx-padding: 10; -fx-background-radius: 10;");
        label.setMaxWidth(580);
        label.setAlignment(Pos.CENTER_RIGHT);
        VBox.setMargin(label, new Insets(0, 0, 0, 100));
        chatBox.getChildren().add(label);
        scrollPane.setVvalue(1.0);
    }

    private void addSuggestedIssues(VBox container) {
        HBox issueButtons = new HBox(10);
        issueButtons.setAlignment(Pos.CENTER);

        Button locationIssue = new Button("Location Not Found");
        Button paymentIssue = new Button("Payment Issue");
        Button wrongItem = new Button("Wrong Item Received");

        styleWhiteButton(locationIssue);
        styleWhiteButton(paymentIssue);
        styleWhiteButton(wrongItem);

        locationIssue.setOnAction(e -> showSteps("Location Not Found"));
        paymentIssue.setOnAction(e -> showSteps("Payment Issue"));
        wrongItem.setOnAction(e -> showSteps("Wrong Item Received"));

        issueButtons.getChildren().addAll(locationIssue, paymentIssue, wrongItem);
        container.getChildren().add(issueButtons);
    }

    private void showSteps(String issueType) {
        addUserMessage(issueType);
        switch (issueType) {
            case "Location Not Found":
                addBotMessage(
                        "1. Check if GPS is enabled.\n2. Verify the address in the app.\n3. Try refreshing your map.\n4. Contact support if location is incorrect.\n5. We will assist with delivery updates.");
                break;
            case "Payment Issue":
                addBotMessage(
                        "1. Confirm payment from your bank.\n2. Check order confirmation email.\n3. Wait 2-3 hours.\n4. If not resolved, contact support.\n5. Attach payment proof.");
                break;
            case "Wrong Item Received":
                addBotMessage(
                        "1. Take photo of wrong item.\n2. Visit 'My Orders'.\n3. Click on 'Report Issue'.\n4. Fill return form.\n5. Wait for pickup & refund.");
                break;
        }
    }

    private void styleWhiteButton(Button button) {
        button.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        button.setTextFill(Color.web("#0D47A1"));
        button.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 15;" +
                        "-fx-padding: 10 15;" +
                        "-fx-cursor: hand;");
    }
}