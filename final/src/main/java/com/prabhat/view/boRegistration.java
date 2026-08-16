package com.prabhat.view;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.controller.APIController;
import com.prabhat.controller.busscontroller;
import com.prabhat.model.BusinessOwnerDataAd;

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

public class boRegistration {

    private final busscontroller controller = new busscontroller();
    private Stage primaryStage;

    // --- Core Critical Form Fields ---
    private TextField companyName, ownerName, shopAddress, mobile, email;
    private PasswordField password, confirmPassword;
    private ComboBox<String> businessType;
    private CheckBox termsCheck;

    // ✅ NEW FIELD: Field container to record custom inputs when 'Other' is picked
    private TextField customBusinessTypeField;
    private VBox step1FormStack; 

    // --- Multi-Step Variables ---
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

        // --- ROOT SPLIT LAYOUT ---
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #0f172a;");

        // ==========================================
        // LEFT SIDE: PLATFORM BRANDING PANEL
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
        
        Text tagline = new Text("Smart B2B Delivery Platform.\nSupply your wholesale goods locally.");
        tagline.setFont(Font.font("System", 18));
        tagline.setFill(Color.web("#e0e7ff"));
        tagline.setLineSpacing(5);

        brandingContent.getChildren().addAll(logo, tagline);
        leftPanel.getChildren().addAll(backBtn, new Region() {{ VBox.setVgrow(this, Priority.ALWAYS); }}, brandingContent, new Region() {{ VBox.setVgrow(this, Priority.ALWAYS); }});

        // ==========================================
        // RIGHT SIDE: CLEAN GLASS CARD FORM PANEL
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

        // Header Section
        VBox headerBox = new VBox(12);
        headerBox.setAlignment(Pos.CENTER);
        Text title = new Text("Business Owner Account Setup");
        title.setFont(Font.font("System", FontWeight.BOLD, 26));
        title.setFill(Color.web("#0f172a"));
        HBox stepIndicatorBox = createStepIndicator();
        headerBox.getChildren().addAll(title, stepIndicatorBox);

        // Initialize Fields properties
        initializeFields();

        // Build 3 Core Essential Setup Steps
        StackPane stepsWrapper = new StackPane();
        steps.add(createStep1());
        steps.add(createStep2());
        steps.add(createStep3());
        
        for (VBox step : steps) {
            step.setVisible(false);
            stepsWrapper.getChildren().add(step);
        }
        steps.get(0).setVisible(true);

        // Footer Navigation Bar Controls
        HBox navBox = new HBox(20);
        navBox.setAlignment(Pos.CENTER_RIGHT);
        navBox.setPadding(new Insets(15, 0, 0, 0));

        prevBtn = new Button("Back");
        prevBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-font-weight: bold; -fx-cursor: hand; -fx-font-size: 15px;");
        prevBtn.setVisible(false);

        nextBtn = new Button("Continue →");
        stylePrimaryButton(nextBtn);
        nextBtn.setDisable(true);

        registerBtn = new Button("Complete Account Setup ✔");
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
            boolean isComboSelected = businessType.getValue() != null;
            if (isComboSelected && businessType.getValue().equals("Other")) {
                // If 'Other' is checked, make sure the custom text input isn't blank
                isValid = !companyName.getText().trim().isEmpty() && !ownerName.getText().trim().isEmpty() && !customBusinessTypeField.getText().trim().isEmpty();
            } else {
                isValid = !companyName.getText().trim().isEmpty() && !ownerName.getText().trim().isEmpty() && isComboSelected;
            }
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
    // ESSENTIAL 3-STEP SCREEN FORM CONSTRUCTORS
    // ==========================================

    private VBox createStep1() {
        step1FormStack = new VBox(20);
        step1FormStack.getChildren().addAll(
            createSectionTitle("📌 Corporate Identity", "Tell us about your trading company."),
            createInputGroup("Company / Enterprise Name *", companyName),
            createInputGroup("Owner Full Legal Name *", ownerName),
            createInputGroup("Supply Business Type *", businessType)
        );
        return step1FormStack;
    }

    private VBox createStep2() {
        VBox box = new VBox(20);
        box.getChildren().addAll(
            createSectionTitle("📍 Base Operations Warehouse Location", "Where should distribution lines pick up stock?"),
            createInputGroup("Full Operational Warehouse Address *", shopAddress),
            createInputGroup("10-Digit Primary Mobile Number *", mobile),
            createInputGroup("Corporate Email Address *", email)
        );
        return box;
    }

    private VBox createStep3() {
        VBox box = new VBox(20);
        box.getChildren().addAll(
            createSectionTitle("🔒 Security Protocols", "Configure your dashboard gate credentials."),
            createInputGroup("Create Access Password *", password),
            createInputGroup("Confirm Dashboard Password *", confirmPassword),
            new Region() {{ setPrefHeight(10); }},
            termsCheck
        );
        return box;
    }

    // ==========================================
    // SECURE CLOUD FIRESTORE LOGIC
    // ==========================================

