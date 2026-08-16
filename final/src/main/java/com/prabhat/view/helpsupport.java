package com.prabhat.view;

import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class helpsupport extends Application {
    private final shopmodel shopModel = new shopmodel();
    private final shocontroller shocontrollerInstance = new shocontroller();

    private VBox chatBox;
    private ScrollPane scrollPane;

    @Override
    public void start(Stage primaryStage) {
        // === Root Layout Layer ===
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F8FAFC;"); // Light web backdrop profile

        // Premium Navigation Top Breadcrumb panel
        HBox topNavbarHeader = new HBox();
        topNavbarHeader.setPadding(new Insets(25, 50, 10, 50));
        topNavbarHeader.setAlignment(Pos.CENTER_LEFT);
        
        Button backNavbarBtn = new Button("← Back to Dashboard");
        backNavbarBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748B; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;");
        backNavbarBtn.setOnAction(e -> homepage.show(primaryStage));
        topNavbarHeader.getChildren().add(backNavbarBtn);
        root.setTop(topNavbarHeader);

        // === Center Unified Workspace Module Panel ===
        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(30, 40, 30, 40));
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setMaxWidth(750);
        centerBox.setStyle("-fx-background-color: #0F172A; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.15), 20, 0, 0, 6);");

        // Header Business Meta Tags
        Text title = new Text("NukkadDrop Support Assistant");
        title.setFont(Font.font("System", FontWeight.BOLD, 24));
        title.setFill(Color.WHITE);

        Text subTitle = new Text("Instant automated resolutions. Complex issues are instantly escalated to our core coordinators.");
        subTitle.setFont(Font.font("System", 13));
        subTitle.setFill(Color.web("#94A3B8"));

        VBox headerTextGroup = new VBox(6, title, subTitle);
        headerTextGroup.setAlignment(Pos.CENTER);

        // === Interactive Dynamic Chat Grid Pane Area ===
        chatBox = new VBox(15);
        chatBox.setPadding(new Insets(20));
        chatBox.setStyle("-fx-background-color: #1E293B; -fx-background-radius: 12px;");
        chatBox.setPrefWidth(670);

        scrollPane = new ScrollPane(chatBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(400);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-viewport-background: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // Initialize Automated Onboarding Welcome Strings
        addBotMessage("Hello! Welcome to NukkadDrop Resolution Engine Center. 🏪\n\nI can instantly clear up balance issues, shipping updates, refund processing windows, and account questions. Go ahead and type your concern below!");
        addSuggestedQuickActions();

        // === Bottom Secure User Input Entry Panel Row ===
        TextField userInput = new TextField();
        userInput.setPromptText("Type a question or specify a problem context...");
        userInput.setPrefHeight(45);
        HBox.setHgrow(userInput, Priority.ALWAYS);
        userInput.setStyle("-fx-background-color: #334155; -fx-text-fill: white; -fx-prompt-text-fill: #94A3B8; -fx-background-radius: 8px; -fx-padding: 0 16px; -fx-font-size: 14px;");

        Button sendButton = new Button("Send Message ⚡");
        sendButton.setPrefHeight(45);
        sendButton.setStyle("-fx-background-color: #38BDF8; -fx-text-fill: #0F172A; -fx-font-weight: bold; -fx-background-radius: 8px; -fx-padding: 0 20; -fx-cursor: hand; -fx-font-size: 14px;");

        HBox inputBoxRow = new HBox(12, userInput, sendButton);
        inputBoxRow.setAlignment(Pos.CENTER_LEFT);
        inputBoxRow.setPadding(new Insets(10, 0, 0, 0));

        // Central Action Event Execution Routing Modules
        sendButton.setOnAction(e -> processIncomingUserText(userInput));
        userInput.setOnAction(e -> processIncomingUserText(userInput));

        // Assemble View Ports
        centerBox.getChildren().addAll(headerTextGroup, scrollPane, inputBoxRow);

        StackPane centerWrapper = new StackPane(centerBox);
        centerWrapper.setPadding(new Insets(10, 40, 40, 40));
        root.setCenter(centerWrapper);

        // === Viewport Frame Initialization Scene ===
        Scene scene = new Scene(root, 1550, 850);
        primaryStage.setTitle("Resolution Desk Centre - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Captures input box strings and triggers the evaluation engine pipeline asynchronously.
     */
    private void processIncomingUserText(TextField inputField) {
        String query = inputField.getText().trim();
        if (query.isEmpty()) return;

        // Display user message block on the interface right away
        addUserMessage(query);
        inputField.clear();

        // Asynchronous natural lookup task thread worker execution loop
        new Thread(() -> {
            try {
                // Short simulated processing latency wrapper for natural pacing look
                Thread.sleep(400); 
                
                String cleanQuery = query.toLowerCase();
                String botResponse;
                boolean requiresEscalation = false;

                // ================= COMPREHENSIVE NATURAL INTENT-MATCHING EVALUATION MATRIX =================
                if (cleanQuery.contains("refund") || cleanQuery.contains("money back") || cleanQuery.contains("reimburse")) {
                    botResponse = "💳 **Refund Processing Policy:**\nFor items paid online, refunds are automatically returned to your original payment method within **2-3 business working days** after verification. For completed Cash on Delivery (COD) payouts, please supply your bank account or UPI ID details directly in this chat window so our financial coordinators can manually dispatch your credit.";
                } 
                else if (cleanQuery.contains("place order") || cleanQuery.contains("how to buy") || cleanQuery.contains("purchase product") || cleanQuery.contains("how to order")) {
                    botResponse = "📦 **Step-by-Step Purchase Guide:**\n1. Browse our main catalog grid rows on your dashboard workspace.\n2. Click the **👁 View** button on your targeted masterpiece item.\n3. Modify your required load using the `+` or `-` item volume fields.\n4. Click **⚡ Secure Purchase** to fill your address fields directly, or click **📥 Add to Cart** to layer a combined batch checkout session.";
                }
                else if (cleanQuery.contains("delivery") || cleanQuery.contains("not received") || cleanQuery.contains("where is my order") || cleanQuery.contains("undelivered") || cleanQuery.contains("tracking")) {
                    botResponse = "🚚 **Delivery & Shipment Tracking:**\nAll platform logistical packages are tracked in real-time. Head over to your dashboard top bar, click the **📜 History** panel button, select your transaction record entry node, and press **Track Shipment** to inspect active delivery coordinates.";
                } 
                else if (cleanQuery.contains("balance") || cleanQuery.contains("pending payment") || cleanQuery.contains("remaining payment") || cleanQuery.contains("pay bill") || cleanQuery.contains("outstanding")) {
                    botResponse = "🔔 **Outstanding Balance Settlement:**\nAny leftover or pending Cash on Delivery balance can be settled digitally. Navigate to your dashboard top bar, hit the **Notification Center (🔔)** button, and hop into the **'Remaining Bills Due'** tab layout. There you can clear your invoice rows or make a **Minimum 40% partial payment** directly.";
                }
                else if (cleanQuery.contains("cart") || cleanQuery.contains("basket") || cleanQuery.contains("empty cart") || cleanQuery.contains("add items")) {
                    botResponse = "🛒 **Shopping Cart Operations:**\nTo add any premium handicraft item to your operational batch basket, tap on the product card's **👁 View** panel and select **📥 Add to Cart**. You can access your total active layers anytime by tapping the global **🛒 Cart** icon sitting right on top of your navigation layout row.";
                }
                else if (cleanQuery.contains("stock") || cleanQuery.contains("out of stock") || cleanQuery.contains("quantity") || cleanQuery.contains("inventory")) {
                    botResponse = "📊 **Inventory & Stock Management:**\nOur native weavers and local vendors update stock figures instantly. If a item indicates a red **○ Out of Stock** flag tag on its display badge card, its procurement is currently frozen. You can bookmark the product, and our automation engine will ping you the moment restocking is committed.";
                }
                else if (cleanQuery.contains("payment failed") || cleanQuery.contains("transaction declined") || cleanQuery.contains("gateway error") || cleanQuery.contains("razorpay")) {
                    botResponse = "⚠️ **Payment Gateway Failure Checklist:**\nIf your secure online payment failed but money was deducted:\n1. Do not re-attempt checkouts immediately.\n2. The system checks connection heartbeats and reverts failed handshakes within **24 hours** automatically.\n3. Alternatively, use the **Cash on Delivery (COD)** checkout filter path to process transactions without processing block blocks.";
                }
                else if (cleanQuery.contains("discount") || cleanQuery.contains("coupon") || cleanQuery.contains("offer") || cleanQuery.contains("promo")) {
                    botResponse = "🏷️ **Promotional Campaigns & Wholesale Rates:**\nNukkadDrop operates on a zero-commission framework to protect artisan wages. All wholesale masterpieces are listed at factory-floor baselines from day one! Watch out for special seasonal banner popups during festival times.";
                }
                else if (cleanQuery.contains("account") || cleanQuery.contains("change phone") || cleanQuery.contains("profile") || cleanQuery.contains("change address") || cleanQuery.contains("null")) {
                    botResponse = "👤 **Profile Profile Updates:**\nTo clear up broken strings or update your permanent studio name, contact line, or delivery node coordinates, proceed through checkout on any item or tap your top right **👤 Profile Drawer**. New data submitted in address forms will rewrite your profile collections right away.";
                }
                else if (cleanQuery.contains("feedback") || cleanQuery.contains("review") || cleanQuery.contains("complaint") || cleanQuery.contains("stars")) {
                    botResponse = "✍️ **Sharing Ratings & Feedback:**\nYour validation helps our local weaving communities scale up. To drop a platform review, navigate to your **📜 History** records page, isolate your target completed checkout order row, and tap the **Star Rating Module** to log item reviews straight to our public panels.";
                }
                else if (cleanQuery.contains("hello") || cleanQuery.contains("hi ") || cleanQuery.contains("hey") || cleanQuery.contains("greetings")) {
                    botResponse = "👋 **Greetings from NukkadDrop!**\nHow can I optimize your platform logistics session today? Go ahead and ask me about *placing orders*, tracking *delayed deliveries*, checking *refund windows*, or sorting *pending bills due*!";
                }
                else {
                    // 🚨 ESCALATION CASE TRIGGERED: Open-ended, critical, or complex phrase layout detected
                    botResponse = "⚠️ **Complex Issue Detected — Escalating to Human Coordinator:**\nThis request involves custom parameters that require coordinator oversight. I have packaged your support ticket session details and uploaded the file matrix directly into our active emergency service queue database. A human coordinator will call your store line directly within **2 hours**.";
                    requiresEscalation = true;
                }

                // If complex escalation flags return valid, package data model schemas down to Firestore collections
                if (requiresEscalation) {
                    shopModel.setMsg("[CRITICAL ESCALATION TICKET] User Query: " + query);
                    shopModel.setEmail(welcomePage.userEmail != null ? welcomePage.userEmail : "user@nukkaddrop.com");
                    shocontrollerInstance.adduserrequest(shopModel); 
                    System.out.println("🔥 Critical support request logged to Firestore collections successfully.");
                }

                // Update UI on main application thread safe lane blocks
                final String finalResponse = botResponse;
                Platform.runLater(() -> {
                    getBotMessageLayoutRow(finalResponse);
                    autoScrollToBottom();
                });

            } catch (Exception ex) {
                System.err.println("❌ Support engine pipeline drop intercept: " + ex.getMessage());
            }
        }).start();
    }

    /**
     * Layout Element: Appends a styled customer text bubble row to the grid.
     */
    private void addUserMessage(String message) {
        Label textLabel = new Label(message);
        textLabel.setWrapText(true);
        textLabel.setFont(Font.font("System", FontWeight.MEDIUM, 14));
        textLabel.setTextFill(Color.web("#0F172A"));
        textLabel.setStyle("-fx-background-color: #38BDF8; -fx-padding: 10 14; -fx-background-radius: 12px 12px 0px 12px;");
        textLabel.setMaxWidth(480);

        HBox structuralRow = new HBox(textLabel);
        structuralRow.setAlignment(Pos.CENTER_RIGHT); // Snap client bubble right
        chatBox.getChildren().add(structuralRow);
        autoScrollToBottom();
    }

    /**
     * Layout Element: Appends a styled automated assistant text bubble row to the grid.
     */
    private void addBotMessage(String message) {
        getBotMessageLayoutRow(message);
    }

    private void getBotMessageLayoutRow(String message) {
        Label textLabel = new Label(message);
        textLabel.setWrapText(true);
        textLabel.setFont(Font.font("System", 14));
        textLabel.setTextFill(Color.web("#E2E8F0"));
        textLabel.setStyle("-fx-background-color: #334155; -fx-padding: 12 16; -fx-background-radius: 12px 12px 12px 0px; -fx-line-spacing: 3;");
        textLabel.setMaxWidth(520);

        HBox structuralRow = new HBox(textLabel);
        structuralRow.setAlignment(Pos.CENTER_LEFT); // Snap support bubble left
        chatBox.getChildren().add(structuralRow);
    }

    /**
     * Quick-Action FAQ Button Blocks mapped to the natural matching keywords.
     */
    private void addSuggestedQuickActions() {
        HBox shortcutTrayRow = new HBox(8);
        shortcutTrayRow.setAlignment(Pos.CENTER_LEFT);
        shortcutTrayRow.setPadding(new Insets(5, 0, 5, 0));

        Button opt1 = new Button("Delayed Delivery 🚚");
        Button opt2 = new Button("Refund Status 💳");
        Button opt3 = new Button("Unpaid Bills Ledger 🔔");

        String btnStyle = "-fx-background-color: #1E293B; -fx-text-fill: #94A3B8; -fx-border-color: #475569; -fx-border-width: 1px; -fx-border-radius: 20px; -fx-background-radius: 20px; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 6 12; -fx-cursor: hand;";
        opt1.setStyle(btnStyle);
        opt2.setStyle(btnStyle);
        opt3.setStyle(btnStyle);

        // Map button clicks directly to input processor engine
        opt1.setOnAction(e -> simulateQuickActionClick("Where is my delivery?"));
        opt2.setOnAction(e -> simulateQuickActionClick("Request a refund update"));
        opt3.setOnAction(e -> simulateQuickActionClick("How to settle my remaining pending balance?"));

        shortcutTrayRow.getChildren().addAll(opt1, opt2, opt3);
        chatBox.getChildren().add(shortcutTrayRow);
    }

    private void simulateQuickActionClick(String simulationText) {
        TextField tempField = new TextField(simulationText);
        processIncomingUserText(tempField);
    }

    private void autoScrollToBottom() {
        Platform.runLater(() -> scrollPane.setVvalue(1.0));
    }

    public static void show(Stage stage) {
        helpsupport helpPage = new helpsupport();
        try {
            helpPage.start(stage);
        } catch (Exception ex) {
            System.err.println("❌ Help Window Viewport failure: " + ex.getMessage());
        }
    }
}