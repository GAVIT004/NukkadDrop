package com.prabhat.view;

import com.prabhat.controller.APIControllerSignIn;
import com.prabhat.dao.AdminDAO;
import com.prabhat.dao.bussdao;
import com.prabhat.dao.delivarydao;
import com.prabhat.dao.shopdao;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class welcomePage extends Application {

    public static String userEmail;
    private Stage primaryStage;
    private final APIControllerSignIn signInController = new APIControllerSignIn();

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        Parent root = createScene(stage);
        Scene welcomeScene = new Scene(root, 1550, 800);
        stage.setScene(welcomeScene);
        stage.setTitle("NukkadDrop - Unified Login");
        stage.show();
    }

    public Parent createScene(Stage mainStage) {
        this.primaryStage = mainStage;

        // --- LEFT PANE: BRANDING & GRADIENT ---
        VBox leftPane = new VBox(20);
        leftPane.setAlignment(Pos.CENTER);
        leftPane.setPrefWidth(600);
        leftPane.setStyle("-fx-background-color: linear-gradient(to bottom right, #1a2a6c, #11998e, #38ef7d);");
        
        Text brandName = new Text("NukkadDrop");
        brandName.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        brandName.setFill(Color.WHITE);
        
        Text tagline = new Text("Empowering Local Commerce");
        tagline.setFont(Font.font("Arial", 20));
        tagline.setFill(Color.WHITE);
        
        VBox features = new VBox(15);
        features.setAlignment(Pos.CENTER);
        String[] featureList = {"🚀 Fast & Reliable Deliveries", "🏪 Connect with Local Shops", "📈 Grow Your Business"};
        for (String f : featureList) {
            Text fText = new Text(f);
            fText.setFont(Font.font("Arial", 16));
            fText.setFill(Color.WHITE);
            features.getChildren().add(fText);
        }
        
        leftPane.getChildren().addAll(brandName, tagline, new Text(""), features); 

        // --- RIGHT PANE: LOGIN FORM ---
        VBox rightPane = new VBox();
        rightPane.setAlignment(Pos.CENTER);
        rightPane.setPrefWidth(950);
        rightPane.setStyle("-fx-background-color: #F4F7F6;");

        // Form Card Layout
        VBox loginCard = new VBox(20);
        loginCard.setPadding(new Insets(50, 40, 50, 40));
        loginCard.setMaxWidth(450);
        loginCard.setStyle("-fx-background-color: white; -fx-background-radius: 15;");
        
        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.color(0, 0, 0, 0.1));
        shadow.setRadius(20);
        shadow.setOffsetY(10);
        loginCard.setEffect(shadow);

        // Headings
        VBox headerBox = new VBox(5);
        headerBox.setAlignment(Pos.CENTER_LEFT);
        Text welcomeText = new Text("Welcome Back");
        welcomeText.setFont(Font.font("System", FontWeight.BOLD, 28));
        welcomeText.setFill(Color.web("#333333"));
        Text subText = new Text("Login to continue to NukkadDrop");
        subText.setFont(Font.font("System", 14));
        subText.setFill(Color.GRAY);
        headerBox.getChildren().addAll(welcomeText, subText);

        // Input Fields Styling
        String fieldStyle = "-fx-background-color: #F9F9F9; -fx-border-color: #E0E0E0; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;";
        String fieldFocusStyle = "-fx-background-color: white; -fx-border-color: #11998e; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10;";
        
        TextField emailField = new TextField();
        emailField.setPromptText("Enter Email Address");
        emailField.setStyle(fieldStyle);
        emailField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            emailField.setStyle(newVal ? fieldFocusStyle : fieldStyle);
        });

        // Password Fields Wrapper
        PasswordField passField = new PasswordField();
        passField.setPromptText("Enter Password");
        passField.setStyle(fieldStyle);
        
        TextField passTextField = new TextField();
        passTextField.setPromptText("Enter Password");
        passTextField.setStyle(fieldStyle);
        passTextField.setManaged(false);
        passTextField.setVisible(false);
        
        passTextField.textProperty().bindBidirectional(passField.textProperty());
        passField.focusedProperty().addListener((obs, oldVal, newVal) -> passField.setStyle(newVal ? fieldFocusStyle : fieldStyle));
        passTextField.focusedProperty().addListener((obs, oldVal, newVal) -> passTextField.setStyle(newVal ? fieldFocusStyle : fieldStyle));

        StackPane passwordPane = new StackPane(passField, passTextField);

        // Options Row
        HBox passOptions = new HBox();
        passOptions.setAlignment(Pos.CENTER_LEFT);
        CheckBox showPassCheck = new CheckBox("Show Password");
        showPassCheck.setTextFill(Color.GRAY);
        showPassCheck.selectedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                passTextField.setManaged(true); passTextField.setVisible(true);
                passField.setManaged(false); passField.setVisible(false);
            } else {
                passTextField.setManaged(false); passTextField.setVisible(false);
                passField.setManaged(true); passField.setVisible(true);
            }
        });

        Hyperlink forgotPass = new Hyperlink("Forgot Password?");
        forgotPass.setTextFill(Color.web("#11998e"));
        passOptions.getChildren().addAll(showPassCheck, forgotPass);

        // Action Button
        Button loginBtn = new Button("Sign In");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setPrefHeight(45);
        String btnNormal = "-fx-background-color: linear-gradient(to right, #11998e, #38ef7d); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-size: 14px;";
        String btnHover = "-fx-background-color: linear-gradient(to right, #0e8379, #31d870); -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 8; -fx-cursor: hand; -fx-font-size: 14px;";
        loginBtn.setStyle(btnNormal);
        loginBtn.setOnMouseEntered(e -> loginBtn.setStyle(btnHover));
        loginBtn.setOnMouseExited(e -> loginBtn.setStyle(btnNormal));

        // Signup Linking
        HBox signUpBox = new HBox(5);
        signUpBox.setAlignment(Pos.CENTER);
        Text noAccountTxt = new Text("Don't have an account?");
        noAccountTxt.setFill(Color.GRAY);
        Hyperlink signUpLink = new Hyperlink("Sign Up");
        signUpLink.setTextFill(Color.web("#1a2a6c"));
        signUpLink.setFont(Font.font("System", FontWeight.BOLD, 12));
        signUpBox.getChildren().addAll(noAccountTxt, signUpLink);
        
        signUpLink.setOnAction(e -> {
            selectrolePage rolePage = new selectrolePage();
            rolePage.start(primaryStage);
        });

        Label statusLabel = new Label();
        statusLabel.setTextFill(Color.RED);
        statusLabel.setWrapText(true);
        statusLabel.setAlignment(Pos.CENTER);
        statusLabel.setMaxWidth(Double.MAX_VALUE);

        // Bind Action Hook
        loginBtn.setOnAction(e -> handleLogin(emailField.getText(), passField.getText(), statusLabel));

        // Decorative Lines
        HBox divider = new HBox(10);
        divider.setAlignment(Pos.CENTER);
        Line leftLine = new Line(0, 0, 150, 0); leftLine.setStroke(Color.LIGHTGRAY);
        Label orLabel = new Label("OR"); orLabel.setTextFill(Color.GRAY);
        Line rightLine = new Line(0, 0, 150, 0); rightLine.setStroke(Color.LIGHTGRAY);
        divider.getChildren().addAll(leftLine, orLabel, rightLine);

        // Social Connections
        Button googleBtn = createSocialButton("Continue with Google", "-fx-background-color: white; -fx-border-color: #ddd; -fx-text-fill: #333;");
        Button fbBtn = createSocialButton("Continue with Facebook", "-fx-background-color: #1877F2; -fx-text-fill: white;");
        Button mobileBtn = createSocialButton("Login with Mobile Number", "-fx-background-color: linear-gradient(to right, #f12711, #f5af19); -fx-text-fill: white;");

        googleBtn.setOnAction(e -> statusLabel.setText("Google Login feature coming soon..."));
        fbBtn.setOnAction(e -> statusLabel.setText("Facebook Login feature coming soon..."));
        mobileBtn.setOnAction(e -> statusLabel.setText("Mobile Login feature coming soon..."));

        loginCard.getChildren().addAll(
                headerBox, 
                new Label("Email"), emailField, 
                new Label("Password"), passwordPane, 
                passOptions, 
                loginBtn, 
                statusLabel,
                signUpBox,
                divider,
                googleBtn, fbBtn, mobileBtn
        );

        rightPane.getChildren().add(loginCard);

        HBox mainLayout = new HBox(leftPane, rightPane);
        HBox.setHgrow(rightPane, Priority.ALWAYS); 

        return mainLayout;
    }

    private Button createSocialButton(String text, String style) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setPrefHeight(40);
        btn.setStyle(style + " -fx-font-weight: bold; -fx-background-radius: 8; -fx-border-radius: 8; -fx-cursor: hand;");
        btn.setOnMouseEntered(e -> {
            btn.setScaleX(1.02);
            btn.setScaleY(1.02);
        });
        btn.setOnMouseExited(e -> {
            btn.setScaleX(1.0);
            btn.setScaleY(1.0);
        });
        return btn;
    }

    private void handleLogin(String email, String pass, Label status) {
        if (email.isEmpty() || pass.isEmpty()) {
            status.setText("Email and Password are required");
            return;
        }

        status.setTextFill(Color.web("#11998e")); 
        status.setText("Logging in...");

        new Thread(() -> {
            try {
                boolean authenticated = signInController.signInWithEmailAndPassword(email, pass);
                
                if (authenticated) {
                    userEmail = email; 
                    detectRoleAndRedirect(email, status);
                } else {
                    Platform.runLater(() -> {
                        status.setTextFill(Color.RED);
                        status.setText("❌ Invalid Credentials. Try again.");
                    });
                }
            } catch (Exception ex) {
                Platform.runLater(() -> {
                    status.setTextFill(Color.RED);
                    status.setText("Error: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void detectRoleAndRedirect(String email, Label status) {
    String normalizedEmail = email.trim().toLowerCase();
    
    try {
        bussdao bDao = new bussdao();
        delivarydao dDao = new delivarydao();
        shopdao sDao = new shopdao();
        AdminDAO aDao = new AdminDAO(); // Add this line

        boolean isOwner = bDao.isBusinessOwner(normalizedEmail);
        boolean isPartner = dDao.isDeliveryPartner(normalizedEmail);
        boolean isShop = sDao.isShopkeeper(normalizedEmail);
        boolean isAdmin = aDao.isAdmin(normalizedEmail); // Add this check

        if (isAdmin) {
    Platform.runLater(() -> {
        primaryStage.getScene().setRoot(new HomePageAd().createScene(primaryStage));
    });
}
        else if (isOwner) {
            Platform.runLater(() -> primaryStage.getScene().setRoot(new ProductInventoryPage().createScene(primaryStage)));
        } 
        else if (isPartner) {
            Platform.runLater(() -> primaryStage.getScene().setRoot(new WelcomePage_DP().showMain(primaryStage)));
        } 
        else if (isShop) {
            Platform.runLater(() -> new homepage().show(primaryStage));
        } 
        else {
            Platform.runLater(() -> {
                status.setTextFill(Color.ORANGE);
                status.setText("⚠️ Account verified, but no profile found in DB.");
            });
        }
    } catch (Exception e) {
        e.printStackTrace();
        Platform.runLater(() -> {
            status.setTextFill(Color.RED);
            status.setText("System error: " + e.getMessage());
        });
    }
}

    public static void main(String[] args) {
        launch(args);
    }
}