    private void handleRegistration(Label statusLabel, StackPane successOverlay) {
        String emailStr = email.getText().trim();
        String passStr = password.getText();
        
        // ✅ FIXED: Determine if we should parse the ComboBox string or the custom manual text input field
        String finalBizType = businessType.getValue();
        if (finalBizType != null && finalBizType.equals("Other")) {
            finalBizType = customBusinessTypeField.getText().trim();
        }
        
        final String chosenBizType = finalBizType;
        statusLabel.setText("Deploying server verification handshakes...");
        statusLabel.setTextFill(Color.web(ACCENT_COLOR));
        registerBtn.setDisable(true);

        new Thread(() -> {
            // 1. Authenticate credentials inside Firebase Auth Engine
            boolean authSuccess = APIController.signUpWithEmailAndPassword(emailStr, passStr);

            if (authSuccess) {
                // 2. Map standard objects natively to what your existing data controller expects
                BusinessOwnerDataAd model = new BusinessOwnerDataAd();
                model.setCompanyName(companyName.getText().trim());
                model.setOwnerName(ownerName.getText().trim());
                model.setAddress(shopAddress.getText().trim()); 
                model.setContact(mobile.getText().trim()); 
                model.setEmail(emailStr);

                // 3. Save directly to your active custom core data controller class
                boolean dbSuccess = controller.adduserrequest(model);

                // 4. Force strict synchronous data mapping direct to your "BusinessOwner" collection node path
                try {
                    Map<String, Object> serverSyncMap = new HashMap<>();
                    serverSyncMap.put("email", emailStr);
                    serverSyncMap.put("companyName", companyName.getText().trim());
                    serverSyncMap.put("ownerName", ownerName.getText().trim());
                    serverSyncMap.put("address", shopAddress.getText().trim());
                    serverSyncMap.put("contact", mobile.getText().trim());
                    serverSyncMap.put("businessType", chosenBizType);
                    
                    com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                    db.collection("BusinessOwner").document(emailStr).set(serverSyncMap).get();
                } catch (Exception ex) {
                    System.err.println("Firebase fallback sync dropped: " + ex.getMessage());
                }

                Platform.runLater(() -> {
                    if (dbSuccess) {
                        statusLabel.setText("");
                        successOverlay.setVisible(true);
                        FadeTransition ft = new FadeTransition(Duration.millis(300), successOverlay);
                        ft.setFromValue(0); ft.setToValue(1); ft.play();
                    } else {
                        statusLabel.setText("Database cluster synchronization error.");
                        statusLabel.setTextFill(Color.web(ERROR_COLOR));
                        registerBtn.setDisable(false);
                    }
                });
            } else {
                Platform.runLater(() -> {
                    statusLabel.setText("Corporate email already registered or connection dropped.");
                    statusLabel.setTextFill(Color.web(ERROR_COLOR));
                    registerBtn.setDisable(false);
                });
            }
        }).start();
    }

    // ==========================================
    // DESIGN LAYOUT COMPONENT CONSTRUCTORS
    // ==========================================

    private void initializeFields() {
        companyName = createStyledTextField("e.g. Padvi Manufacturing Hubs");
        ownerName = createStyledTextField("e.g. Prabhat Arun Padvi");
        
        // Custom text field initialization (hidden by default)
        customBusinessTypeField = createStyledTextField("Specify your custom business type...");
        VBox customInputGroup = createInputGroup("Custom Business Classification *", customBusinessTypeField);
        
        businessType = new ComboBox<>();
        // ✅ UPDATED: Appended the custom "Other" hook item row cleanly
        businessType.getItems().addAll("Retail Supplier", "Wholesale Distribution", "Artisan Loom Mill", "Manufacturing Plant", "Other");
        businessType.setPromptText("Select Operational Category");
        businessType.setMaxWidth(Double.MAX_VALUE);
        businessType.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-padding: 8; -fx-font-size: 14px;");

        // ✅ NEW EVENT LISTENER: Monitors selection to dynamically toggle the text field
        businessType.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null && newValue.equals("Other")) {
                if (!step1FormStack.getChildren().contains(customInputGroup)) {
                    step1FormStack.getChildren().add(customInputGroup); // Adds textfield smoothly
                }
            } else {
                step1FormStack.getChildren().remove(customInputGroup); // Removes textfield if another option is chosen
                customBusinessTypeField.clear();
            }
            validateCurrentStep();
        });

        shopAddress = createStyledTextField("e.g. Phase 2, Industrial Logistics Zone, Pune, MH");
        mobile = createStyledTextField("Enter 10-digit mobile phone line");
        email = createStyledTextField("operations@domain.com");
        
        password = createStyledPasswordField("Configure unique security key");
        confirmPassword = createStyledPasswordField("Re-verify security key");

        termsCheck = createCheckbox("I assent to standard platform B2B commercial distribution policies");

        // Action Property Change Listeners
        companyName.textProperty().addListener(e -> validateCurrentStep());
        ownerName.textProperty().addListener(e -> validateCurrentStep());
        customBusinessTypeField.textProperty().addListener(e -> validateCurrentStep());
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
        for (int i = 0; i < 3; i++) { 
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

        Text msg = new Text("Corporate Hub Initialized!");
        msg.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 24));
        msg.setFill(Color.web("#0f172a"));

        Text subMsg = new Text("Your enterprise data structures have been successfully registered inside our core network clusters.");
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