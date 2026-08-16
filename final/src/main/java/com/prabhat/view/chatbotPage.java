package com.prabhat.view;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;
import javafx.stage.Stage;
import javafx.util.Duration;

public class chatbotPage {

    private VBox chatContainer;
    private ScrollPane chatScrollPane;
    
    // Theme Colors
    private final String BG_COLOR = "#0f172a"; // Deep slate
    private final String CARD_BG = "#1e293b"; // Slate 800
    private final String USER_BUBBLE = "#0284c7"; // Blue
    private final String BOT_BUBBLE = "#334155"; // Slate 700
    private final String ACCENT_COLOR = "#38bdf8"; // Cyan/Light Blue

    public Parent createScene(Stage stage) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(30, 40, 30, 40));
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #0f172a, #020617);" +
            "-fx-font-family: 'Segoe UI', 'Inter', Arial, sans-serif;"
        );

        // ==========================================
        // 1. TOP HEADER & BACK BUTTON
        // ==========================================
        HBox topBar = new HBox(20);
        topBar.setAlignment(Pos.CENTER_LEFT);
        
        Button backButton = new Button("← Back to Dashboard");
        backButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;");
        backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: rgba(255,255,255,0.2); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;"));
        backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;"));
        backButton.setOnAction(e -> {
            homePage_bo home = new homePage_bo();
            // Preserve window dimensions
            Scene scene = new Scene(home.createHomePage(stage), stage.getWidth(), stage.getHeight());
            stage.setScene(scene);
        });

        Region tSpacer = new Region(); HBox.setHgrow(tSpacer, Priority.ALWAYS);

        // Bot Title & Online Status
        HBox titleBox = new HBox(10);
        titleBox.setAlignment(Pos.CENTER);
        Text botIcon = new Text("🤖"); botIcon.setFont(Font.font(28));
        Text title = new Text("NukkadBot Assistant");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        title.setFill(Color.WHITE);
        
        Circle onlineDot = new Circle(4, Color.web("#10b981")); // Emerald Green
        Text onlineText = new Text("Online");
        onlineText.setFont(Font.font("Segoe UI", 12));
        onlineText.setFill(Color.web("#10b981"));
        HBox statusBox = new HBox(5, onlineDot, onlineText);
        statusBox.setAlignment(Pos.CENTER);

        VBox headerTitles = new VBox(2, title, statusBox);
        headerTitles.setAlignment(Pos.CENTER_LEFT);
        
        titleBox.getChildren().addAll(botIcon, headerTitles);

        topBar.getChildren().addAll(backButton, tSpacer, titleBox, new Region(){{HBox.setHgrow(this, Priority.ALWAYS);}}); // Center title visually
        root.setTop(topBar);

        // ==========================================
        // 2. MAIN CHAT INTERFACE
        // ==========================================
        VBox chatWrapper = new VBox(0);
        chatWrapper.setAlignment(Pos.TOP_CENTER);
        chatWrapper.setMaxWidth(800); // Constraint for modern look
        BorderPane.setAlignment(chatWrapper, Pos.CENTER);
        BorderPane.setMargin(chatWrapper, new Insets(20, 0, 0, 0));
        
        // Glassmorphism Container
        chatWrapper.setStyle("-fx-background-color: " + CARD_BG + "e6; -fx-background-radius: 16; -fx-border-color: #334155; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 20, 0, 0, 10);");

        // --- CHAT MESSAGES AREA ---
        chatContainer = new VBox(15);
        chatContainer.setPadding(new Insets(20));
        chatContainer.setAlignment(Pos.TOP_CENTER);

        chatScrollPane = new ScrollPane(chatContainer);
        chatScrollPane.setFitToWidth(true);
        chatScrollPane.setPrefHeight(500);
        VBox.setVgrow(chatScrollPane, Priority.ALWAYS);
        chatScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-control-inner-background: transparent;");
        chatScrollPane.getStylesheets().add(createScrollStyle());

        // Auto-scroll to bottom logic
        chatContainer.heightProperty().addListener((observable, oldValue, newValue) -> {
            chatScrollPane.setVvalue(1.0);
        });

        // Add Initial Bot Greeting
        addBotMessage("Hi 👋 Business Owner! I'm NukkadBot. How can I help you manage your store today?");

        // --- QUICK REPLY CHIPS (Replacing FAQ Buttons) ---
        HBox chipsBox = new HBox(10);
        chipsBox.setAlignment(Pos.CENTER);
        chipsBox.setPadding(new Insets(10, 20, 10, 20));
        chipsBox.getChildren().addAll(
            createQuickReplyChip("➕ Add Product"),
            createQuickReplyChip("📦 Track Orders"),
            createQuickReplyChip("🎧 Contact Support")
        );

        // --- INPUT AREA ---
        HBox inputBox = new HBox(12);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(20));
        inputBox.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 0 0 16 16; -fx-border-color: #334155; -fx-border-width: 1 0 0 0; -fx-border-radius: 0 0 16 16;");

        TextField userInput = new TextField();
        userInput.setPromptText("Message NukkadBot...");
        HBox.setHgrow(userInput, Priority.ALWAYS);
        userInput.setStyle("-fx-background-color: #1e293b; -fx-text-fill: white; -fx-prompt-text-fill: #64748b; -fx-background-radius: 20; -fx-border-radius: 20; -fx-border-color: #334155; -fx-border-width: 1; -fx-padding: 12 20; -fx-font-size: 15px;");
        
        userInput.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) userInput.setStyle(userInput.getStyle().replace("-fx-border-color: #334155;", "-fx-border-color: " + ACCENT_COLOR + ";"));
            else userInput.setStyle(userInput.getStyle().replace("-fx-border-color: " + ACCENT_COLOR + ";", "-fx-border-color: #334155;"));
        });

        Button sendButton = new Button("📩");
        sendButton.setStyle("-fx-background-color: " + ACCENT_COLOR + "; -fx-text-fill: white; -fx-font-size: 18px; -fx-background-radius: 50%; -fx-min-width: 45px; -fx-min-height: 45px; -fx-cursor: hand;");
        
        ScaleTransition stPress = new ScaleTransition(Duration.millis(100), sendButton); stPress.setToX(0.9); stPress.setToY(0.9);
        ScaleTransition stRelease = new ScaleTransition(Duration.millis(100), sendButton); stRelease.setToX(1.0); stRelease.setToY(1.0);
        sendButton.setOnMousePressed(e -> stPress.play());
        sendButton.setOnMouseReleased(e -> stRelease.play());

        // SEND LOGIC
        Runnable sendMessage = () -> {
            String msg = userInput.getText().trim();
            if (!msg.isEmpty()) {
                addUserMessage(msg);
                userInput.clear();
                
                // Disable input while bot "types"
                userInput.setDisable(true);
                sendButton.setDisable(true);
                chipsBox.setDisable(true);

                // Add "Typing..." indicator
                HBox typingIndicator = createTypingIndicator();
                chatContainer.getChildren().add(typingIndicator);

                // Delay to simulate bot thinking
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(ev -> {
                    chatContainer.getChildren().remove(typingIndicator);
                    addBotMessage(getBotResponse(msg));
                    
                    userInput.setDisable(false);
                    sendButton.setDisable(false);
                    chipsBox.setDisable(false);
                    userInput.requestFocus();
                });
                pause.play();
            }
        };

        sendButton.setOnAction(e -> sendMessage.run());
        userInput.setOnAction(e -> sendMessage.run()); // Press Enter to send

        inputBox.getChildren().addAll(userInput, sendButton);
        chatWrapper.getChildren().addAll(chatScrollPane, chipsBox, inputBox);
        
        root.setCenter(chatWrapper);

        // --- Entry Fade Animation ---
        root.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(800), root);
        ft.setToValue(1.0);
        ft.play();

        return root;
    }

    // ==========================================
    // CHAT BUBBLE GENERATORS
    // ==========================================
    
    private void addUserMessage(String text) {
        HBox messageWrapper = new HBox();
        messageWrapper.setAlignment(Pos.CENTER_RIGHT);
        messageWrapper.setPadding(new Insets(5, 10, 5, 40));

        TextFlow textFlow = new TextFlow();
        Text msgText = new Text(text);
        msgText.setFill(Color.WHITE);
        msgText.setFont(Font.font("Segoe UI", 15));
        textFlow.getChildren().add(msgText);
        textFlow.setPadding(new Insets(12, 16, 12, 16));
        textFlow.setStyle("-fx-background-color: " + USER_BUBBLE + "; -fx-background-radius: 16 16 0 16;");

        messageWrapper.getChildren().add(textFlow);
        
        // Add with fade animation
        messageWrapper.setOpacity(0);
        chatContainer.getChildren().add(messageWrapper);
        FadeTransition ft = new FadeTransition(Duration.millis(300), messageWrapper);
        ft.setToValue(1.0); ft.play();
    }

    private void addBotMessage(String text) {
        HBox messageWrapper = new HBox(10);
        messageWrapper.setAlignment(Pos.TOP_LEFT);
        messageWrapper.setPadding(new Insets(5, 40, 5, 10));

        // Bot Avatar
        StackPane avatarBox = new StackPane();
        avatarBox.setPrefSize(30, 30);
        avatarBox.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 50%; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 50%;");
        Text icon = new Text("🤖"); icon.setFont(Font.font(16));
        avatarBox.getChildren().add(icon);

        TextFlow textFlow = new TextFlow();
        Text msgText = new Text(text);
        msgText.setFill(Color.web("#e2e8f0"));
        msgText.setFont(Font.font("Segoe UI", 15));
        textFlow.getChildren().add(msgText);
        textFlow.setPadding(new Insets(12, 16, 12, 16));
        textFlow.setStyle("-fx-background-color: " + BOT_BUBBLE + "; -fx-background-radius: 16 16 16 0; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);");

        messageWrapper.getChildren().addAll(avatarBox, textFlow);
        
        // Add with fade animation
        messageWrapper.setOpacity(0);
        chatContainer.getChildren().add(messageWrapper);
        FadeTransition ft = new FadeTransition(Duration.millis(300), messageWrapper);
        ft.setToValue(1.0); ft.play();
    }

    private HBox createTypingIndicator() {
        HBox messageWrapper = new HBox(10);
        messageWrapper.setAlignment(Pos.TOP_LEFT);
        messageWrapper.setPadding(new Insets(5, 40, 5, 10));

        StackPane avatarBox = new StackPane();
        avatarBox.setPrefSize(30, 30);
        avatarBox.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 50%; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 50%;");
        Text icon = new Text("🤖"); icon.setFont(Font.font(16));
        avatarBox.getChildren().add(icon);

        Text typingTxt = new Text("Typing...");
        typingTxt.setFill(Color.web(ACCENT_COLOR));
        typingTxt.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));
        
        HBox box = new HBox(typingTxt);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(12, 16, 12, 16));
        box.setStyle("-fx-background-color: " + BOT_BUBBLE + "; -fx-background-radius: 16 16 16 0;");

        messageWrapper.getChildren().addAll(avatarBox, box);
        return messageWrapper;
    }

    private Button createQuickReplyChip(String text) {
        Button chip = new Button(text);
        chip.setStyle("-fx-background-color: transparent; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 20; -fx-text-fill: " + ACCENT_COLOR + "; -fx-padding: 6 12; -fx-font-size: 13px; -fx-cursor: hand;");
        
        chip.setOnMouseEntered(e -> chip.setStyle("-fx-background-color: rgba(56, 189, 248, 0.1); -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 20; -fx-text-fill: " + ACCENT_COLOR + "; -fx-padding: 6 12; -fx-font-size: 13px; -fx-cursor: hand;"));
        chip.setOnMouseExited(e -> chip.setStyle("-fx-background-color: transparent; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 20; -fx-text-fill: " + ACCENT_COLOR + "; -fx-padding: 6 12; -fx-font-size: 13px; -fx-cursor: hand;"));
        
        chip.setOnAction(e -> {
            // Auto trigger the message simulation
            addUserMessage(text);
            
            HBox typingIndicator = createTypingIndicator();
            chatContainer.getChildren().add(typingIndicator);
            
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(ev -> {
                chatContainer.getChildren().remove(typingIndicator);
                addBotMessage(getBotResponse(text)); // Uses same logic map
            });
            pause.play();
        });
        
        return chip;
    }

    // ==========================================
    // BACKEND BOT LOGIC (UNCHANGED)
    // ==========================================
    private String getBotResponse(String input) {
        input = input.toLowerCase();
        if (input.contains("hello") || input.contains("hi")) {
            return "Hello! How can I assist you with your business today?";
        } else if (input.contains("product") || input.contains("add product")) {
            return "To add products, navigate back to your Dashboard and click the 'Add Product' button. Fill in the details, upload an image, and click Save.";
        } else if (input.contains("order") || input.contains("track")) {
            return "Orders placed by customers will appear in your 'Order Requests' tab. You can Accept or Reject them from there.";
        } else if (input.contains("support") || input.contains("contact")) {
            return "You can reach our human support team directly at support@nukkaddrop.com or call us at 1800-123-4567.";
        } else if (input.contains("bye")) {
            return "Goodbye! Have a great day scaling your business!";
        } else {
            return "I'm sorry, I didn't quite catch that. Try asking me about adding products, managing orders, or contacting support.";
        }
    }

    private String createScrollStyle() {
        return "data:text/css," +
               ".scroll-pane > .viewport { -fx-background-color: transparent; } " +
               ".scroll-pane { -fx-background-color: transparent; } " +
               ".scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } " +
               ".scroll-bar:vertical .thumb { -fx-background-color: #334155; -fx-background-radius: 4; } " +
               ".scroll-bar:horizontal { -fx-opacity: 0; }";
    }
}