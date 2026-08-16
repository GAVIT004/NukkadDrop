package com.prabhat.view;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.controller.APIController;
import com.prabhat.controller.shocontroller;
import com.prabhat.model.shopmodel;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class shopRegistration {

    private final shocontroller controller = new shocontroller();
    private Stage primaryStage;

    // --- Core Crucial Form Fields Only ---
    private TextField shopName, ownerName, shopAddress, mobile, email;
    private PasswordField password, confirmPassword;
    private ComboBox<String> shopType;
    private CheckBox termsCheck;

    // --- Multi-Step Control Variables ---
    private int currentStepIndex = 0;
    private final List<VBox> steps = new ArrayList<>();
    private final List<Circle> stepIndicators = new ArrayList<>();
    private Button nextBtn, prevBtn, registerBtn;

    // --- Unified UI Accent Colors ---
    private final String ACCENT_COLOR = "#0072ff"; 
    private final String ERROR_COLOR = "#ef4444";
    private final String SUCCESS_COLOR = "#10b981";

    public Parent createContent(Stage stage) {
        this.primaryStage = stage;

        // --- Root Layout Split Pane Window ---
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #0f172a;");

        // ==========================================
        // LEFT SIDE PANEL: PLATFORM BRANDING DISPLAY
        // ==========================================
        VBox leftPanel = new VBox(30);
        leftPanel.setPrefWidth(520);
        leftPanel.setAlignment(Pos.CENTER_LEFT);
        leftPanel.setPadding(new Insets(60));
        leftPanel.setStyle("-fx-background-color: linear-gradient(to bottom right, #001f3f, #0072ff);");
        
        Button backBtn = new Button("← Back to Login");
        backBtn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-text-fill: white; -fx-background-radius: 20; -fx-padding: 8 16; -fx-cursor: hand;");
        addHoverScale(backBtn);
        backBtn.setOnAction(e -> {
            selectrolePage rolePage = new selectrolePage();
            rolePage.start(primaryStage);
        });

        VBox brandingContent = new VBox(20);
        brandingContent.setAlignment(Pos.CENTER_LEFT);
        
        Text logo = new Text("NukkadDrop");
        logo.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 48));
        logo.setFill(Color.WHITE);
        
        Text tagline = new Text("Smart Micro-B2B Network Platform.\nEmpowering local weavers & shops.");
        tagline.setFont(Font.font("System", 18));
        tagline.setFill(Color.web("#e0e7ff"));
        tagline.setLineSpacing(5);

        brandingContent.getChildren().addAll(logo, tagline);
        leftPanel.getChildren().addAll(backBtn, new Region() {{ VBox.setVgrow(this, Priority.ALWAYS); }}, brandingContent, new Region() {{ VBox.setVgrow(this, Priority.ALWAYS); }});

        // ==========================================
        // RIGHT SIDE PANEL: CORE PROFILE SIGN UP
        // ==========================================
        StackPane rightPanel = new StackPane();
        HBox.setHgrow(rightPanel, Priority.ALWAYS);
        rightPanel.setStyle("-fx-background-color: #f8fafc;");

        VBox formContainer = new VBox(25);
        formContainer.setMaxWidth(600);
        formContainer.setAlignment(Pos.TOP_CENTER);
        formContainer.setPadding(new Insets(40, 50, 40, 50));
        formContainer.setStyle("-fx-background-color: white; -fx-background-radius: 16px; -fx-border-color: #e2e8f0; -fx-border-radius: 16px;");
        formContainer.setEffect(new DropShadow(40, Color.color(0, 0, 0, 0.05)));

        VBox headerBox = new VBox(12);
        headerBox.setAlignment(Pos.CENTER);
        Text title = new Text("Store Profile Registration");
        title.setFont(Font.font("System", FontWeight.BOLD, 26));
        title.setFill(Color.web("#0f172a"));
        HBox stepIndicatorBox = createStepIndicator();
        headerBox.getChildren().addAll(title, stepIndicatorBox);

        // Initialize form fields properties
        initializeFields();

        // Assemble our core 3 registration steps
        StackPane stepsWrapper = new StackPane();
        steps.add(createStep1());
        steps.add(createStep2());
        steps.add(createStep3());
        
        for (VBox step : steps) {
            step.setVisible(false);
            stepsWrapper.getChildren().add(step);
        }
        steps.get(0).setVisible(true);

        // Footer Navigation Controls
        HBox navBox = new HBox(20);
        navBox.setAlignment(Pos.CENTER_RIGHT);
        navBox.setPadding(new Insets(15, 0, 0, 0));

        prevBtn = new Button("Back");
        prevBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-font-weight: bold; -fx-cursor: hand; -fx-font-size: 15px;");
        prevBtn.setVisible(false);

        nextBtn = new Button("Continue →");
        stylePrimaryButton(nextBtn);
        nextBtn.setDisable(true);

        registerBtn = new Button("Complete Setup ✔");
        stylePrimaryButton(registerBtn);
        registerBtn.setVisible(false);
        registerBtn.setManaged(false);

        StackPane successOverlay = createSuccessOverlay();

        prevBtn.setOnAction(e -> navigateSteps(-1));
        nextBtn.setOnAction(e -> navigateSteps(1));
        
        Label statusLabel = new Label();
        statusLabel.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        statusLabel.setTextFill(Color.web(ERROR_COLOR));
        registerBtn.setOnAction(e -> handleRegistration(statusLabel, successOverlay));

        navBox.getChildren().addAll(statusLabel, new Region() {{ HBox.setHgrow(this, Priority.ALWAYS); }}, prevBtn, nextBtn, registerBtn);
        formContainer.getChildren().addAll(headerBox, stepsWrapper, navBox);

        ScrollPane scrollPane = new ScrollPane(new StackPane(formContainer));
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background: #f8fafc; -fx-background-color: transparent; -fx-padding: 30;");
        scrollPane.getStylesheets().add(createScrollStyle());

        rightPanel.getChildren().addAll(scrollPane, successOverlay);
        splitLayout.getChildren().addAll(leftPanel, rightPanel);

        return splitLayout;
    }

    private void navigateSteps(int direction) {
        VBox currentStep = steps.get(currentStepIndex);
        currentStepIndex += direction;
        VBox nextStep = steps.get(currentStepIndex);

        FadeTransition fadeOut = new FadeTransition(Duration.millis(150), currentStep);
        fadeOut.setToValue(0);
        fadeOut.setOnFinished(e -> {
            currentStep.setVisible(false);
            nextStep.setOpacity(0);
            nextStep.setVisible(true);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(150), nextStep);
            fadeIn.setToValue(1);
            fadeIn.play();
        });
        fadeOut.play();

        updateStepUI();
        validateCurrentStep();
    }

    private void updateStepUI() {
        prevBtn.setVisible(currentStepIndex > 0);
        
        if (currentStepIndex == steps.size() - 1) {
            nextBtn.setVisible(false);
            nextBtn.setManaged(false);
            registerBtn.setVisible(true);
            registerBtn.setManaged(true);
        } else {
            nextBtn.setVisible(true);
            nextBtn.setManaged(true);
            registerBtn.setVisible(false);
            registerBtn.setManaged(false);
        }

        for (int i = 0; i < stepIndicators.size(); i++) {
            Circle c = stepIndicators.get(i);
            c.setFill(i <= currentStepIndex ? Color.web(ACCENT_COLOR) : Color.web("#e2e8f0"));
        }
    }

    private void validateCurrentStep() {
        boolean isValid = false;
        
        if (currentStepIndex == 0) {
            isValid = !shopName.getText().trim().isEmpty() && !ownerName.getText().trim().isEmpty() && shopType.getValue() != null;
        } else if (currentStepIndex == 1) {
            isValid = !shopAddress.getText().trim().isEmpty() && mobile.getText().matches("\\d{10}") && email.getText().matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
        } else if (currentStepIndex == 2) {
            boolean isPassValid = !password.getText().isEmpty() && password.getText().equals(confirmPassword.getText());
            isValid = isPassValid && termsCheck.isSelected();
            confirmPassword.setStyle(getValidationStyle(isPassValid || confirmPassword.getText().isEmpty()));
        }

        if (currentStepIndex == steps.size() - 1) {
            registerBtn.setDisable(!isValid);
        } else {
            nextBtn.setDisable(!isValid);
        }
    }

    // ==========================================
    // THE ESSENTIAL 3-STEP BUILDERS
    // ==========================================

    private VBox createStep1() {
        VBox box = new VBox(20);
        box.getChildren().addAll(
            createSectionTitle("📌 Basic Identity", "Provide core business parameters."),
            createInputGroup("Shop / Studio Name *", shopName),
            createInputGroup("Owner / Weaver Legal Name *", ownerName),
            createInputGroup("Business Classification *", shopType)
        );
        return box;
    }

    private VBox createStep2() {
        VBox box = new VBox(20);
        box.getChildren().addAll(
            createSectionTitle("📍 Contact & Delivery Node", "Where should orders be shipped?"),
            createInputGroup("Full Operational Physical Address *", shopAddress),
            createInputGroup("10-Digit Secure Mobile Line *", mobile),
            createInputGroup("Business Email Address *", email)
        );
        return box;
    }

    private VBox createStep3() {
        VBox box = new VBox(20);
        box.getChildren().addAll(
            createSectionTitle("🔒 Security Configuration", "Setup your access password credentials."),
            createInputGroup("Create Password *", password),
            createInputGroup("Confirm Entry Password *", confirmPassword),
            new Region() {{ setPrefHeight(10); }},
            termsCheck
        );
        return box;
    }

    // ==========================================
    // SECURE FIRESTORE REGISTRATION CHANNEL
    // ==========================================

    private void handleRegistration(Label statusLabel, StackPane successOverlay) {
        String emailStr = email.getText().trim();
        String passStr = password.getText();
        String chosenShopType = shopType.getValue(); // Get the ComboBox selection cleanly
        
        statusLabel.setText("Processing registration secure protocols...");
        statusLabel.setTextFill(Color.web(ACCENT_COLOR));
        registerBtn.setDisable(true);

        new Thread(() -> {
            // 1. Authenticate Account Credentials through Firebase Auth Channel
            boolean authSuccess = APIController.signUpWithEmailAndPassword(emailStr, passStr);

            if (authSuccess) {
                // 2. Build model parameters mapping to what your backend expects
                shopmodel model = new shopmodel();
                model.setShopName(shopName.getText().trim());
                model.setOwnerName(ownerName.getText().trim());
                model.setAddress(shopAddress.getText().trim()); 
                model.setPhoneno(mobile.getText().trim()); 
                model.setEmail(emailStr);
                
                // ✅ FIXED: Store the business classification instead of duplicating the address
                model.setBusinessType(chosenShopType); 

                // 3. Save directly to Cloud Firestore collection fields
                boolean dbSuccess = controller.adduserrequest(model);

                try {
                    // Re-aligning the exact map keys for your Firestore Document
                    Map<String, Object> syncProfileMap = new HashMap<>();
                    syncProfileMap.put("email", emailStr);
                    syncProfileMap.put("shopName", shopName.getText().trim());
                    syncProfileMap.put("ownerName", ownerName.getText().trim());
                    syncProfileMap.put("address", shopAddress.getText().trim());
                    syncProfileMap.put("phoneno", mobile.getText().trim());
                    
                    // ✅ FIXED: Replaced "location" with the proper business category key
                    syncProfileMap.put("businessType", chosenShopType); 
                    
                    com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                    
                    // Note: Ensure your collection name matches exactly (e.g., "Shopkeeper" as seen in your image)
                    db.collection("Shopkeeper").document(emailStr).set(syncProfileMap).get();
                } catch (Exception ex) {
                    System.err.println("Firestore write error: " + ex.getMessage());
                }

                Platform.runLater(() -> {
                    if (dbSuccess) {
                        statusLabel.setText("");
                        successOverlay.setVisible(true);
                        FadeTransition ft = new FadeTransition(Duration.millis(300), successOverlay);
                        ft.setFromValue(0); ft.setToValue(1); ft.play();
                    } else {
                        statusLabel.setText("Database sync profile logging error.");
                        statusLabel.setTextFill(Color.web(ERROR_COLOR));
                        registerBtn.setDisable(false);
                    }
                });
            } else {
                Platform.runLater(() -> {
                    statusLabel.setText("Email already registered or network failure.");
                    statusLabel.setTextFill(Color.web(ERROR_COLOR));
                    registerBtn.setDisable(false);
                });
            }
        }).start();
    }

    // ==========================================
    // DYNAMIC DESIGN UI METHODS
    // ==========================================

    private void initializeFields() {
        shopName = createStyledTextField("e.g. Padvi Weaving Studios");
        ownerName = createStyledTextField("e.g. Prabhat Padvi");
        
        shopType = new ComboBox<>();
        shopType.getItems().addAll("Grocery Store", "Handmade & Handloom Weaving", "Pharmacy", "Electronics", "Hardware");
        shopType.setPromptText("Select Business Class Category");
        shopType.setMaxWidth(Double.MAX_VALUE);
        shopType.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-padding: 8; -fx-font-size: 14px;");

        shopAddress = createStyledTextField("e.g. Sector 4, Ambegaon Campus, Pune, Maharashtra");
        mobile = createStyledTextField("Enter 10-digit primary phone line");
        email = createStyledTextField("store@nukkaddrop.com");
        
        password = createStyledPasswordField("Create secure password account key");
        confirmPassword = createStyledPasswordField("Re-type password account key");

        termsCheck = createCheckbox("I agree to terms of business logistics agreements");

        // Real-Time Listener Triggers
        shopName.textProperty().addListener(e -> validateCurrentStep());
        ownerName.textProperty().addListener(e -> validateCurrentStep());
        shopType.valueProperty().addListener(e -> validateCurrentStep());
        shopAddress.textProperty().addListener(e -> validateCurrentStep());
        email.textProperty().addListener(e -> validateCurrentStep());
        password.textProperty().addListener(e -> validateCurrentStep());
        confirmPassword.textProperty().addListener(e -> validateCurrentStep());
        termsCheck.selectedProperty().addListener(e -> validateCurrentStep());
        
        mobile.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d{0,10}")) mobile.setText(oldV);
            validateCurrentStep();
        });
    }

    private TextField createStyledTextField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px; -fx-text-fill: #0f172a;");
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if(newV) tf.setStyle("-fx-background-color: #ffffff; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.15), 10, 0, 0, 0);");
            else { tf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px;"); validateCurrentStep(); }
        });
        return tf;
    }

    private PasswordField createStyledPasswordField(String prompt) {
        PasswordField pf = new PasswordField();
        pf.setPromptText(prompt);
        pf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px;");
        pf.focusedProperty().addListener((obs, oldV, newV) -> {
            if(newV) pf.setStyle("-fx-background-color: #ffffff; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.15), 10, 0, 0, 0);");
            else { pf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px;"); validateCurrentStep(); }
        });
        return pf;
    }

    private String getValidationStyle(boolean isValid) {
        return isValid ? 
            "-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px;" : 
            "-fx-background-color: #fef2f2; -fx-border-color: " + ERROR_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12 15; -fx-font-size: 14px;";
    }

    private VBox createInputGroup(String labelStr, Control field) {
        Text label = new Text(labelStr);
        label.setFont(Font.font("System", FontWeight.BOLD, 13));
        label.setFill(Color.web("#475569"));
        VBox box = new VBox(6, label, field);
        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    private VBox createSectionTitle(String title, String sub) {
        Text t = new Text(title); t.setFont(Font.font("System", FontWeight.BOLD, 18)); t.setFill(Color.web("#0f172a"));
        Text s = new Text(sub); s.setFont(Font.font("System", 13)); s.setFill(Color.web("#64748b"));
        return new VBox(4, t, s);
    }

    private HBox createStepIndicator() {
        HBox box = new HBox(12);
        box.setAlignment(Pos.CENTER);
        for (int i = 0; i < 3; i++) { // Dropped indicators bar size down to 3 cleanly
            Circle c = new Circle(4, i == 0 ? Color.web(ACCENT_COLOR) : Color.web("#e2e8f0"));
            stepIndicators.add(c);
            box.getChildren().add(c);
        }
        return box;
    }

    private CheckBox createCheckbox(String text) {
        CheckBox cb = new CheckBox(text);
        cb.setStyle("-fx-font-family: System; -fx-font-size: 13px; -fx-text-fill: #334155; -fx-cursor: hand;");
        return cb;
    }

    private void stylePrimaryButton(Button btn) {
        btn.setPrefHeight(45);
        btn.setPadding(new Insets(0, 30, 0, 30));
        String normal = "-fx-background-color: linear-gradient(to right, #0072ff, #00c6ff); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 6; -fx-cursor: hand;";
        String hover = "-fx-background-color: linear-gradient(to right, #005bcf, #00a4e6); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 6; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.3), 10, 0, 0, 4);";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(normal));
    }

    private void addHoverScale(Button btn) {
        ScaleTransition stIn = new ScaleTransition(Duration.millis(100), btn);
        stIn.setToX(1.03); stIn.setToY(1.03);
        ScaleTransition stOut = new ScaleTransition(Duration.millis(100), btn);
        stOut.setToX(1.0); stOut.setToY(1.0);
        btn.setOnMouseEntered(e -> stIn.play());
        btn.setOnMouseExited(e -> stOut.play());
    }

    private StackPane createSuccessOverlay() {
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(15, 23, 42, 0.85);");
        overlay.setVisible(false);

        VBox popup = new VBox(20);
        popup.setAlignment(Pos.CENTER);
        popup.setMaxSize(460, 360);
        popup.setPadding(new Insets(40));
        popup.setStyle("-fx-background-color: white; -fx-background-radius: 16px;");
        popup.setEffect(new DropShadow(40, Color.color(0,0,0,0.3)));

        Circle successCircle = new Circle(35, Color.web(SUCCESS_COLOR));
        Text check = new Text("✔"); check.setFont(Font.font("System", FontWeight.BOLD, 36)); check.setFill(Color.WHITE);
        StackPane iconBox = new StackPane(successCircle, check);

        Text msg = new Text("Profile Initialized!");
        msg.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        msg.setFill(Color.web("#0f172a"));

        Text subMsg = new Text("Your shop data profile has been committed to Firestore channels successfully.");
        subMsg.setFont(Font.font("System", 14)); subMsg.setFill(Color.web("#64748b"));
        subMsg.setTextAlignment(javafx.scene.text.TextAlignment.CENTER); subMsg.setWrappingWidth(320);

        Button loginBtn = new Button("Go to Dashboard →");
        stylePrimaryButton(loginBtn);
        loginBtn.setPrefWidth(220);
        loginBtn.setOnAction(e -> {
            welcomePage login = new welcomePage();
            login.start(primaryStage);
        });

        popup.getChildren().addAll(iconBox, msg, subMsg, new Region(){{setPrefHeight(5);}}, loginBtn);
        overlay.getChildren().add(popup);
        return overlay;
    }

    private String createScrollStyle() {
        return "data:text/css," +
               ".scroll-pane > .viewport { -fx-background-color: transparent; } " +
               ".scroll-pane { -fx-background-color: transparent; } " +
               ".scroll-bar:horizontal, .scroll-bar:vertical { -fx-opacity: 0; }";
    }
}