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
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BusinessInfoPage_bo {

    // Colors from Design System
    private final String ACCENT_COLOR = "#0072ff";
    private final String TEXT_DARK = "#0f172a";
    private final String TEXT_MUTED = "#64748b";
    private final String CARD_BG = "-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);";

    private void navigate(Stage stage, Parent root) {
        if (stage != null) {
            stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
        }
    }

    public Parent createScene(Stage stage) {
        // --- ROOT SPLIT LAYOUT ---
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #f8fafc;");

        // ==========================================
        // 1. LEFT SIDEBAR (Settings Menu)
        // ==========================================
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setPadding(new Insets(20, 15, 20, 15));
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 15, 0, 2, 0);");

        Text brandLogo = new Text("NukkadDrop.");
        brandLogo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        brandLogo.setFill(Color.web(ACCENT_COLOR));
        VBox.setMargin(brandLogo, new Insets(0, 0, 30, 10));

        Button profileBtn = createSidebarButton("👤", "Profile", false);
        Button businessBtn = createSidebarButton("🏢", "Business Info", true); // ACTIVE
        Button billingBtn = createSidebarButton("💳", "Billing & Plans", false);
        Button securityBtn = createSidebarButton("🔒", "Security", false);
        Button notifMenuBtn = createSidebarButton("🔔", "Notifications", false);
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        Button backDashboardBtn = createSidebarButton("←", "Back to Dashboard", false);
        
        // Navigation Handlers
        // Inside BusinessInfoPage_bo.java -> createScene method

// Navigation Handlers
profileBtn.setOnAction(e -> navigate(stage, new ProfilePage_bo().createScene(stage)));

businessBtn.setOnAction(e -> navigate(stage, new BusinessInfoPage_bo().createScene(stage)));

billingBtn.setOnAction(e -> {
    // Pass runnables for the Plan Page: 1. Next action, 2. Back action
    navigate(stage, new planPage().createScene(
        () -> System.out.println("Plan Selected!"), 
        () -> navigate(stage, new BusinessInfoPage_bo().createScene(stage))
    ));
});

notifMenuBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage)));

