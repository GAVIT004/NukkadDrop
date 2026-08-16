package com.prabhat.view;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.dao.delivarydao;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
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
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

public class dpRegistration {

    private final delivarydao delDao = new delivarydao();
    private Stage primaryStage;
    private static final String BUCKET = "superx-8132e.firebasestorage.app";
    private String LicenseUrl = null;

    private TextField usernameField, emailField, mobileField, addressField, cityField, stateField, pincodeField;
    private TextField vehicleNoField, dlNoField, workingHoursField, preferredAreaField;
    private PasswordField passwordField, confirmPasswordField;
    private ComboBox<String> vehicleTypeBox;
    private Label licenseStatusLabel;

    private int currentStepIndex = 0;
    private final List<VBox> steps = new ArrayList<>();
    private Button nextBtn, prevBtn, registerBtn;
    private Text stepIndicatorText;
    private Rectangle progressFill;
    private final double PROGRESS_MAX_WIDTH = 400.0;
    private final String[] stepTitles = {"Basic Info", "Address", "Vehicle Details", "Documents", "Profile & Settings"};

    public Parent createContent(Stage stage) {
        this.primaryStage = stage;
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #0f172a;");

        // LEFT PANEL (Branding)
        VBox leftPanel = new VBox(30);
        leftPanel.setPrefWidth(550);
        leftPanel.setPadding(new Insets(60));
        leftPanel.setStyle("-fx-background-color: linear-gradient(to bottom right, #022c22, #10b981);");
        Text logo = new Text("NukkadDrop");
        logo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 48));
        logo.setFill(Color.WHITE);
        leftPanel.getChildren().addAll(logo, new Text("Join the Fleet.\nDeliver smiles locally.") {{ setFill(Color.web("#d1fae5")); setFont(Font.font("Arial", 22)); }});

        // RIGHT PANEL
        StackPane rightPanel = new StackPane();
        HBox.setHgrow(rightPanel, Priority.ALWAYS);
        rightPanel.setStyle("-fx-background-color: linear-gradient(to bottom right, #f8fafc, #f1f5f9);");

        VBox formContainer = new VBox(35);
        formContainer.setMaxWidth(680);
        formContainer.setPadding(new Insets(40, 60, 40, 60));
        formContainer.setStyle("-fx-background-color: white; -fx-background-radius: 24; -fx-border-color: #e2e8f0; -fx-border-radius: 24;");
        formContainer.setEffect(new DropShadow(50, Color.color(0, 0, 0, 0.06)));

        VBox headerBox = new VBox(10);
        stepIndicatorText = new Text("Step 1 of 5 – Basic Info");
        stepIndicatorText.setFill(Color.web("#10b981"));
        progressFill = new Rectangle(80, 6, Color.web("#10b981"));
        headerBox.getChildren().addAll(new Text("Rider Registration") {{ setFont(Font.font("Arial", FontWeight.BOLD, 32)); }}, stepIndicatorText, new StackPane(new Rectangle(PROGRESS_MAX_WIDTH, 6, Color.web("#e2e8f0")) {{ setArcWidth(6); setArcHeight(6); }}, progressFill));

        initializeFields();
        steps.add(createStep1()); steps.add(createStep2()); steps.add(createStep3()); steps.add(createStep4()); steps.add(createStep5());
        StackPane stepsWrapper = new StackPane();
        steps.forEach(s -> { s.setVisible(false); stepsWrapper.getChildren().add(s); });
        steps.get(0).setVisible(true);

        HBox navBox = new HBox(20);
        navBox.setAlignment(Pos.CENTER_RIGHT);
        prevBtn = new Button("← Back");
        prevBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-font-weight: bold; -fx-cursor: hand;");
        nextBtn = new Button("Continue →"); stylePrimaryButton(nextBtn);
        registerBtn = new Button("Complete Registration"); stylePrimaryButton(registerBtn);
        registerBtn.setVisible(false);
        
        prevBtn.setOnAction(e -> navigateSteps(-1));
        nextBtn.setOnAction(e -> navigateSteps(1));
        registerBtn.setOnAction(e -> handleRegistration());

        navBox.getChildren().addAll(new Region() {{ HBox.setHgrow(this, Priority.ALWAYS); }}, prevBtn, nextBtn, registerBtn);
        formContainer.getChildren().addAll(headerBox, stepsWrapper, navBox);
        rightPanel.getChildren().add(new ScrollPane(new StackPane(formContainer)) {{ setFitToWidth(true); setStyle("-fx-background: transparent; -fx-background-color: transparent;"); }});
        splitLayout.getChildren().addAll(leftPanel, rightPanel);
        return splitLayout;
    }

    private void initializeFields() {
        usernameField = createStyledTextField("Full Name");
        emailField = createStyledTextField("Email Address");
        mobileField = createStyledTextField("10-digit mobile");
        passwordField = createStyledPasswordField("Password");
        confirmPasswordField = createStyledPasswordField("Confirm Password");
        addressField = createStyledTextField("House/Street Name");
        cityField = createStyledTextField("City");
        stateField = createStyledTextField("State");
        pincodeField = createStyledTextField("Pincode");
        vehicleTypeBox = new ComboBox<>() {{ getItems().addAll("Bike", "Scooter", "Electric Cycle"); setPromptText("Select Vehicle"); setMaxWidth(Double.MAX_VALUE); setStyle("-fx-background-color: #f8fafc; -fx-padding: 8;"); }};
        vehicleNoField = createStyledTextField("Vehicle Number");
        dlNoField = createStyledTextField("License Number");
        workingHoursField = createStyledTextField("e.g. 9 AM - 6 PM");
        preferredAreaField = createStyledTextField("e.g. Area Name");
        licenseStatusLabel = new Label("No license selected.");
    }

    private VBox createStep1() { return new VBox(20, createSectionTitle("Basic Info", "Enter account details"), createRow(createInputGroup("Username", usernameField), createInputGroup("Mobile", mobileField)), createInputGroup("Email", emailField), createRow(createInputGroup("Password", passwordField), createInputGroup("Confirm", confirmPasswordField))); }
    private VBox createStep2() { return new VBox(20, createSectionTitle("Address", "Delivery zone details"), createInputGroup("Address", addressField), createRow(createInputGroup("City", cityField), createInputGroup("State", stateField)), createInputGroup("Pincode", pincodeField)); }
    private VBox createStep3() { return new VBox(20, createSectionTitle("Vehicle", "Ride information"), createInputGroup("Type", vehicleTypeBox), createRow(createInputGroup("Number", vehicleNoField), createInputGroup("License", dlNoField))); }
    
    private VBox createStep4() { 
        Button uploadBtn = new Button("📄 Upload License");
        uploadBtn.setStyle("-fx-background-color: #f1f5f9; -fx-padding: 10 20; -fx-cursor: hand;");
        uploadBtn.setOnAction(e -> {
            File file = new FileChooser().showOpenDialog(primaryStage);
            if (file != null) {
                licenseStatusLabel.setText("Uploading...");
                new Thread(() -> {
                    String url = uploadToFirebase(file, "licenses/" + System.currentTimeMillis());
                    Platform.runLater(() -> { 
                        LicenseUrl = url; 
                        licenseStatusLabel.setText(url != null ? "✅ License Uploaded Successfully" : "❌ Upload Failed, please retry.");
                        licenseStatusLabel.setTextFill(url != null ? Color.web("#10b981") : Color.RED);
                    });
                }).start();
            }
        });
        return new VBox(15, createSectionTitle("Documents", "Verify your identity"), uploadBtn, licenseStatusLabel); 
    }
    
    private VBox createStep5() { return new VBox(20, createSectionTitle("Profile", "Set availability"), createRow(createInputGroup("Hours", workingHoursField), createInputGroup("Area", preferredAreaField))); }

    private void handleRegistration() {
        registerBtn.setDisable(true);
        registerBtn.setText("Registering...");
        Map<String, Object> data = new HashMap<>();
        data.put("username", usernameField.getText());
        data.put("email", emailField.getText());
        data.put("mobile", mobileField.getText());
        data.put("address", addressField.getText() + ", " + cityField.getText());
        data.put("vehicleType", vehicleTypeBox.getValue());
        data.put("vehicleNo", vehicleNoField.getText());
        data.put("dlNo", dlNoField.getText());
        data.put("licenseImgUrl", LicenseUrl);
        
        new Thread(() -> {
            try {
                delDao.addData(emailField.getText(), data);
                Platform.runLater(() -> new welcomePage().start(primaryStage));
            } catch (Exception e) { e.printStackTrace(); }
        }).start();
    }

    private void navigateSteps(int dir) {
        steps.get(currentStepIndex).setVisible(false);
        currentStepIndex += dir;
        steps.get(currentStepIndex).setVisible(true);
        updateStepUI();
    }

    private void updateStepUI() {
        prevBtn.setVisible(currentStepIndex > 0);
        boolean isLast = (currentStepIndex == steps.size() - 1);
        nextBtn.setVisible(!isLast);
        registerBtn.setVisible(isLast);
        stepIndicatorText.setText("Step " + (currentStepIndex + 1) + " of 5 – " + stepTitles[currentStepIndex]);
        double p = (double)(currentStepIndex + 1) / steps.size();
        new Timeline(new KeyFrame(Duration.millis(300), new KeyValue(progressFill.widthProperty(), PROGRESS_MAX_WIDTH * p))).play();
    }

    private void stylePrimaryButton(Button btn) { btn.setStyle("-fx-background-color: linear-gradient(to right, #10b981, #059669); -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30; -fx-background-radius: 8; -fx-cursor: hand;"); }
    private TextField createStyledTextField(String p) { return new TextField() {{ setPromptText(p); setStyle("-fx-background-color: #f8fafc; -fx-padding: 12; -fx-border-color: #cbd5e1; -fx-border-radius: 8;"); }}; }
    private PasswordField createStyledPasswordField(String p) { return new PasswordField() {{ setPromptText(p); setStyle("-fx-background-color: #f8fafc; -fx-padding: 12; -fx-border-color: #cbd5e1; -fx-border-radius: 8;"); }}; }
    private VBox createInputGroup(String l, Control f) { return new VBox(8, new Text(l) {{ setFont(Font.font("Arial", FontWeight.BOLD, 14)); }}, f); }
    private VBox createSectionTitle(String t, String s) { return new VBox(4, new Text(t) {{ setFont(Font.font("Arial", FontWeight.BOLD, 20)); }}, new Text(s) {{ setFill(Color.web("#64748b")); }}); }
    private HBox createRow(VBox l, VBox r) { return new HBox(24, l, r) {{ HBox.setHgrow(l, Priority.ALWAYS); HBox.setHgrow(r, Priority.ALWAYS); }}; }

    // ... (Your other methods like handleRegistration, navigateSteps, etc.)

    // REPLACE THE OLD VERSION WITH THIS ONE AT THE BOTTOM OF dpRegistration.java
    private String uploadToFirebase(File file, String path) {
        try {
            // Ensure path format is correct (e.g., "licenses/1718640000000")
            // We encode the path correctly for the Firebase API
            String encodedPath = URLEncoder.encode(path, "UTF-8");
            String urlStr = "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o?uploadType=media&name=" + encodedPath;

            HttpURLConnection conn = (HttpURLConnection) new URL(urlStr).openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            
            // Mandatory Content-Type
            String mimeType = Files.probeContentType(file.toPath());
            conn.setRequestProperty("Content-Type", mimeType != null ? mimeType : "application/octet-stream");

            try (OutputStream os = conn.getOutputStream(); FileInputStream fis = new FileInputStream(file)) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == 200 || responseCode == 201) {
                // Success: Construct public URL
                return "https://firebasestorage.googleapis.com/v0/b/" + BUCKET + "/o/" + encodedPath + "?alt=media";
            } else {
                System.err.println("Upload failed with response code: " + responseCode);
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
} // End of class
