package com.prabhat.view;

import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class helpsupport extends Application {
    private shopmodel shopModel=new shopmodel();
    private shocontroller Shocontroller=new shocontroller();

    private VBox chatBox;
    private ScrollPane scrollPane;

    @Override
    public void start(Stage primaryStage) {
        // === Root Layout ===
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");

        // Left & Right blue side panels
        VBox leftBar = new VBox();
        leftBar.setPrefWidth(140);
        leftBar.setStyle("-fx-background-color: #0D47A1;");
        root.setLeft(leftBar);

        VBox rightBar = new VBox();
        rightBar.setPrefWidth(140);
        rightBar.setStyle("-fx-background-color: #0D47A1;");
        root.setRight(rightBar);

        // === Center Chat Box ===
        VBox centerBox = new VBox(15);
        centerBox.setPadding(new Insets(20));
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setMaxWidth(650);
        centerBox.setStyle("-fx-background-color: #0D47A1; -fx-background-radius: 15;");

        // === Title ===
        Text title = new Text("Welcome to Help and Support");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        title.setFill(Color.WHITE);

        // === Chat Display Area ===
        chatBox = new VBox(10);
        chatBox.setPadding(new Insets(10));
        chatBox.setStyle("-fx-background-color: white; -fx-background-radius: 10;");
        chatBox.setPrefWidth(600);

        scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(350);
        scrollPane.setStyle("-fx-background-radius: 10;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);

        // Initial bot message
        addBotMessage("Hello, welcome to NukkadDrop Help and Support.\nWhat kind of problem are you facing?");
        addSuggestedIssues(centerBox);

        // === User Input ===
        TextField userInput = new TextField();
        userInput.setPromptText("Type your message here...");
        userInput.setPrefHeight(40);
        userInput.setPrefWidth(450);
        userInput.setStyle("-fx-background-radius: 10;");

        Button sendButton = new Button("Send");
        styleWhiteButton(sendButton);
        Button backBtn = new Button("← Back");

        HBox inputBox = new HBox(10, userInput, sendButton, backBtn);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(10, 0, 0, 0));

        sendButton.setOnAction(e -> {

            String msg = userInput.getText().trim();
            if (!msg.isEmpty()) {
                shopModel.setMsg(userInput.getText());
                addUserMessage(msg);
                addBotMessage("Thanks for your message. Our coordinator will reach out to you soon!");
                userInput.clear();
                scrollPane.setVvalue(1.0); // Scroll to bottom

                Shocontroller.adduserrequest(shopModel);


            }
        });

        backBtn.setStyle("-fx-background-color: #0D47A1; -fx-text-fill: white; -fx-font-size: 14px;");
        backBtn.setOnAction(e -> homepage.show(primaryStage)); // ✅ Navigates to homepage

        // === Assemble Center ===
        centerBox.getChildren().addAll(title, scrollPane, inputBox);

        StackPane centerWrapper = new StackPane(centerBox);
        centerWrapper.setPadding(new Insets(20));
        root.setCenter(centerWrapper);

        // === Scene ===
        Scene scene = new Scene(root, 1550, 800);
        primaryStage.setTitle("Help & Support - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // === Helper Methods ===
    private void addBotMessage(String message) {
        Label label = new Label("Bot: " + message);
        label.setWrapText(true);
        label.setFont(Font.font("Arial", 16));
        label.setStyle("-fx-background-color: #e0e0e0; -fx-padding: 10; -fx-background-radius: 10;");
        label.setMaxWidth(580);
        chatBox.getChildren().add(label);
        scrollPane.setVvalue(1.0); // Auto scroll to latest message
    }

    private void addUserMessage(String message) {
        Label label = new Label("You: " + message);
        label.setWrapText(true);
        label.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        label.setStyle("-fx-background-color: #bbdefb; -fx-padding: 10; -fx-background-radius: 10;");
        label.setMaxWidth(580);
        label.setAlignment(Pos.CENTER_RIGHT);
        chatBox.getChildren().add(label);
        scrollPane.setVvalue(1.0); // Auto scroll
    }

    private void addSuggestedIssues(VBox container) {
        HBox issueButtons = new HBox(10);
        issueButtons.setAlignment(Pos.CENTER);

        Button orderIssue = new Button("Order Not Delivered");
        Button paymentIssue = new Button("Payment Issue");
        Button wrongItem = new Button("Wrong Item Received");

        styleWhiteButton(orderIssue);
        styleWhiteButton(paymentIssue);
        styleWhiteButton(wrongItem);

        orderIssue.setOnAction(e -> showSteps("Order Not Delivered"));
        paymentIssue.setOnAction(e -> showSteps("Payment Issue"));
        wrongItem.setOnAction(e -> showSteps("Wrong Item Received"));

        issueButtons.getChildren().addAll(orderIssue, paymentIssue, wrongItem);
        container.getChildren().add(issueButtons);
    }

    private void showSteps(String issueType) {
        addUserMessage(issueType);
        switch (issueType) {
            case "Order Not Delivered":
                addBotMessage(
                        "1. Check your order tracking.\n2. Confirm expected delivery date.\n3. Contact delivery partner.\n4. Wait 24 hrs for update.\n5. If still undelivered, request refund.");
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

    public static void show(Stage stage) {
        helpsupport helpPage = new helpsupport();
        helpPage.start(stage);
    }

}