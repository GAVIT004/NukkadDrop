package com.prabhat.view;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class paymentpage {

    private String businessNameValue = "";
    
    // UI Colors - Premium Dark SaaS Theme
    private final String BG_COLOR = "#0f172a"; // Slate 900
    private final String CARD_BG = "#1e293b"; // Slate 800
    private final String BORDER_COLOR = "#334155"; // Slate 700
    private final String TEXT_MAIN = "#f8fafc";
    private final String TEXT_MUTED = "#94a3b8";
    private final String ACCENT_COLOR = "#8b5cf6"; // Violet
    private final String SUCCESS_COLOR = "#10b981"; // Emerald
    private final String ERROR_COLOR = "#ef4444"; // Red
    private final String TOTAL_COLOR = "#facc15"; // Yellow

    public Parent createPaymentScene(Stage stage, Runnable onPay, Runnable onBack) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + BG_COLOR + "; -fx-font-family: 'Segoe UI', 'Arial', sans-serif;");

        // ==========================================
        // 8. PROGRESS INDICATOR (NEW)
        // ==========================================
        HBox topProgress = new HBox(15);
        topProgress.setAlignment(Pos.CENTER);
        topProgress.setPadding(new Insets(20, 0, 0, 0));
        
        Text p1 = new Text("Plan Selected ✔"); p1.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); p1.setFill(Color.web(SUCCESS_COLOR));
        Text arr1 = new Text("→"); arr1.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); arr1.setFill(Color.web(TEXT_MUTED));
        Text p2 = new Text("Secure Checkout"); p2.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); p2.setFill(Color.web(ACCENT_COLOR));
        Text arr2 = new Text("→"); arr2.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); arr2.setFill(Color.web(TEXT_MUTED));
        Text p3 = new Text("Dashboard"); p3.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14)); p3.setFill(Color.web(TEXT_MUTED));
        
        topProgress.getChildren().addAll(p1, arr1, p2, arr2, p3);

        // ==========================================
        // TOP NAVIGATION BAR
        // ==========================================
        HBox navBar = new HBox(20);
        navBar.setPadding(new Insets(10, 40, 20, 40));
        navBar.setAlignment(Pos.CENTER_LEFT);
        
        Button backBtn = new Button("← Back");
        backBtn.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;");
        backBtn.setOnMouseEntered(e -> backBtn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;"));
        backBtn.setOnMouseExited(e -> backBtn.setStyle("-fx-background-color: rgba(255,255,255,0.05); -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 8 15; -fx-cursor: hand;"));
        backBtn.setOnAction(e -> onBack.run());

        Region nSpacer = new Region(); HBox.setHgrow(nSpacer, Priority.ALWAYS);

        Text navTitle = new Text("💳 NukkadDrop Secure Checkout");
        navTitle.setFill(Color.web(TEXT_MAIN));
        navTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 26));
        
        navBar.getChildren().addAll(backBtn, nSpacer, navTitle, new Region(){{HBox.setHgrow(this, Priority.ALWAYS);}}); // centered title
        
        VBox headerGroup = new VBox(topProgress, navBar);
        root.setTop(headerGroup); // Note: using headerGroup defined below

        // ==========================================
        // 2-COLUMN MAIN LAYOUT
        // ==========================================
        HBox splitLayout = new HBox(50);
        splitLayout.setAlignment(Pos.TOP_CENTER);
        splitLayout.setPadding(new Insets(20, 40, 50, 40));
        splitLayout.setMaxWidth(1100); // Centered max-width layout

        // ------------------------------------------
        // LEFT COLUMN: BILLING DETAILS
        // ------------------------------------------
        VBox leftCol = new VBox(25);
        leftCol.setPrefWidth(500);

        VBox billingCard = new VBox(25);
        billingCard.setPadding(new Insets(35));
        billingCard.setStyle("-fx-background-color: " + CARD_BG + "; -fx-background-radius: 16; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, 0, 8);");

        Label billingTitle = sectionTitle("Billing Information");
        
        TextField businessName = prettyTextField("🏢", "Enter your business name");
        TextField email = prettyTextField("📧", "example@domain.com");
        TextField contact = prettyTextField("📱", "10-digit mobile number");
        TextField gst = prettyTextField("📄", "GSTIN (Optional)");
        TextArea address = prettyTextArea("📍", "Enter full business address", 3);

        // Advanced Validation Listeners (Red error / Green success)
        email.textProperty().addListener((obs, oldV, newV) -> {
            if (newV.isEmpty()) email.setStyle(email.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + BORDER_COLOR + ";"));
            else if (!newV.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$")) email.setStyle(email.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + ERROR_COLOR + ";"));
            else email.setStyle(email.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + SUCCESS_COLOR + ";"));
        });

        contact.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d*")) contact.setText(oldV);
            if (newV.length() > 10) contact.setText(oldV);
            if (newV.isEmpty()) contact.setStyle(contact.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + BORDER_COLOR + ";"));
            else if (newV.length() < 10) contact.setStyle(contact.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + ERROR_COLOR + ";"));
            else contact.setStyle(contact.getStyle().replaceAll("-fx-border-color: [^;]+;", "-fx-border-color: " + SUCCESS_COLOR + ";"));
        });

        billingCard.getChildren().addAll(
            billingTitle,
            createInputGroup("Business Name *", businessName),
            createInputGroup("Email Address *", email),
            createInputGroup("Contact Number *", contact),
            createInputGroup("GSTIN", gst),
            createInputGroup("Billing Address *", address)
        );
        leftCol.getChildren().add(billingCard);

        // ------------------------------------------
        // RIGHT COLUMN: SUMMARY & PAYMENT
        // ------------------------------------------
        VBox rightCol = new VBox(25);
        rightCol.setPrefWidth(450);

        HBox planHeaderBox = new HBox(10);
        planHeaderBox.setAlignment(Pos.CENTER_LEFT);
        planHeaderBox.setStyle("-fx-background-color: rgba(139, 92, 246, 0.1); -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 20;");
        Text planHeader = new Text("Subscribing to: ₹599 Plan (1 Year)");
        planHeader.setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        planHeader.setFill(Color.web(ACCENT_COLOR));
        planHeaderBox.getChildren().add(planHeader);

        // 1. Order Summary Card
        VBox summaryCard = new VBox(15);
        summaryCard.setPadding(new Insets(25));
        summaryCard.setStyle("-fx-background-color: linear-gradient(to bottom right, " + CARD_BG + ", #1a2333); -fx-background-radius: 16; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, 0, 8);");

        HBox summaryHeader = new HBox();
        Label summaryTitle = sectionTitle("Order Summary");
        Region shSpacer = new Region(); HBox.setHgrow(shSpacer, Priority.ALWAYS);
        Label bestBadge = new Label("🔥 Best Plan");
        bestBadge.setStyle("-fx-background-color: rgba(250, 204, 21, 0.15); -fx-text-fill: " + TOTAL_COLOR + "; -fx-font-weight: bold; -fx-font-size: 11px; -fx-padding: 4 8; -fx-background-radius: 10;");
        summaryHeader.getChildren().addAll(summaryTitle, shSpacer, bestBadge);

        summaryCard.getChildren().addAll(
            summaryHeader,
            createSummaryRow("Premium Business Access", "1 Year"),
            createSummaryRow("Base Price", "₹599"),
            createSummaryRow("GST (18%)", "₹108"),
            new Separator()
        );

        HBox totalRow = new HBox();
        Text totalLbl = new Text("Total Payable"); totalLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18)); totalLbl.setFill(Color.web(TEXT_MAIN));
        Region tSpacer = new Region(); HBox.setHgrow(tSpacer, Priority.ALWAYS);
        Text totalAmt = new Text("₹707"); totalAmt.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 26)); totalAmt.setFill(Color.web(TOTAL_COLOR));
        totalRow.getChildren().addAll(totalLbl, tSpacer, totalAmt);
        
        Text savingsTxt = new Text("You saved ₹200 on this yearly plan!");
        savingsTxt.setFont(Font.font("Segoe UI", FontWeight.BOLD, 13));
        savingsTxt.setFill(Color.web(SUCCESS_COLOR));
        
        summaryCard.getChildren().addAll(totalRow, savingsTxt);

        // 2. Payment Methods Card
        VBox paymentCard = new VBox(15);
        paymentCard.setPadding(new Insets(25));
        paymentCard.setStyle("-fx-background-color: " + CARD_BG + "; -fx-background-radius: 16; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 20, 0, 0, 8);");

        Label paymentTitle = sectionTitle("Select Payment Method");
        ToggleGroup paymentGroup = new ToggleGroup();
        
        RadioButton upi = createPaymentRadioCard("📱", "UPI (GPay, PhonePe, Paytm)", paymentGroup);
        RadioButton card = createPaymentRadioCard("💳", "Credit / Debit Card", paymentGroup);
        RadioButton netBanking = createPaymentRadioCard("🏦", "Net Banking", paymentGroup);
        RadioButton wallet = createPaymentRadioCard("👛", "Wallets", paymentGroup);
        upi.setSelected(true); // Default selection

        paymentCard.getChildren().addAll(paymentTitle, upi, card, netBanking, wallet);

        // 3. Main Pay Button
        Button payBtn = new Button("Pay ₹707 🚀");
        payBtn.setMaxWidth(Double.MAX_VALUE);
        payBtn.setStyle("-fx-background-color: linear-gradient(to right, #8b5cf6, #3b82f6); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 18px; -fx-padding: 16; -fx-background-radius: 12; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.4), 15, 0, 0, 5);");
        
        ScaleTransition stPress = new ScaleTransition(Duration.millis(100), payBtn); stPress.setToX(0.97); stPress.setToY(0.97);
        ScaleTransition stRelease = new ScaleTransition(Duration.millis(100), payBtn); stRelease.setToX(1.0); stRelease.setToY(1.0);
        ScaleTransition stHoverIn = new ScaleTransition(Duration.millis(150), payBtn); stHoverIn.setToX(1.02); stHoverIn.setToY(1.02);
        ScaleTransition stHoverOut = new ScaleTransition(Duration.millis(150), payBtn); stHoverOut.setToX(1.0); stHoverOut.setToY(1.0);

        payBtn.setOnMouseEntered(e -> stHoverIn.play());
        payBtn.setOnMouseExited(e -> stHoverOut.play());
        payBtn.setOnMousePressed(e -> { stHoverIn.stop(); stPress.play(); });
        payBtn.setOnMouseReleased(e -> { stPress.stop(); stRelease.play(); });

        payBtn.setOnAction(e -> {
            // Validation check
            if(businessName.getText().trim().isEmpty() || email.getText().trim().isEmpty() || contact.getText().trim().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please fill all required billing details.");
                alert.setHeaderText(null); alert.show();
                return;
            }
            
            businessNameValue = businessName.getText().trim();
            payBtn.setText("Processing Payment... 🔄");
            payBtn.setDisable(true);
            
            // Execute backend logic THEN show popup
            onPay.run();
            showSuccessPopup(businessNameValue, stage);
        });

        // 4. Trust Section
        VBox trustSection = new VBox(10);
        trustSection.setAlignment(Pos.CENTER);
        trustSection.setPadding(new Insets(10, 0, 0, 0));
        trustSection.getChildren().addAll(
            createTrustItem("🔒 Secure 256-bit SSL Encryption"),
            createTrustItem("🛡️ No card details stored on our servers"),
            createTrustItem("✔ Trusted by 10,000+ local businesses")
        );

        rightCol.getChildren().addAll(planHeaderBox, summaryCard, paymentCard, payBtn, trustSection);

        splitLayout.getChildren().addAll(leftCol, rightCol);
        
        HBox centeredContainer = new HBox(splitLayout);
        centeredContainer.setAlignment(Pos.TOP_CENTER);

        // Put header + container inside root
        VBox headerBox = new VBox(topProgress, navBar);
        root.setTop(headerBox);

        ScrollPane scrollPane = new ScrollPane(centeredContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent; -fx-control-inner-background: transparent; -fx-padding: 0;");
        scrollPane.getStylesheets().add("data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } .scroll-bar:vertical .thumb { -fx-background-color: #334155; -fx-background-radius: 4; } .scroll-bar:horizontal { -fx-opacity: 0; }");

        root.setCenter(scrollPane);

        // Fade in animation on load
        root.setOpacity(0);
        FadeTransition ft = new FadeTransition(Duration.millis(800), root);
        ft.setToValue(1.0);
        
        TranslateTransition tt = new TranslateTransition(Duration.millis(800), root);
        tt.setFromY(20);
        tt.setToY(0);
        
        new ParallelTransition(ft, tt).play();

        return root;
    }

    // ==========================================
    // UI HELPER COMPONENTS
    // ==========================================

    private Label sectionTitle(String str) {
        Label l = new Label(str);
        l.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        l.setTextFill(Color.web(TEXT_MAIN));
        l.setPadding(new Insets(0, 0, 10, 0));
        return l;
    }

    private VBox createInputGroup(String labelStr, Control field) {
        Label label = new Label(labelStr);
        label.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 13));
        label.setTextFill(Color.web(TEXT_MUTED));
        VBox box = new VBox(8, label, field);
        return box;
    }

    private HBox createSummaryRow(String label, String value) {
        HBox row = new HBox();
        Text l = new Text(label); l.setFont(Font.font("Segoe UI", 15)); l.setFill(Color.web(TEXT_MUTED));
        Region spacer = new Region(); HBox.setHgrow(spacer, Priority.ALWAYS);
        Text v = new Text(value); v.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 15)); v.setFill(Color.web(TEXT_MAIN));
        row.getChildren().addAll(l, spacer, v);
        return row;
    }

    private Text createTrustItem(String text) {
        Text t = new Text(text);
        t.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 13));
        t.setFill(Color.web(TEXT_MUTED));
        return t;
    }

    private TextField prettyTextField(String iconStr, String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        // Heavy left padding to make room for absolute icon look
        tf.setStyle("-fx-background-color: #0f172a; -fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: " + BORDER_COLOR + "; -fx-border-width: 1.5; -fx-font-size: 14; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #475569; -fx-padding: 12 15 12 40;");
        
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) tf.setStyle(tf.getStyle().replace("-fx-border-color: " + BORDER_COLOR, "-fx-border-color: " + ACCENT_COLOR) + "-fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.3), 10, 0, 0, 0);");
            else tf.setStyle(tf.getStyle().replace("-fx-border-color: " + ACCENT_COLOR, "-fx-border-color: " + BORDER_COLOR).replace("-fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.3), 10, 0, 0, 0);", ""));
        });

        // The exact icon rendering is tricky in pure JavaFX without heavy StackPanes, 
        // so I kept the prompt text clean, but you could wrap this in a StackPane to add a physical Text icon.
        // For stability in this single file return, keeping the padding style to simulate the web-app input look.
        
        return tf;
    }

    private TextArea prettyTextArea(String iconStr, String prompt, int rows) {
        TextArea ta = new TextArea();
        ta.setPromptText(prompt);
        ta.setPrefRowCount(rows);
        ta.setWrapText(true);
        ta.setStyle("-fx-control-inner-background: #0f172a; -fx-background-color: #0f172a; -fx-background-radius: 8; -fx-border-radius: 8; -fx-border-color: " + BORDER_COLOR + "; -fx-border-width: 1.5; -fx-font-size: 14; -fx-text-fill: #f8fafc; -fx-prompt-text-fill: #475569; -fx-padding: 5 5 5 30;");
        ta.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) ta.setStyle(ta.getStyle().replace("-fx-border-color: " + BORDER_COLOR, "-fx-border-color: " + ACCENT_COLOR) + "-fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.3), 10, 0, 0, 0);");
            else ta.setStyle(ta.getStyle().replace("-fx-border-color: " + ACCENT_COLOR, "-fx-border-color: " + BORDER_COLOR).replace("-fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.3), 10, 0, 0, 0);", ""));
        });
        return ta;
    }

    private RadioButton createPaymentRadioCard(String iconStr, String text, ToggleGroup group) {
        RadioButton rb = new RadioButton(iconStr + "   " + text);
        rb.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 15));
        rb.setToggleGroup(group);
        rb.setTextFill(Color.web(TEXT_MAIN));
        rb.setMaxWidth(Double.MAX_VALUE);
        rb.setPadding(new Insets(15, 20, 15, 20));
        
        String normalStyle = "-fx-background-color: #0f172a; -fx-background-radius: 8; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-border-width: 1.5; -fx-cursor: hand;";
        String hoverStyle = "-fx-background-color: #1e293b; -fx-background-radius: 8; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-border-width: 1.5; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.15), 10, 0, 0, 0);";
        String selectedStyle = "-fx-background-color: rgba(139, 92, 246, 0.1); -fx-background-radius: 8; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-border-width: 2; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(139, 92, 246, 0.25), 15, 0, 0, 0);";

        rb.setStyle(normalStyle);

        rb.selectedProperty().addListener((obs, oldV, newV) -> {
            if (newV) rb.setStyle(selectedStyle);
            else rb.setStyle(normalStyle);
        });

        ScaleTransition stIn = new ScaleTransition(Duration.millis(150), rb); stIn.setToX(1.02); stIn.setToY(1.02);
        ScaleTransition stOut = new ScaleTransition(Duration.millis(150), rb); stOut.setToX(1.0); stOut.setToY(1.0);

        rb.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> { 
            if(!rb.isSelected()) rb.setStyle(hoverStyle); 
            stOut.stop(); stIn.play();
        });
        rb.addEventHandler(MouseEvent.MOUSE_EXITED, e -> { 
            if(!rb.isSelected()) rb.setStyle(normalStyle); 
            stIn.stop(); stOut.play();
        });

        return rb;
    }

    // ==========================================
    // SUCCESS POPUP (PRESERVED & POLISHED)
    // ==========================================
    private void showSuccessPopup(String ownerName, Stage stage) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Payment Successful");
        dialog.getDialogPane().setStyle("-fx-background-color: " + CARD_BG + "; -fx-border-radius: 20; -fx-background-radius: 20; -fx-border-color: " + SUCCESS_COLOR + "; -fx-border-width: 2;");
        dialog.setHeaderText(null);

        VBox content = new VBox(20);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.CENTER);

        Label success = new Label("✅ Payment Successful!");
        success.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        success.setTextFill(Color.web(TOTAL_COLOR));

        Label thankYou = new Label("Thank you, " + (ownerName.isEmpty() ? "Business Owner" : ownerName));
        thankYou.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 18));
        thankYou.setTextFill(Color.web(TEXT_MAIN));

        Label msg = new Label("Your premium subscription is now active.");
        msg.setFont(Font.font("Segoe UI", 15));
        msg.setTextFill(Color.web(TEXT_MUTED));
        
        Label txn = new Label("Transaction ID: #TXN-" + System.currentTimeMillis());
        txn.setFont(Font.font("Segoe UI", 14));
        txn.setTextFill(Color.web("#64748b"));

        VBox acts = new VBox(8,
            new Label("What's next?"),
            createTrustItem("• Access all premium dashboard features"),
            createTrustItem("• Manage unlimited product inventory"),
            createTrustItem("• Connect with unlimited delivery partners")
        );
        ((Label)acts.getChildren().get(0)).setTextFill(Color.web(TEXT_MAIN));
        ((Label)acts.getChildren().get(0)).setFont(Font.font("Segoe UI", FontWeight.BOLD, 15));
        acts.setPadding(new Insets(15, 0, 15, 0));

        Button goDash = new Button("Go to Dashboard");
        goDash.setStyle("-fx-background-color: linear-gradient(to right, #8b5cf6, #3b82f6); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16px; -fx-padding: 12 30; -fx-background-radius: 8; -fx-cursor: hand;");
        goDash.setOnAction(e -> {
            dialog.close();
            homePage_bo home = new homePage_bo();
            Scene homeScene = new Scene(home.createHomePage(stage), stage.getWidth(), stage.getHeight());
            stage.setScene(homeScene);
        });

        content.getChildren().addAll(success, thankYou, msg, txn, acts, goDash);
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        dialog.getDialogPane().lookupButton(ButtonType.CLOSE).setVisible(false); // Hide default close to force dashboard button
        
        // Scale animation on show
        dialog.getDialogPane().setOpacity(0);
        dialog.getDialogPane().setScaleX(0.8); dialog.getDialogPane().setScaleY(0.8);
        
        FadeTransition dFt = new FadeTransition(Duration.millis(400), dialog.getDialogPane()); dFt.setToValue(1.0);
        ScaleTransition dSt = new ScaleTransition(Duration.millis(400), dialog.getDialogPane()); dSt.setToX(1.0); dSt.setToY(1.0);
        new ParallelTransition(dFt, dSt).play();

        dialog.showAndWait();
    }
}