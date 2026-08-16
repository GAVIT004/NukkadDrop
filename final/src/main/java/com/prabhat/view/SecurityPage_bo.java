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
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Optional;

public class SecurityPage_bo {

    // Colors from Design System
    private final String ACCENT_COLOR = "#0072ff";
    private final String TEXT_DARK = "#0f172a";
    private final String TEXT_MUTED = "#64748b";
    private final String DANGER = "#ef4444";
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
        Button billingBtn = createSidebarButton("💳", "Billing & Plans", false);
        Button securityBtn = createSidebarButton("🔒", "Security", true); // ACTIVE
        Button notifMenuBtn = createSidebarButton("🔔", "Notifications", false);
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        Button backDashboardBtn = createSidebarButton("←", "Back to Dashboard", false);

        // Sidebar Navigation Handlers
        profileBtn.setOnAction(e -> navigate(stage, new ProfilePage_bo().createScene(stage)));
        businessBtn.setOnAction(e -> navigate(stage, new BusinessInfoPage_bo().createScene(stage)));
        billingBtn.setOnAction(e -> navigate(stage, new planPage().createScene(
                () -> System.out.println("Upgrade selected"),
                () -> navigate(stage, new homePage_bo().createHomePage(stage))
        )));
        notifMenuBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage)));
        backDashboardBtn.setOnAction(e -> navigate(stage, new homePage_bo().createHomePage(stage)));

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

        Text pageTitle = new Text("Security Settings");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        Button topNotifBtn = createIconBtn("🔔");
        topNotifBtn.setOnAction(e -> navigate(stage, new notification_bo().createScene(stage)));
        
        Button profileIconBtn = createIconBtn("👤");
        profileIconBtn.setOnAction(e -> navigate(stage, new ProfilePage_bo().createScene(stage)));

        topBar.getChildren().addAll(pageTitle, topSpacer, topNotifBtn, profileIconBtn);

        // --- SCROLLABLE CONTENT ---
        VBox contentContainer = new VBox(25);
        contentContainer.setPadding(new Insets(30, 40, 60, 40));
        contentContainer.setAlignment(Pos.TOP_LEFT);

        // A. Security Status Card
        VBox statusCard = createSecurityStatusCard();

        // B. Change Password Section
        VBox passwordCard = createSectionCard("Change Password", "Update your account password regularly to stay secure.");
        VBox passwordFields = new VBox(15);
        passwordFields.getChildren().addAll(
                createLabeledField("Current Password", "••••••••", true),
                createLabeledField("New Password", "••••••••", true),
                createLabeledField("Confirm New Password", "••••••••", true)
        );
        Button updatePassBtn = new Button("Update Password");
        stylePrimaryButton(updatePassBtn);
        updatePassBtn.setOnAction(e -> System.out.println("Password Update Triggered"));
        passwordCard.getChildren().addAll(passwordFields, updatePassBtn);

        // C. Two-Factor Authentication (2FA)
        VBox tfaCard = createSectionCard("Two-Factor Authentication", "Add an extra layer of security to your account.");
        CheckBox tfaToggle = new CheckBox("Enable 2FA Protection");
        tfaToggle.setStyle("-fx-font-family: Arial; -fx-font-size: 14px; -fx-text-fill: " + TEXT_DARK + "; -fx-font-weight: bold;");
        
        VBox tfaOptions = new VBox(10);
        tfaOptions.setPadding(new Insets(5, 0, 0, 25));
        RadioButton smsOtp = new RadioButton("OTP via Registered SMS");
        RadioButton emailOtp = new RadioButton("OTP via Registered Email");
        ToggleGroup tg = new ToggleGroup();
        smsOtp.setToggleGroup(tg); emailOtp.setToggleGroup(tg);
        smsOtp.setSelected(true);
        tfaOptions.getChildren().addAll(smsOtp, emailOtp);
        tfaCard.getChildren().addAll(tfaToggle, tfaOptions);

        // D. Login Activity & Danger Zone (Split Layout)
        HBox bottomSplit = new HBox(20);
        VBox activityCard = createLoginActivityCard();
        VBox dangerCard = createDangerZoneCard(stage);
        HBox.setHgrow(activityCard, Priority.ALWAYS);
        HBox.setHgrow(dangerCard, Priority.ALWAYS);
        bottomSplit.getChildren().addAll(activityCard, dangerCard);

        contentContainer.getChildren().addAll(statusCard, passwordCard, tfaCard, bottomSplit);

        ScrollPane scrollPane = new ScrollPane(contentContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStylesheets().add("data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-pane { -fx-background-color: transparent; }");

        mainArea.getChildren().addAll(topBar, scrollPane);
        splitLayout.getChildren().addAll(sidebar, mainArea);

        // Animation
        applyEntryAnimation(splitLayout);

        return splitLayout;
    }

    // ==========================================
    // UI SECTION BUILDERS
    // ==========================================

    private VBox createSecurityStatusCard() {
        VBox card = new VBox(15);
        card.setPadding(new Insets(25));
        card.setStyle(CARD_BG);
        addHoverEffect(card);

        HBox header = new HBox(20);
        header.setAlignment(Pos.CENTER_LEFT);
        Text icon = new Text("🛡️");
        icon.setFont(Font.font(32));
        
        VBox txt = new VBox(5);
        Text title = new Text("Security Score: 85%");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        ProgressBar pb = new ProgressBar(0.85);
        pb.setPrefWidth(300);
        pb.setStyle("-fx-accent: #10b981;");
        txt.getChildren().addAll(title, pb);
        
        header.getChildren().addAll(icon, txt);
        
        Text hint = new Text("Your account is highly secure. Enabling Two-Factor Authentication will bring you to 100%.");
        hint.setFont(Font.font("Arial", 13));
        hint.setFill(Color.web(TEXT_MUTED));

        card.getChildren().addAll(header, hint);
        return card;
    }

    private VBox createSectionCard(String title, String subtitle) {
        VBox card = new VBox(20);
        card.setPadding(new Insets(25));
        card.setStyle(CARD_BG);
        addHoverEffect(card);

        VBox header = new VBox(5);
        Text t = new Text(title);
        t.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        t.setFill(Color.web(TEXT_DARK));
        Text s = new Text(subtitle);
        s.setFont(Font.font("Arial", 13));
        s.setFill(Color.web(TEXT_MUTED));
        header.getChildren().addAll(t, s, new Separator(javafx.geometry.Orientation.HORIZONTAL));

        card.getChildren().add(header);
        return card;
    }

    private VBox createLoginActivityCard() {
        VBox card = createSectionCard("Login Activity", "Manage your active sessions.");
        VBox list = new VBox(12);
        list.getChildren().addAll(
                createDeviceRow("Windows PC • Pune, India", "Active Now", "✔"),
                createDeviceRow("iPhone 15 • Mumbai, India", "2 hours ago", "❌"),
                createDeviceRow("Chrome • Delhi, India", "Yesterday", "❌")
        );
        Button logoutAll = new Button("Logout from all other devices");
        logoutAll.setStyle("-fx-background-color: transparent; -fx-text-fill: " + DANGER + "; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 0;");
        logoutAll.setOnAction(e -> System.out.println("All sessions cleared"));
        
        card.getChildren().addAll(list, logoutAll);
        return card;
    }

    private VBox createDangerZoneCard(Stage stage) {
        VBox card = createSectionCard("Danger Zone", "Irreversible account actions.");
        card.setStyle(card.getStyle() + "-fx-border-color: #fee2e2;");
        
        HBox actions = new HBox(15);
        Button logoutBtn = new Button("Logout Account");
        styleOutlineButton(logoutBtn);
        logoutBtn.setOnAction(e -> navigate(stage, new homePage_bo().createHomePage(stage))); // Replace with Login Page

        Button deleteBtn = new Button("Delete Account");
        deleteBtn.setStyle("-fx-background-color: " + DANGER + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 8; -fx-cursor: hand;");
        deleteBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Delete Account");
            alert.setHeaderText("Are you absolutely sure?");
            alert.setContentText("This action cannot be undone. All data will be wiped.");
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                navigate(stage, new homePage_bo().createHomePage(stage)); // Replace with Login Page
            }
        });

        actions.getChildren().addAll(logoutBtn, deleteBtn);
        card.getChildren().add(actions);
        return card;
    }

    // ==========================================
    // UI HELPERS
    // ==========================================

    private HBox createDeviceRow(String device, String time, String icon) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        Text d = new Text(device); d.setStyle("-fx-font-weight: bold;");
        Text t = new Text(" • " + time); t.setFill(Color.web(TEXT_MUTED));
        Region s = new Region(); HBox.setHgrow(s, Priority.ALWAYS);
        Text status = new Text(icon);
        row.getChildren().addAll(d, t, s, status);
        return row;
    }

    private VBox createLabeledField(String labelText, String placeholder, boolean isPassword) {
        VBox box = new VBox(5);
        Text label = new Text(labelText);
        label.setFont(Font.font("Arial", 13));
        label.setFill(Color.web(TEXT_MUTED));

        Control field = isPassword ? new PasswordField() : new TextField();
        field.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-padding: 10;");
        
        box.getChildren().addAll(label, field);
        return box;
    }

    private Button createSidebarButton(String icon, String text, boolean active) {
        Button btn = new Button(icon + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        String style = "-fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;";
        if (active) {
            btn.setStyle(style + "-fx-background-color: #eff6ff; -fx-text-fill: #0072ff;");
        } else {
            btn.setStyle(style + "-fx-background-color: transparent; -fx-text-fill: #64748b;");
            btn.setOnMouseEntered(e -> btn.setStyle(style + "-fx-background-color: #f8fafc; -fx-text-fill: #0072ff;"));
            btn.setOnMouseExited(e -> btn.setStyle(style + "-fx-background-color: transparent; -fx-text-fill: #64748b;"));
        }
        return btn;
    }

    private Button createIconBtn(String icon) {
        Button btn = new Button(icon);
        btn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-min-width: 40; -fx-min-height: 40; -fx-cursor: hand;");
        return btn;
    }

    private void stylePrimaryButton(Button btn) {
        btn.setStyle("-fx-background-color: linear-gradient(to right, #0072ff, #00c6ff); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-padding: 10 25; -fx-cursor: hand;");
    }

    private void styleOutlineButton(Button btn) {
        btn.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-padding: 10 20; -fx-cursor: hand;");
    }

    private void addHoverEffect(Region node) {
        node.setOnMouseEntered(e -> node.setStyle(node.getStyle().replace("0.03", "0.08")));
        node.setOnMouseExited(e -> node.setStyle(node.getStyle().replace("0.08", "0.03")));
    }

    private void applyEntryAnimation(Parent node) {
        node.setOpacity(0);
        node.setTranslateY(15);
        FadeTransition ft = new FadeTransition(Duration.millis(600), node);
        ft.setToValue(1.0);
        TranslateTransition tt = new TranslateTransition(Duration.millis(600), node);
        tt.setToY(0);
        new ParallelTransition(ft, tt).play();
    }
}