package com.prabhat.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class paymentpage {

    private String businessNameValue = "";

    public Parent createPaymentScene(Stage stage, Runnable onPay, Runnable onBack) {
        BorderPane root = new BorderPane();
        root.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #171E2F 0%, #23293A 120%);" +
            "-fx-font-family: 'Segoe UI', 'Arial', sans-serif;"
        );

        // Top Bar
        HBox navBar = new HBox();
        navBar.setPadding(new Insets(28));
        navBar.setAlignment(Pos.CENTER_LEFT);
        navBar.setStyle("-fx-background-color: transparent;");
        Text navTitle = new Text("💳 NukkadDrop – Payment");
        navTitle.setFill(Color.web("#FFFFFF"));
        navTitle.setFont(Font.font("Segoe UI Semibold", 30));
        navBar.getChildren().add(navTitle);
        root.setTop(navBar);

        // Billing Section
        VBox billingSection = new VBox(14);
        billingSection.setPadding(new Insets(28));
        billingSection.setAlignment(Pos.TOP_LEFT);
        billingSection.setPrefWidth(446);
        billingSection.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #22293a 85%, #181c27 110%);" +
            "-fx-background-radius: 22;" +
            "-fx-effect: dropshadow(gaussian,rgba(0,0,0,0.30),24,0,0,6);" +
            "-fx-border-color: #323A50;" +
            "-fx-border-radius: 22;"
        );

        Label billingTitle = sectionTitle("Billing Details");

        TextField businessName = prettyTextField("Business Name");
        TextField email = prettyTextField("Email");
        TextField contact = prettyTextField("Contact");
        TextField gst = prettyTextField("GSTIN (Optional)");
        TextArea address = prettyTextArea("Full Address", 2);

        billingSection.getChildren().addAll(
            billingTitle,
            prettyLabel("Business Name:"), businessName,
            prettyLabel("Email:"), email,
            prettyLabel("Contact:"), contact,
            prettyLabel("GSTIN:"), gst,
            prettyLabel("Address:"), address
        );

        // Payment Section
        VBox paymentSection = new VBox(14);
        paymentSection.setPadding(new Insets(28));
        paymentSection.setAlignment(Pos.TOP_LEFT);
        paymentSection.setPrefWidth(446);
        paymentSection.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #21223B 90%, #181C27 112%);" +
            "-fx-background-radius: 22;" +
            "-fx-effect: dropshadow(gaussian,rgba(0,0,0,0.26),18,0,0,2);" +
            "-fx-border-color: #323A50; -fx-border-radius: 22;"
        );

        Label paymentTitle = sectionTitle("Select Payment Method");
        ToggleGroup paymentGroup = new ToggleGroup();
        RadioButton upi = prettyRadio("UPI", paymentGroup);
        RadioButton card = prettyRadio("Credit/Debit Card", paymentGroup);
        RadioButton netBanking = prettyRadio("Net Banking", paymentGroup);
        RadioButton wallet = prettyRadio("Wallet", paymentGroup);

        paymentSection.getChildren().addAll(paymentTitle, upi, card, netBanking, wallet);

        HBox topBox = new HBox(56, billingSection, paymentSection);
        topBox.setPadding(new Insets(40, 34, 24, 34));
        topBox.setAlignment(Pos.TOP_CENTER);

        // Invoice Section
        VBox invoiceBox = new VBox(13);
        invoiceBox.setPadding(new Insets(32));
        invoiceBox.setAlignment(Pos.CENTER_LEFT);
        invoiceBox.setMaxWidth(936);
        invoiceBox.setStyle(
            "-fx-background-color: linear-gradient(to right, #222843 70%, #24273a 120%);" +
            "-fx-background-radius: 22;" +
            "-fx-effect: dropshadow(gaussian,rgba(0,0,0,0.22),19,0,0,2);" +
            "-fx-border-color: #2E3546; -fx-border-radius: 22;"
        );
        Label invoiceTitle = sectionTitle("Invoice Summary");
        Label plan = invoiceLabel("Plan: Premium Business Access");
        Label valid = invoiceLabel("Validity: 12 Months");
        Label base = invoiceLabel("Base Price: ₹1000");
        Label gstLabel = invoiceLabel("GST (18%): ₹180");
        Label total = invoiceLabel("Total Payable: ₹1180");
        total.setFont(Font.font("Segoe UI Bold", 18));
        total.setTextFill(Color.web("#FACC15"));
        invoiceBox.getChildren().addAll(invoiceTitle, plan, valid, base, gstLabel, total);

        // Buttons
        HBox buttons = new HBox(19);
        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(29, 0, 29, 0));

        Button back = prettyButton("⬅ Back", "#23293A", "#FFFFFF", "#313866", true);
        back.setOnAction(e -> onBack.run());

        Button pay = prettyButton("Proceed to Pay", "#7329F7", "#fff", "#371277", false);
        pay.setPrefWidth(190);
        pay.setStyle(pay.getStyle() + "-fx-font-size: 16; -fx-font-weight: bold;");
        pay.setOnAction(e -> {
            businessNameValue = businessName.getText().trim();
            onPay.run();
            showSuccessPopup(businessNameValue, stage);
        });

        buttons.getChildren().addAll(back, pay);

        VBox content = new VBox(40, topBox, invoiceBox, buttons);
        content.setAlignment(Pos.TOP_CENTER);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: transparent;" +
            "-fx-control-inner-background: transparent;" +
            "-fx-padding: 0;" +
            "-fx-background-insets: 0;" +
            "-fx-vbar-policy: always;" +
            "-fx-focus-color: transparent;"
        );
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        root.setCenter(scrollPane);
        return root;
    }

    private static Label sectionTitle(String str) {
        Label l = new Label(str);
        l.setFont(Font.font("Segoe UI Semibold", 22));
        l.setTextFill(Color.web("#FFFFFF"));
        l.setPadding(new Insets(2, 0, 10, 0));
        return l;
    }

    private static Label prettyLabel(String txt) {
        Label l = new Label(txt);
        l.setFont(Font.font("Segoe UI", 14));
        l.setTextFill(Color.web("#BAC2DE"));
        l.setPadding(new Insets(3, 0, 0, 2));
        return l;
    }

    private static Label invoiceLabel(String t) {
        Label l = new Label(t);
        l.setFont(Font.font("Segoe UI", 15));
        l.setTextFill(Color.web("#F1F5FF"));
        return l;
    }

    private static TextField prettyTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
            "-fx-background-color: #1a1c27;" +
            "-fx-background-radius: 9;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #393d56;" +
            "-fx-border-width: 1.5;" +
            "-fx-font-size: 15;" +
            "-fx-text-fill: #F9FAFB;" +
            "-fx-prompt-text-fill: #838AA0;" +
            "-fx-focus-color: #8448F7;"
        );
        tf.setPadding(new Insets(12, 10, 12, 15));
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV)
                tf.setStyle(tf.getStyle() + "-fx-border-color: #8448F7; -fx-box-shadow: 0 0 9px #6200EE66;");
            else
                tf.setStyle(
                    "-fx-background-color: #1a1c27;" +
                    "-fx-background-radius: 9;" +
                    "-fx-border-radius: 9;" +
                    "-fx-border-color: #393d56;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-font-size: 15;" +
                    "-fx-text-fill: #F9FAFB;" +
                    "-fx-prompt-text-fill: #838AA0;" +
                    "-fx-focus-color: #8448F7;"
                );
        });
        return tf;
    }

    private static TextArea prettyTextArea(String prompt, int rows) {
        TextArea ta = new TextArea();
        ta.setPromptText(prompt);
        ta.setPrefRowCount(rows);
        ta.setStyle(
            "-fx-background-color: #161922;" +
            "-fx-background-radius: 9;" +
            "-fx-border-radius: 9;" +
            "-fx-border-color: #393d56;" +
            "-fx-border-width: 1.5;" +
            "-fx-font-size: 15;" +
            "-fx-text-fill: #F6F6F8;" +
            "-fx-prompt-text-fill: #838AA0;"
        );
        ta.setPadding(new Insets(10, 10, 10, 15));
        ta.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV)
                ta.setStyle(ta.getStyle() + "-fx-border-color: #8448F7; -fx-box-shadow: 0 0 7px #8448F770;");
            else
                ta.setStyle(
                    "-fx-background-color: #161922;" +
                    "-fx-background-radius: 9;" +
                    "-fx-border-radius: 9;" +
                    "-fx-border-color: #393d56;" +
                    "-fx-border-width: 1.5;" +
                    "-fx-font-size: 15;" +
                    "-fx-text-fill: #F6F6F8;" +
                    "-fx-prompt-text-fill: #838AA0;"
                );
        });
        return ta;
    }

    private static RadioButton prettyRadio(String text, ToggleGroup group) {
        RadioButton rb = new RadioButton(text);
        rb.setFont(Font.font("Segoe UI", 15));
        rb.setToggleGroup(group);
        rb.setTextFill(Color.web("#FAFAFA"));
        rb.setPadding(new Insets(10, 0, 10, 10));
        rb.setStyle(
            "-fx-background-color: #181E31;" +
            "-fx-background-radius: 9;" +
            "-fx-border-color: #373a4c;" +
            "-fx-border-radius: 9;" +
            "-fx-border-width: 1.7;" +
            "-fx-font-size: 15;" +
            "-fx-focus-color: #8448F7;" +
            "-fx-cursor: hand;"
        );
        rb.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> rb.setStyle(
            rb.getStyle() +
            "-fx-border-color: #8448F7;" +
            "-fx-background-color: #221B36;" +
            "-fx-effect: dropshadow(gaussian,rgba(120,72,247,0.11),6,0,0,2);"
        ));
        rb.addEventHandler(MouseEvent.MOUSE_EXITED, e -> rb.setStyle(
            "-fx-background-color: #181E31;" +
            "-fx-background-radius: 9;" +
            "-fx-border-radius: 9;" +
            "-fx-font-size: 15;" +
            "-fx-border-width: 1.7;" +
            "-fx-focus-color: #8448F7;" +
            "-fx-border-color: #373a4c;" +
            "-fx-cursor: hand;"
        ));
        return rb;
    }

    private static Button prettyButton(String text, String bgColor, String fgColor, String hoverColor, boolean borderOnly) {
        Button btn = new Button(text);
        String border = borderOnly
            ? "-fx-border-color: #6C2BCB; -fx-border-radius: 8; -fx-border-width: 2;" : "";
        btn.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-background-radius: 10;" +
            border +
            "-fx-text-fill: " + fgColor + ";" +
            "-fx-font-size: 15;" +
            "-fx-font-family:'Segoe UI Semibold';" +
            "-fx-padding: 12 30;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: " + hoverColor + ";" +
            "-fx-text-fill: #FFD600;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 15;" +
            "-fx-font-family:'Segoe UI Semibold';" +
            (borderOnly ? "-fx-border-color: #FACC15; -fx-border-radius: 8; -fx-border-width: 2;" : "") +
            "-fx-padding: 12 30;" +
            "-fx-box-shadow: 0 7px 18px #8448F733;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: " + bgColor + ";" +
            "-fx-background-radius: 10;" +
            border +
            "-fx-text-fill: " + fgColor + ";" +
            "-fx-font-size: 15;" +
            "-fx-font-family:'Segoe UI Semibold';" +
            "-fx-padding: 12 30;"
        ));
        return btn;
    }

    private void showSuccessPopup(String ownerName, Stage stage) {
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Payment Successful");
        dialog.getDialogPane().setStyle(
            "-fx-background-color: linear-gradient(to bottom,#14231D 70%,#21223a 110%);" +
            "-fx-border-radius: 20;" +
            "-fx-background-radius: 20;"
        );
        dialog.setHeaderText(null);

        VBox content = new VBox(17);
        content.setPadding(new Insets(38));
        content.setAlignment(Pos.CENTER);

        Label success = new Label("✅ Payment Successful");
        success.setFont(Font.font("Segoe UI Bold", 26));
        success.setTextFill(Color.web("#FFD600"));

        Label thankYou = new Label("Thank you, " + (ownerName.isEmpty() ? "Business Owner" : ownerName));
        thankYou.setFont(Font.font("Segoe UI", 18));
        thankYou.setTextFill(Color.web("#e7e7eb"));

        Label msg = new Label("Your subscription has been activated.");
        msg.setFont(Font.font("Segoe UI", 15));
        msg.setTextFill(Color.web("#BAC2DE"));
        Label txn = new Label("Transaction ID: #TXN123456");
        txn.setFont(Font.font("Segoe UI", 14));
        txn.setTextFill(Color.web("#A1A6B8"));

        VBox acts = new VBox(
            prettyLabel("What next?"),
            prettyLabel("• Access all premium features"),
            prettyLabel("• Track business analytics"),
            prettyLabel("• Renew or upgrade anytime")
        );
        acts.setSpacing(1);
        acts.setPadding(new Insets(12, 0, 6, 8));

        Button help = prettyButton("Need Help?", "#172847", "#FFD600", "#6533A7", false);
        help.setOnAction(e ->
            new Alert(Alert.AlertType.INFORMATION, "Contact support@nukkaddrop.com", ButtonType.OK).showAndWait()
        );
        Button goDash = prettyButton("Go to Dashboard", "#6139B6", "#FFD600", "#22203A", false);
        goDash.setOnAction(e -> {
            dialog.close();
            homePage_bo home = new homePage_bo();
            Scene homeScene = new Scene(home.createHomePage(stage), 1550, 800);
            stage.setScene(homeScene);
        });

        content.getChildren().addAll(success, thankYou, msg, txn, acts, help, goDash);
        dialog.getDialogPane().setContent(content);
        dialog.getDialogPane().getButtonTypes().add(ButtonType.CLOSE);
        dialog.showAndWait();
    }

    // --- Unimplemented methods (do not use)
    public Parent createScene(Object object, Object runnable) {
        throw new UnsupportedOperationException("Unimplemented method 'createScene'");
    }
    public Parent createScene(Object object, Runnable runnable) {
        throw new UnsupportedOperationException("Unimplemented method 'createScene'");
    }
}
