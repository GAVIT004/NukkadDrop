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
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class ProfilePage_bo {

    // Colors matching planPage
    private final String ACCENT_COLOR = "#0072ff";
    private final String TEXT_DARK = "#0f172a";
    private final String TEXT_MUTED = "#64748b";
    private final String CARD_BG = "#ffffff";
    private final String PAGE_BG = "#f8fafc";

    // Helper method to maintain the same Stage and dimensions
    private void navigate(Stage stage, Parent root) {
        if (stage != null) {
            stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
        }
    }

    public Parent createScene(Stage stage) {

        // --- ROOT SPLIT LAYOUT ---
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: " + PAGE_BG + ";");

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

        // Profile is ACTIVE
        Button profileBtn = createSidebarButton("👤", "Profile", true);
        Button businessBtn = createSidebarButton("🏢", "Business Info", false);
        Button billingBtn = createSidebarButton("💳", "Billing & Plans", false);
        Button securityBtn = createSidebarButton("🔒", "Security", false);
        Button notifMenuBtn = createSidebarButton("🔔", "Notifications", false);

        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);

        Button backBtn = createSidebarButton("←", "Back to Settings", false);

        // Navigation Handlers
        // Inside ProfilePage_bo.java -> createScene method

// Navigation Handlers
profileBtn.setOnAction(e -> navigate(stage, new ProfilePage_bo().createScene(stage)));

businessBtn.setOnAction(e -> navigate(stage, new BusinessInfoPage_bo().createScene(stage)));

billingBtn.setOnAction(e -> {
    navigate(stage, new planPage().createScene(
        () -> System.out.println("Upgrade Success"),
        () -> navigate(stage, new ProfilePage_bo().createScene(stage))
    ));
});

notifMenuBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage)));