backDashboardBtn.setOnAction(e -> {
    // Navigate back to your homePage_bo
    navigate(stage, new homePage_bo().createHomePage(stage));
});

        sidebar.getChildren().addAll(brandLogo, profileBtn, businessBtn, billingBtn, securityBtn, notifMenuBtn, sideSpacer, backDashboardBtn);

        // ==========================================
        // 2. MAIN CONTENT AREA
        // ==========================================
        VBox mainArea = new VBox();
        HBox.setHgrow(mainArea, Priority.ALWAYS);

        // --- TOP BAR ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);");

        Text pageTitle = new Text("Business Information");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        Button topNotifBtn = createIconBtn("🔔");
        Button profileIconBtn = createIconBtn("👤");

        topBar.getChildren().addAll(pageTitle, topSpacer, topNotifBtn, profileIconBtn);

        // --- SCROLLABLE CONTENT ---
        VBox contentContainer = new VBox(25);
        contentContainer.setPadding(new Insets(30, 40, 60, 40));
        contentContainer.setAlignment(Pos.TOP_CENTER);
        contentContainer.setMaxWidth(Double.MAX_VALUE);
        contentContainer.setAlignment(Pos.TOP_LEFT); // Keep content centered and readable

        // 1. Business Header Carda
        HBox headerCard = createBusinessHeader();
        
        // 2. Performance Insights
        HBox insightsBox = new HBox(20);
        insightsBox.getChildren().addAll(
            createStatCard("Total Products", "145", "📦", "+12% this month"),
            createStatCard("Monthly Orders", "1,240", "🛒", "+5% this month"),
            createStatCard("Revenue (MTD)", "₹45,200", "💰", "+8% this month")
        );

        // 3. Business Details Card (Editable)
        VBox detailsCard = createBusinessDetailsForm();

        // 4. Operational Settings & Documents (Split Layout)
        HBox splitBottomCards = new HBox(20);
        VBox operationalCard = createOperationalSettings();
        VBox documentsCard = createDocumentsSection();
        HBox.setHgrow(operationalCard, Priority.ALWAYS);
        HBox.setHgrow(documentsCard, Priority.ALWAYS);
        splitBottomCards.getChildren().addAll(operationalCard, documentsCard);

        contentContainer.getChildren().addAll(headerCard, insightsBox, detailsCard, splitBottomCards);

        ScrollPane scrollPane = new ScrollPane(contentContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStylesheets().add(createScrollStyle());

        mainArea.getChildren().addAll(topBar, scrollPane);
        splitLayout.getChildren().addAll(sidebar, mainArea);

        // --- Page Entry Animation ---
        splitLayout.setOpacity(0);
        splitLayout.setTranslateY(15);
        FadeTransition ft = new FadeTransition(Duration.millis(600), splitLayout);
        ft.setToValue(1.0);
        TranslateTransition tt = new TranslateTransition(Duration.millis(600), splitLayout);
        tt.setToY(0);
        new ParallelTransition(ft, tt).play();

        return splitLayout;
    }

    // ==========================================
    // SECTION BUILDERS
    // ==========================================

    private HBox createBusinessHeader() {
        HBox card = new HBox(25);
        card.setPadding(new Insets(25));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle(CARD_BG);
        addHoverEffect(card);

        // Logo
        StackPane logoPane = new StackPane();
        Circle clip = new Circle(40);
        clip.setFill(Color.web("#e2e8f0"));
        Text placeholderText = new Text("S");
        placeholderText.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        placeholderText.setFill(Color.web(ACCENT_COLOR));
        logoPane.getChildren().addAll(clip, placeholderText);

        // Details
        VBox info = new VBox(5);
        HBox titleBox = new HBox(10);
        titleBox.setAlignment(Pos.CENTER_LEFT);
        Text name = new Text("Sharma General Store");
        name.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        name.setFill(Color.web(TEXT_DARK));
        Label verifiedBadge = new Label("✔ Verified");
        verifiedBadge.setStyle("-fx-background-color: #d1fae5; -fx-text-fill: #059669; -fx-font-weight: bold; -fx-padding: 3 8; -fx-background-radius: 12; -fx-font-size: 11px;");
        titleBox.getChildren().addAll(name, verifiedBadge);

        Text category = new Text("Grocery & Daily Needs • ⭐ 4.8 Ratings");
        category.setFont(Font.font("Arial", 14));
        category.setFill(Color.web(TEXT_MUTED));

        info.getChildren().addAll(titleBox, category);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button viewPublicBtn = new Button("View Public Page");
        styleOutlineButton(viewPublicBtn);

        card.getChildren().addAll(logoPane, info, spacer, viewPublicBtn);
        return card;
    }

    private VBox createBusinessDetailsForm() {
        VBox card = createInfoCard("Business Details");

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(15);
        ColumnConstraints col1 = new ColumnConstraints(); col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints(); col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        grid.add(createLabeledField("Business Name", "Sharma General Store"), 0, 0);
        grid.add(createLabeledField("Owner Name", "Rahul Sharma"), 1, 0);
        grid.add(createLabeledField("Business Category", "Grocery"), 0, 1);
        grid.add(createLabeledField("GST Number", "27AADCS1234F1Z5"), 1, 1);
        grid.add(createLabeledField("Email Address", "contact@sharmastore.com"), 0, 2);
        grid.add(createLabeledField("Phone Number", "+91 98765 43210"), 1, 2);

        VBox addressBox = createLabeledField("Store Address", "123, Main Market Road, Pune, Maharashtra");
        GridPane.setColumnSpan(addressBox, 2);
        grid.add(addressBox, 0, 3);

        HBox btnBox = new HBox();
        btnBox.setAlignment(Pos.CENTER_RIGHT);
        btnBox.setPadding(new Insets(10, 0, 0, 0));
        Button saveBtn = new Button("Save Changes");
        stylePrimaryButton(saveBtn);
        btnBox.getChildren().add(saveBtn);

        card.getChildren().addAll(grid, btnBox);
        return card;
    }

    private VBox createOperationalSettings() {
        VBox card = createInfoCard("Operational Settings");
        
        VBox toggles = new VBox(12);
        CheckBox chkOrders = new CheckBox("Accept New Orders");
        chkOrders.setSelected(true);
        chkOrders.setStyle("-fx-font-family: Arial; -fx-font-size: 14px; -fx-text-fill: " + TEXT_DARK + ";");
        
        CheckBox chkDelivery = new CheckBox("Auto-Assign Delivery Partners");
        chkDelivery.setSelected(true);
        chkDelivery.setStyle("-fx-font-family: Arial; -fx-font-size: 14px; -fx-text-fill: " + TEXT_DARK + ";");
        
        CheckBox chkSameDay = new CheckBox("Same Day Delivery Available");
        chkSameDay.setSelected(true);
        chkSameDay.setStyle("-fx-font-family: Arial; -fx-font-size: 14px; -fx-text-fill: " + TEXT_DARK + ";");
        
        toggles.getChildren().addAll(chkOrders, chkDelivery, chkSameDay);

        Separator sep = new Separator();
        sep.setPadding(new Insets(10, 0, 10, 0));

        HBox timeBox = new HBox(15);
        timeBox.getChildren().addAll(
            createLabeledField("Opening Time", "08:00 AM"),
            createLabeledField("Closing Time", "10:00 PM")
        );

        card.getChildren().addAll(toggles, sep, timeBox);
        return card;
    }

    private VBox createDocumentsSection() {
        VBox card = createInfoCard("Business Documents");
        card.setSpacing(15);

        card.getChildren().addAll(
            createDocumentUploadRow("GST Certificate", "Verified", true),
            createDocumentUploadRow("FSSAI License", "Verified", true),
            createDocumentUploadRow("Store Logo", "Pending Upload", false)
        );

        return card;
    }

    // ==========================================
    // UI COMPONENTS & STYLING HELPERS
    // ==========================================

    private VBox createInfoCard(String titleStr) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(25));
        card.setStyle(CARD_BG);
        addHoverEffect(card);

        Text title = new Text(titleStr);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        title.setFill(Color.web(TEXT_DARK));

        card.getChildren().add(title);
        return card;
    }

    private HBox createDocumentUploadRow(String docName, String status, boolean isVerified) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));
        row.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 8; -fx-border-color: #e2e8f0; -fx-border-radius: 8;");

        VBox info = new VBox(2);
        Text name = new Text(docName);
        name.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        name.setFill(Color.web(TEXT_DARK));
        
        Text statusTxt = new Text(status);
        statusTxt.setFont(Font.font("Arial", 12));
        statusTxt.setFill(Color.web(isVerified ? "#059669" : TEXT_MUTED));
        
        info.getChildren().addAll(name, statusTxt);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button uploadBtn = new Button(isVerified ? "Update" : "Upload");
        styleOutlineButton(uploadBtn);
        uploadBtn.setPrefHeight(30);
        uploadBtn.setPadding(new Insets(0, 15, 0, 15));

        row.getChildren().addAll(info, spacer, uploadBtn);
        return row;
    }

    private VBox createLabeledField(String labelText, String placeholder) {
        VBox box = new VBox(5);
        Text label = new Text(labelText);
        label.setFont(Font.font("Arial", 13));
        label.setFill(Color.web(TEXT_MUTED));

        TextField field = new TextField(placeholder);
        field.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10; -fx-text-fill: " + TEXT_DARK + "; -fx-font-family: Arial; -fx-font-size: 14px;");
        field.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) field.setStyle("-fx-background-color: #ffffff; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10; -fx-text-fill: " + TEXT_DARK + "; -fx-font-family: Arial; -fx-font-size: 14px;");
            else field.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10; -fx-text-fill: " + TEXT_DARK + "; -fx-font-family: Arial; -fx-font-size: 14px;");
        });

        box.getChildren().addAll(label, field);
        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private VBox createStatCard(String title, String value, String icon, String trend) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setStyle(CARD_BG);
        HBox.setHgrow(card, Priority.ALWAYS);
        addHoverEffect(card);

        HBox topBox = new HBox();
        topBox.setAlignment(Pos.CENTER_LEFT);
        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", 14));
        titleText.setFill(Color.web(TEXT_MUTED));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Text iconText = new Text(icon);
        iconText.setFont(Font.font(20));
        
        topBox.getChildren().addAll(titleText, spacer, iconText);

        Text valueText = new Text(value);
        valueText.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        valueText.setFill(Color.web(TEXT_DARK));

        Text trendText = new Text(trend);
        trendText.setFont(Font.font("Arial", 12));
        trendText.setFill(Color.web("#059669")); // Green trend

        card.getChildren().addAll(topBox, valueText, trendText);
        return card;
    }

    private void addHoverEffect(Region node) {
        ScaleTransition stIn = new ScaleTransition(Duration.millis(200), node); 
        stIn.setToX(1.01); stIn.setToY(1.01);
        ScaleTransition stOut = new ScaleTransition(Duration.millis(200), node); 
        stOut.setToX(1.0); stOut.setToY(1.0);
        
        node.setOnMouseEntered(e -> {
            stOut.stop(); stIn.play();
            node.setStyle(CARD_BG.replace("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);", "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.06), 15, 0, 0, 4);"));
        });
        node.setOnMouseExited(e -> {
            stIn.stop(); stOut.play();
            node.setStyle(CARD_BG);
        });
    }

    private Button createSidebarButton(String iconStr, String text, boolean isActive) {
        Button btn = new Button(iconStr + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        
        if (isActive) {
            btn.setStyle("-fx-background-color: #eff6ff; -fx-text-fill: #0072ff; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
        } else {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #0072ff; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
        }
        return btn;
    }

    private Button createIconBtn(String icon) {
        Button btn = new Button(icon);
        btn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-font-size: 16px; -fx-min-width: 40px; -fx-min-height: 40px; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #e2e8f0; -fx-background-radius: 50%; -fx-font-size: 16px; -fx-min-width: 40px; -fx-min-height: 40px; -fx-cursor: hand;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-font-size: 16px; -fx-min-width: 40px; -fx-min-height: 40px; -fx-cursor: hand;"));
        return btn;
    }

    private void stylePrimaryButton(Button btn) {
        btn.setPrefHeight(40); btn.setPadding(new Insets(0, 25, 0, 25));
        String normal = "-fx-background-color: linear-gradient(to right, #0072ff, #00c6ff); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String hover = "-fx-background-color: linear-gradient(to right, #005bcf, #00a4e6); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.4), 10, 0, 0, 3);";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover)); btn.setOnMouseExited(e -> btn.setStyle(normal));
    }

    private void styleOutlineButton(Button btn) {
        btn.setPrefHeight(40); btn.setPadding(new Insets(0, 20, 0, 20));
        String normal = "-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        String hover = "-fx-background-color: #f8fafc; -fx-border-color: #94a3b8; -fx-border-radius: 8; -fx-text-fill: #0f172a; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover)); btn.setOnMouseExited(e -> btn.setStyle(normal));
    }

    private String createScrollStyle() {
        return "data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-pane { -fx-background-color: transparent; } .scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } .scroll-bar:vertical .thumb { -fx-background-color: #cbd5e1; -fx-background-radius: 4; } .scroll-bar:horizontal { -fx-opacity: 0; }";
    }
}