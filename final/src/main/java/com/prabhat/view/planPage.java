package com.prabhat.view;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class planPage {
    public Scene plaScene;
    public Stage planStage, mainStage;

    // Colors
    private final String ACCENT_COLOR = "#0072ff";
    private final String TEXT_DARK = "#0f172a";
    private final String TEXT_MUTED = "#64748b";

    // Helper method to maintain the same Stage and dimensions
    private void navigate(Stage stage, Parent root) {
        if (stage != null) {
            Scene scene = new Scene(root, stage.getWidth(), stage.getHeight());
            stage.setScene(scene);
        }
    }

    public Parent createScene(Runnable onNext, Runnable onBack) {
        // --- ROOT SPLIT LAYOUT ---
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #f8fafc;");

        // Pre-declare Top Bar buttons so Sidebar can reference them if needed
        Button topNotifBtn = createIconBtn("🔔");
        Button profileIconBtn = createIconBtn("👤");

        // ==========================================
        // 1. LEFT SIDEBAR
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
        Button businessBtn = createSidebarButton("🏢", "Business Info", false);
        Button billingBtn = createSidebarButton("💳", "Billing & Plans", true);
        Button securityBtn = createSidebarButton("🔒", "Security", false);
        Button notifMenuBtn = createSidebarButton("🔔", "Notifications", false);
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        Button backDashboardBtn = createSidebarButton("←", "Back to Dashboard", false);

        // Sidebar Navigation Logic
        profileBtn.setOnAction(e -> navigate((Stage) profileBtn.getScene().getWindow(), new ProfilePage_bo().createScene((Stage) profileBtn.getScene().getWindow())));
        businessBtn.setOnAction(e -> navigate((Stage) businessBtn.getScene().getWindow(), new BusinessInfoPage_bo().createScene((Stage) businessBtn.getScene().getWindow())));
        billingBtn.setOnAction(e -> navigate((Stage) billingBtn.getScene().getWindow(), new planPage().createScene(onNext, onBack)));
        notifMenuBtn.setOnAction(e -> navigate((Stage) notifMenuBtn.getScene().getWindow(), new notification_bo().createScene((Stage) notifMenuBtn.getScene().getWindow())));
        
        // Top Bar Navigation Logic
        topNotifBtn.setOnAction(e -> navigate((Stage) topNotifBtn.getScene().getWindow(), new notification_bo().createScene((Stage) topNotifBtn.getScene().getWindow())));
        profileIconBtn.setOnAction(e -> navigate((Stage) profileIconBtn.getScene().getWindow(), new ProfilePage_bo().createScene((Stage) profileIconBtn.getScene().getWindow())));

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

        Text pageTitle = new Text("Billing & Subscriptions");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);
        topBar.getChildren().addAll(pageTitle, topSpacer, topNotifBtn, profileIconBtn);

        // --- CONTENT ---
        VBox contentContainer = new VBox(40);
        contentContainer.setPadding(new Insets(40, 60, 60, 60));
        contentContainer.setAlignment(Pos.TOP_CENTER);

        // Current Plan Header
        HBox currentPlanBox = new HBox(20);
        currentPlanBox.setPadding(new Insets(25));
        currentPlanBox.setAlignment(Pos.CENTER_LEFT);
        currentPlanBox.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12;");

        VBox planDetails = new VBox(5);
        Text currentPlanName = new Text("Free Tier");
        currentPlanName.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        planDetails.getChildren().addAll(new Text("Current Plan:"), currentPlanName, new Text("Expires: Never"));

        Region planSpacer = new Region(); 
        HBox.setHgrow(planSpacer, Priority.ALWAYS);
        Label statusBadge = new Label("Active");
        statusBadge.setStyle("-fx-background-color: #d1fae5; -fx-text-fill: #059669; -fx-padding: 6 12; -fx-background-radius: 20;");
        currentPlanBox.getChildren().addAll(planDetails, planSpacer, statusBadge);

        // Pricing Cards
        HBox plansBox = new HBox(30);
        plansBox.setAlignment(Pos.CENTER);
        plansBox.getChildren().addAll(
            createPlanCard("Starter", "Free", "Month", "Try it out.", false, onNext),
            createPlanCard("Pro", "₹349", "6 Mos", "Grow faster.", true, onNext),
            createPlanCard("Enterprise", "₹599", "1 Year", "Scale big.", false, onNext)
        );

        // Feature Table
        VBox tableBox = new VBox(20);
        GridPane featureTable = new GridPane();
        featureTable.setHgap(40); featureTable.setVgap(15);
        featureTable.setAlignment(Pos.CENTER);
        featureTable.setStyle("-fx-background-color: white; -fx-padding: 30; -fx-background-radius: 12;");
        
        featureTable.add(createTableHeader("Features"), 0, 0);
        featureTable.add(createTableHeader("Starter"), 1, 0);
        featureTable.add(createTableHeader("Pro"), 2, 0);
        featureTable.add(createTableHeader("Enterprise"), 3, 0);
        addTableRow(featureTable, 1, "Product Listings", "50 Max", "Unlimited", "Unlimited");
        addTableRow(featureTable, 2, "Analytics", "❌", "✔", "✔");

        tableBox.getChildren().addAll(new Text("Compare Features"), featureTable);

        contentContainer.getChildren().addAll(currentPlanBox, plansBox, tableBox);

        ScrollPane scrollPane = new ScrollPane(contentContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStylesheets().add(createScrollStyle());

        mainArea.getChildren().addAll(topBar, scrollPane);
        splitLayout.getChildren().addAll(sidebar, mainArea);

        return splitLayout;
    }

    // --- HELPER METHODS ---

    private VBox createPlanCard(String name, String price, String duration, String desc, boolean isPopular, Runnable onSelect) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(25));
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(280);
        card.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-background-radius: 16; -fx-border-radius: 16;");
        
        Text n = new Text(name); n.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        Text p = new Text(price); p.setFont(Font.font("Arial", FontWeight.BLACK, 32));
        Button b = new Button(isPopular ? "Get Started" : "Select");
        if(isPopular) stylePrimaryButton(b); else styleOutlineButton(b);
        b.setOnAction(e -> { if(onSelect != null) onSelect.run(); });

        card.getChildren().addAll(n, p, new Text(desc), b);
        return card;
    }

    private Button createSidebarButton(String iconStr, String text, boolean isActive) {
        Button btn = new Button(iconStr + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle(isActive ? "-fx-background-color: #eff6ff; -fx-text-fill: #0072ff; -fx-padding: 12;" : "-fx-background-color: transparent; -fx-padding: 12;");
        return btn;
    }

    private Button createIconBtn(String icon) {
        Button btn = new Button(icon);
        btn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50; -fx-min-width: 40; -fx-min-height: 40;");
        return btn;
    }

    private Text createTableHeader(String text) {
        Text t = new Text(text); t.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        return t;
    }

    private void addTableRow(GridPane grid, int row, String feat, String v1, String v2, String v3) {
        grid.add(new Text(feat), 0, row);
        grid.add(new Text(v1), 1, row);
        grid.add(new Text(v2), 2, row);
        grid.add(new Text(v3), 3, row);
    }

    private void stylePrimaryButton(Button btn) {
        btn.setStyle("-fx-background-color: #0072ff; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8;");
    }

    private void styleOutlineButton(Button btn) {
        btn.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-background-radius: 8;");
    }

    private String createScrollStyle() {
        return "data:text/css,.scroll-pane { -fx-background-color:transparent; }";
    }
}