backBtn.setOnAction(e -> navigate(stage, new homePage_bo().createHomePage(stage)));

        sidebar.getChildren().addAll(brandLogo, profileBtn, businessBtn, billingBtn, securityBtn, notifMenuBtn, sideSpacer, backBtn);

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

        Text pageTitle = new Text("Profile Settings");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        Button topNotifBtn = createIconBtn("🔔");
        topNotifBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage)));
        
        Button profileIconBtn = createIconBtn("⚙");

        topBar.getChildren().addAll(pageTitle, topSpacer, topNotifBtn, profileIconBtn);

        // --- SCROLLABLE CONTENT ---
        VBox contentContainer = new VBox(30);
        contentContainer.setPadding(new Insets(40, 60, 60, 60));
        contentContainer.setAlignment(Pos.TOP_CENTER);

        // ==========================================
        // 3. TOP SECTION (PROFILE CARD & PROGRESS)
        // ==========================================
        VBox profileCard = new VBox(15);
        profileCard.setAlignment(Pos.CENTER);
        profileCard.setPadding(new Insets(30));
        profileCard.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-border-color: #e2e8f0; -fx-border-radius: 16; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4);");
        profileCard.setMaxWidth(800);
        addHoverEffect(profileCard);

        // Avatar
        StackPane avatarPane = new StackPane();
        Circle avatarCircle = new Circle(45, Color.web("#e0e7ff"));
        Text initials = new Text("AG");
        initials.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        initials.setFill(Color.web(ACCENT_COLOR));
        avatarPane.getChildren().addAll(avatarCircle, initials);

        // Profile Progress
        ProgressBar profileProgress = new ProgressBar(0.75);
        profileProgress.setPrefWidth(250);
        profileProgress.setStyle("-fx-accent: #0072ff;");
        Text progressText = new Text("Profile 75% Complete");
        progressText.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 12));
        progressText.setFill(Color.web(TEXT_MUTED));

        Text profileName = new Text("Aditya Gavit");
        profileName.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 26));
        profileName.setFill(Color.web(TEXT_DARK));

        HBox roleBox = new HBox(10);
        roleBox.setAlignment(Pos.CENTER);
        Label roleLabel = new Label("Business Owner");
        roleLabel.setStyle("-fx-background-color: #dbeafe; -fx-text-fill: #1d4ed8; -fx-padding: 4 12; -fx-background-radius: 12; -fx-font-weight: bold; -fx-font-size: 12px;");
        Text businessName = new Text("• Gavit Foods Pvt Ltd");
        businessName.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        businessName.setFill(Color.web(TEXT_MUTED));
        roleBox.getChildren().addAll(roleLabel, businessName);

        // Change Photo Button
        Button changePhotoBtn = new Button("Change Photo");
        styleOutlineButton(changePhotoBtn);
        changePhotoBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            File file = fileChooser.showOpenDialog(stage);
            if (file != null) {
                Image img = new Image(file.toURI().toString());
                avatarCircle.setFill(new ImagePattern(img));
                initials.setVisible(false);
            }
        });

        profileCard.getChildren().addAll(avatarPane, changePhotoBtn, profileName, roleBox, profileProgress, progressText);

        // ==========================================
        // 4. EDITABLE DETAILS SECTION
        // ==========================================
        HBox detailsBox = new HBox(30);
        detailsBox.setAlignment(Pos.CENTER);
        detailsBox.setMaxWidth(800);

        // Personal Info Editable Card
        VBox personalCard = createInfoCard("Personal Information", "👤");
        Button savePersonalBtn = new Button("Save Changes");
        stylePrimaryButton(savePersonalBtn);
        
        personalCard.getChildren().addAll(
                createEditableRow("📧", "Email", "aditya.gavit@example.com"),
                createEditableRow("📞", "Mobile", "+91 98765 43210"),
                createEditableRow("📍", "Role", "Administrator"),
                savePersonalBtn
        );
        HBox.setHgrow(personalCard, Priority.ALWAYS);

        // Business Info Editable Card
        VBox businessCard = createInfoCard("Business Information", "🏢");
        Button saveBusinessBtn = new Button("Save Changes");
        stylePrimaryButton(saveBusinessBtn);
        
        businessCard.getChildren().addAll(
                createEditableRow("🏷️", "Business Name", "Gavit Foods Pvt Ltd"),
                createEditableRow("🏪", "Category", "FMCG / Grocery Delivery"),
                createEditableRow("🏢", "Address", "Phase 1, Hinjewadi, Pune"),
                saveBusinessBtn
        );
        HBox.setHgrow(businessCard, Priority.ALWAYS);

        detailsBox.getChildren().addAll(personalCard, businessCard);

        // ==========================================
        // 5. BUSINESS STATS
        // ==========================================
        HBox statsBox = new HBox(20);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setMaxWidth(800);

        statsBox.getChildren().addAll(
                createStatCard("Total Products", "145", "📦", true),
                createStatCard("Total Orders", "1,204", "🛒", false),
                createStatCard("Monthly Revenue", "₹45,200", "📈", false)
        );

        // ==========================================
        // 6. SETTINGS DASHBOARD (Security, Notifs, Activity, Actions)
        // ==========================================
        HBox settingsRow1 = new HBox(30);
        settingsRow1.setAlignment(Pos.CENTER);
        settingsRow1.setMaxWidth(800);

        // Password Change Section
        VBox securityCard = createInfoCard("Security", "🔒");
        PasswordField oldPass = new PasswordField();
        oldPass.setPromptText("Current Password");
        styleInputField(oldPass);
        
        PasswordField newPass = new PasswordField();
        newPass.setPromptText("New Password");
        styleInputField(newPass);
        
        Button updatePass = new Button("Update Password");
        stylePrimaryButton(updatePass);
        securityCard.getChildren().addAll(oldPass, newPass, updatePass);
        HBox.setHgrow(securityCard, Priority.ALWAYS);

        // Notification Settings Section
        VBox notifCard = createInfoCard("Notifications", "🔔");
        CheckBox emailNotif = new CheckBox("Email Notifications");
        emailNotif.setSelected(true);
        emailNotif.setFont(Font.font("Arial", 14));
        
        CheckBox smsNotif = new CheckBox("SMS Notifications");
        smsNotif.setSelected(true);
        smsNotif.setFont(Font.font("Arial", 14));
        
        notifCard.getChildren().addAll(emailNotif, smsNotif);
        HBox.setHgrow(notifCard, Priority.ALWAYS);

        settingsRow1.getChildren().addAll(securityCard, notifCard);

        HBox settingsRow2 = new HBox(30);
        settingsRow2.setAlignment(Pos.CENTER);
        settingsRow2.setMaxWidth(800);

        // Activity Section
        VBox activityCard = createInfoCard("Recent Activity", "📊");
        Label activity1 = new Label("✔ Product added: Organic Honey");
        activity1.setFont(Font.font("Arial", 14));
        activity1.setTextFill(Color.web(TEXT_MUTED));
        
        Label activity2 = new Label("✔ Order #1204 completed");
        activity2.setFont(Font.font("Arial", 14));
        activity2.setTextFill(Color.web(TEXT_MUTED));
        
        Label activity3 = new Label("✔ Profile picture updated");
        activity3.setFont(Font.font("Arial", 14));
        activity3.setTextFill(Color.web(TEXT_MUTED));
        
        activityCard.getChildren().addAll(activity1, activity2, activity3);
        HBox.setHgrow(activityCard, Priority.ALWAYS);

        // Account Actions Section
        VBox accountCard = createInfoCard("Account Actions", "⚙");
        Button logoutBtn = new Button("Logout");
        styleDangerButton(logoutBtn, false); // Outlined red
        
        Button deleteBtn = new Button("Delete Account");
        styleDangerButton(deleteBtn, true); // Solid red
        
        accountCard.getChildren().addAll(logoutBtn, deleteBtn);
        HBox.setHgrow(accountCard, Priority.ALWAYS);

        settingsRow2.getChildren().addAll(activityCard, accountCard);

        // Add all to container
        contentContainer.getChildren().addAll(profileCard, detailsBox, statsBox, settingsRow1, settingsRow2);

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
    // UI COMPONENTS & STYLING HELPERS
    // ==========================================

    private VBox createInfoCard(String title, String icon) {
        VBox card = new VBox(15);
        card.setPadding(new Insets(25));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 3);");
        
        Text titleText = new Text(icon + " " + title);
        titleText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        titleText.setFill(Color.web(TEXT_DARK));
        
        card.getChildren().add(titleText);
        
        // Hover effect for cards
        addHoverEffect(card);
        
        return card;
    }

    private VBox createEditableRow(String icon, String label, String value) {
        VBox row = new VBox(4);
        
        Text labelText = new Text(icon + " " + label);
        labelText.setFont(Font.font("Arial", 12));
        labelText.setFill(Color.web(TEXT_MUTED));
        
        TextField valueField = new TextField(value);
        styleInputField(valueField);
        
        row.getChildren().addAll(labelText, valueField);
        return row;
    }
    
    private void styleInputField(TextField field) {
        field.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 8; -fx-font-family: Arial; -fx-font-size: 14px; -fx-text-fill: " + TEXT_DARK + ";");
    }

    private VBox createStatCard(String title, String value, String icon, boolean isPrimary) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(25));
        card.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(card, Priority.ALWAYS);
        
        String style = "-fx-background-radius: 12; -fx-border-radius: 12; ";
        if (isPrimary) {
            style += "-fx-background-color: linear-gradient(to bottom right, #0072ff, #00c6ff); -fx-effect: dropshadow(gaussian, rgba(0,114,255,0.3), 15, 0, 0, 5);";
        } else {
            style += "-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 3);";
        }
        card.setStyle(style);

        HBox topRow = new HBox();
        Text titleText = new Text(title);
        titleText.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 14));
        titleText.setFill(Color.web(isPrimary ? "#ffffff" : TEXT_MUTED));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Text iconText = new Text(icon);
        iconText.setFont(Font.font(18));
        
        topRow.getChildren().addAll(titleText, spacer, iconText);

        Text valueText = new Text(value);
        valueText.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        valueText.setFill(Color.web(isPrimary ? "#ffffff" : TEXT_DARK));

        card.getChildren().addAll(topRow, valueText);
        addHoverEffect(card);
        
        return card;
    }

    private void addHoverEffect(Region node) {
        ScaleTransition stIn = new ScaleTransition(Duration.millis(200), node); 
        stIn.setToX(1.02); stIn.setToY(1.02);
        ScaleTransition stOut = new ScaleTransition(Duration.millis(200), node); 
        stOut.setToX(1.0); stOut.setToY(1.0);
        
        node.setOnMouseEntered(e -> { stOut.stop(); stIn.play(); });
        node.setOnMouseExited(e -> { stIn.stop(); stOut.play(); });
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

    private void styleOutlineButton(Button btn) {
        btn.setPrefHeight(40); btn.setPadding(new Insets(0, 25, 0, 25));
        String normal = "-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        String hover = "-fx-background-color: #f8fafc; -fx-border-color: #94a3b8; -fx-border-radius: 8; -fx-text-fill: #0f172a; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover)); btn.setOnMouseExited(e -> btn.setStyle(normal));
        
        applyClickAnimation(btn);
    }
    
    private void stylePrimaryButton(Button btn) {
        btn.setStyle(
            "-fx-background-color: linear-gradient(to right, #0072ff, #00c6ff);" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 10 20;" +
            "-fx-cursor: hand;" +
            "-fx-font-size: 14px;"
        );
        applyClickAnimation(btn);
    }

    private void styleDangerButton(Button btn, boolean isSolid) {
        if (isSolid) {
            btn.setStyle(
                "-fx-background-color: #ef4444;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 10 20;" +
                "-fx-cursor: hand;" +
                "-fx-font-size: 14px;"
            );
        } else {
            btn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: #ef4444;" +
                "-fx-text-fill: #ef4444;" +
                "-fx-border-radius: 8;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 9 19;" +
                "-fx-cursor: hand;" +
                "-fx-font-size: 14px;"
            );
        }
        applyClickAnimation(btn);
    }
    
    private void applyClickAnimation(Button btn) {
        ScaleTransition stPress = new ScaleTransition(Duration.millis(100), btn); stPress.setToX(0.95); stPress.setToY(0.95);
        ScaleTransition stRelease = new ScaleTransition(Duration.millis(100), btn); stRelease.setToX(1.0); stRelease.setToY(1.0);
        btn.setOnMousePressed(e -> { stRelease.stop(); stPress.play(); });
        btn.setOnMouseReleased(e -> { stPress.stop(); stRelease.play(); });
    }

    private String createScrollStyle() {
        return "data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-pane { -fx-background-color: transparent; } .scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } .scroll-bar:vertical .thumb { -fx-background-color: #cbd5e1; -fx-background-radius: 4; } .scroll-bar:horizontal { -fx-opacity: 0; }";
    }
}