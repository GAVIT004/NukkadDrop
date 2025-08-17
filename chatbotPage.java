package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class chatbotPage {

    public Parent createScene(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #0a0a1a, #19193b);" +
            "-fx-font-family: 'Segoe UI', 'Inter', Arial, sans-serif;"
        );

        // Title
        Label title = new Label("💬 NukkadBot Assistant");
        title.setFont(Font.font("Inter", 28));
        title.setTextFill(Color.web("#16ffe7"));
        BorderPane.setAlignment(title, Pos.CENTER);
        root.setTop(title);

        // Chat area
        TextArea chatArea = new TextArea();
        chatArea.setWrapText(true);
        chatArea.setEditable(false);
        chatArea.setPrefHeight(340);
        chatArea.setStyle(
            "-fx-control-inner-background: #141326;" +
            "-fx-text-fill: #cdeafd;" +
            "-fx-font-family: 'Roboto';" +
            "-fx-font-size: 14px;" +
            "-fx-background-insets: 0;" +
            "-fx-border-color: transparent;"
        );

        // Input and send button
        TextField userInput = new TextField();
        userInput.setPromptText("Type your message...");
        styleTextField(userInput);

        Button sendButton = new Button("Send");
        styleAccentButton(sendButton);
        sendButton.setDefaultButton(true);

        sendButton.setOnAction(e -> {
            String message = userInput.getText().trim();
            if (!message.isEmpty()) {
                chatArea.appendText("You: " + message + "\n");
                chatArea.appendText("Bot: " + getBotResponse(message) + "\n\n");
                userInput.clear();
                chatArea.setScrollTop(Double.MAX_VALUE);
            }
        });

        HBox inputBox = new HBox(10, userInput, sendButton);
        inputBox.setPadding(new Insets(8, 10, 8, 10));
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setStyle("-fx-background-color: #1c1b33; -fx-background-radius: 10;");

        // FAQs inside chatbot area
        Label faqTitle = new Label("💡 Frequently Asked Questions");
        faqTitle.setFont(Font.font("Inter", 17));
        faqTitle.setTextFill(Color.web("#22fdfc"));
        faqTitle.setPadding(new Insets(10, 0, 5, 0));

        VBox faqList = new VBox(10,
            createFaqButton("How do I add my products to the platform?",
                "To add your products, go to your dashboard and click 'Add Product'.\nFill all required details such as name, price, and upload images.\nOnce submitted, your product will be visible to customers.",
                chatArea),
            createFaqButton("How are orders managed and delivered?",
                "Orders placed by customers will appear in your order list.\nAccept orders to start preparing them.\nUse the delivery partner service integrated into the platform to manage your shipments.",
                chatArea),
            createFaqButton("What should I do if I need support or help?",
                "You can reach out through the 'Support' button on the top right corner.\nAlternatively, ask the NukkadBot here for quick help or visit our Help Center on the website.",
                chatArea)
        );
        faqList.setPadding(new Insets(7, 0, 4, 0));

        VBox chatBox = new VBox(16, chatArea, inputBox, faqTitle, faqList);
        chatBox.setPadding(new Insets(18));
        chatBox.setStyle(
            "-fx-background-color: linear-gradient(to bottom right,#181832,#20204a 80%);" +
            "-fx-background-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, #00ffe91a, 20, 0.12, 0, 7);"
        );

        VBox container = new VBox(chatBox);
        container.setAlignment(Pos.CENTER);
        root.setCenter(container);

        // Back button
        Button backButton = new Button("← Back");
        backButton.setFont(Font.font("Inter", 15));
        backButton.setTextFill(Color.web("#16ffe7"));
        backButton.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: #16ffe7;" +
            "-fx-border-radius: 10;" +
            "-fx-padding: 6 18;" +
            "-fx-cursor: hand;"
        );
        backButton.setOnMouseEntered(e -> backButton.setStyle(
                "-fx-background-color: #16ffe7;" +
                "-fx-text-fill: #181832;" +
                "-fx-border-radius: 10;" +
                "-fx-padding: 6 18;" +
                "-fx-cursor: hand;"
        ));
        backButton.setOnMouseExited(e -> backButton.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #16ffe7;" +
                "-fx-border-color: #16ffe7;" +
                "-fx-border-radius: 10;" +
                "-fx-padding: 6 18;" +
                "-fx-cursor: hand;"
        ));
        backButton.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            Scene scene = new Scene(home.createHomePage(stage), 1200, 750);
            stage.setScene(scene);
        });

        HBox backBox = new HBox(backButton);
        backBox.setPadding(new Insets(10));
        backBox.setAlignment(Pos.CENTER_LEFT);
        root.setBottom(backBox);

        return root;
    }

    private Button createFaqButton(String question, String answer, TextArea chatArea) {
        Button faqBtn = new Button(question);
        faqBtn.setFont(Font.font("Inter", 14));
        faqBtn.setStyle(
            "-fx-background-color: #141326;" +
            "-fx-text-fill: #e3e4fa;" +
            "-fx-background-radius: 9;" +
            "-fx-padding: 9 15;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #22fdfc;" +
            "-fx-border-width: 1.2;" +
            "-fx-cursor: hand;"
        );
        faqBtn.setOnMouseEntered(e -> faqBtn.setStyle(
            "-fx-background-color: #23214b;" +
            "-fx-text-fill: #16ffe7;" +
            "-fx-background-radius: 9;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #22fdfc;" +
            "-fx-border-width: 1.9;" +
            "-fx-padding: 9 15;" +
            "-fx-cursor: hand;"
        ));
        faqBtn.setOnMouseExited(e -> faqBtn.setStyle(
            "-fx-background-color: #141326;" +
            "-fx-text-fill: #e3e4fa;" +
            "-fx-background-radius: 9;" +
            "-fx-padding: 9 15;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #22fdfc;" +
            "-fx-border-width: 1.2;" +
            "-fx-cursor: hand;"
        ));
        faqBtn.setOnAction(e -> {
            chatArea.appendText("FAQ: " + question + "\n");
            chatArea.appendText("Bot: " + answer + "\n\n");
            chatArea.setScrollTop(Double.MAX_VALUE);
        });
        return faqBtn;
    }

    private String getBotResponse(String input) {
        input = input.toLowerCase();
        if (input.contains("hello") || input.contains("hi")) {
            return "Hello! How can I assist you today?";
        } else if (input.contains("product")) {
            return "You can add or view products from your dashboard.";
        } else if (input.contains("help")) {
            return "I'm here to help! Try asking about orders, deliveries, or payments.";
        } else if (input.contains("bye")) {
            return "Goodbye! Have a great day!";
        } else {
            return "Sorry, I didn’t understand that. Can you please rephrase?";
        }
    }

    private void styleTextField(TextField tf) {
        tf.setStyle(
            "-fx-background-color: #161738;" +
            "-fx-text-fill: #dbefff;" +
            "-fx-prompt-text-fill: #6b90df;" +
            "-fx-background-radius: 9;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #22fdfc;" +
            "-fx-border-width: 1.5;" +
            "-fx-font-size: 14;" +
            "-fx-padding: 8 12 8 12;"
        );
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) {
                tf.setStyle(
                    "-fx-background-color: #191a3c;" +
                    "-fx-text-fill: #def6ff;" +
                    "-fx-prompt-text-fill: #8adfef;" +
                    "-fx-background-radius: 9;" +
                    "-fx-border-radius: 9;" +
                    "-fx-border-color: #16ffe7;" +
                    "-fx-border-width: 2.1;" +
                    "-fx-font-size: 14;" +
                    "-fx-padding: 8 12 8 12;"
                );
            } else {
                styleTextField(tf);
            }
        });
    }

    private void styleAccentButton(Button btn) {
        btn.setStyle(
            "-fx-background-color: #16ffe7;" +
            "-fx-text-fill: #101527;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Inter';" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 8 22;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #23fdc9;" +
            "-fx-text-fill: #181832;" +
            "-fx-font-weight: bold;" +
            "-fx-font-family: 'Inter';" +
            "-fx-background-radius: 10;" +
            "-fx-padding: 8 22;" +
            "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> styleAccentButton(btn));
    }
}
