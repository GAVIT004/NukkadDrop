package com.prabhat.view;

import com.prabhat.controller.APIController;
import com.prabhat.controller.APIControllerSignIn;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class welcomePage extends Application {

    public static String userEmail;
    String selectrole;
    private APIControllerSignIn signInController = new APIControllerSignIn();

    Scene welcomeScene, spiceSellerScene, planScene, paymentScene, homeScene;
    Stage primaryStage;
    private final APIControllerSignIn controllerSignIN = new APIControllerSignIn();
    private final APIController loginController = new APIController();

    // Hardcoded credentials for different roles
    private static final String ADMIN_EMAIL = "prabhatpadvi@gmail.com";
    private static final String ADMIN_PASSWORD = "admin123";

    private static final String BUSINESS_OWNER_EMAIL = "adityagavit@gmail.com";
    private static final String BUSINESS_OWNER_PASSWORD = "bo123";

    private static final String DELIVERY_PARTNER_EMAIL = "prasadchede@gmail.com";
    private static final String DELIVERY_PARTNER_PASSWORD = "dp123";

    private static final String SHOPKEEPER_EMAIL = "vivekdesale@gmail.com";
    private static final String SHOPKEEPER_PASSWORD = "sk123";

    public void setSelectionRole(String selectrole) {
        this.selectrole = selectrole;
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        Parent root = createScene(stage);
        welcomeScene = new Scene(root, 1550, 800);
        stage.setScene(welcomeScene);
        stage.setTitle("NukkadDrop - Login");
        // REMOVED: stage.setFullScreen(true);
        stage.show();
    }

    public Parent createScene(Stage mainStage) {
        this.primaryStage = mainStage;

        // Top nav
        HBox navBar = new HBox(20);
        navBar.setPadding(new Insets(20));
        navBar.setStyle("-fx-background-color: #0D1F4B;");
        navBar.setAlignment(Pos.CENTER_RIGHT);

        Text title = new Text("NukkadDrop");
        title.setFill(Color.WHITE);
        title.setFont(Font.font("Arial", 24));

        Button featuresBtn = new Button("About Us");
        Button plansBtn = new Button("Plans");
        Button contactBtn = new Button("Contact Us");

        for (Button btn : new Button[] { featuresBtn, plansBtn, contactBtn }) {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-font-size: 14px;");
        }

        plansBtn.setOnAction(event -> {
            initializePlans();
            primaryStage.setScene(planScene);
        });

        // Fixed About Us button action
        featuresBtn.setOnAction(e -> {
            AboutUs featuresPage = new AboutUs();
            featuresPage.setMainWelcomeScene(welcomeScene); // Pass the main welcome scene
            Scene scene = new Scene(featuresPage.createAboutScene(primaryStage), 1550, 800);
            primaryStage.setScene(scene);
        });

        navBar.getChildren().addAll(title, featuresBtn, plansBtn, contactBtn);

        // Login content
        VBox loginContent = new VBox(15);
        loginContent.setPadding(new Insets(30));
        loginContent.setAlignment(Pos.CENTER_LEFT);
        loginContent.setStyle("-fx-background-color: rgba(255, 255, 255, 0.08); -fx-background-radius: 20;");

        Text desc = new Text(
                "From baskets to spices, we've got your shelves covered.\nShopkeepers' trusted B2B partner.");
        desc.setFill(Color.WHITE);
        desc.setFont(Font.font("Arial", 18));

        Text loginTitle = new Text("Login");
        loginTitle.setFill(Color.WHITE);
        loginTitle.setFont(Font.font("Arial", 40));
        loginTitle.setTranslateX(150);

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(400);
        usernameField.setStyle("-fx-background-radius: 10; -fx-background-color: #FFFFFF; -fx-font-size: 16px;");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(400);
        passwordField.setStyle("-fx-background-radius: 10; -fx-background-color: #FFFFFF; -fx-font-size: 16px;");

        Label resultLabel = new Label();

        Button loginBtn = new Button("Log In");
        loginBtn.setStyle(
                "-fx-background-color: #1E90FF; -fx-text-fill: white; -fx-background-radius: 10; -fx-font-size: 16px;");
        loginBtn.setPadding(new Insets(10, 20, 10, 20));
        loginBtn.setTranslateX(150);

        Label roleLabel = new Label();
        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();
            boolean success;

            if (user.equals(ADMIN_EMAIL)) {
                if (pass.equals(ADMIN_PASSWORD)) {
                    System.out.println("Login as Admin");
                    resultLabel.setText("Login Successful");
                    resultLabel.setTextFill(Color.BLUE);
                    HomePageAd.show(primaryStage);
                } else {
                    resultLabel.setText("Invalid password for admin");
                    resultLabel.setTextFill(Color.RED);
                }
            } else if (user.equals(BUSINESS_OWNER_EMAIL)) {
                if (pass.equals(BUSINESS_OWNER_PASSWORD)) {
                    System.out.println("Login as Business Owner");
                    resultLabel.setText("Login Successful");
                    resultLabel.setTextFill(Color.BLUE);
                    try {
                        homePage_bo businessOwnerPage = new homePage_bo();
                        Scene scene = new Scene(businessOwnerPage.createHomePage(primaryStage), 1550, 800);
                        primaryStage.setScene(scene);
                        primaryStage.setTitle("Business Owner Dashboard");
                        // REMOVED: primaryStage.setFullScreen(true);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        resultLabel.setText("Error loading Business Owner dashboard");
                        resultLabel.setTextFill(Color.RED);
                    }
                } else {
                    resultLabel.setText("Invalid password for business owner");
                    resultLabel.setTextFill(Color.RED);
                }
            } else if (user.equals(DELIVERY_PARTNER_EMAIL)) {
                if (pass.equals(DELIVERY_PARTNER_PASSWORD)) {
                    System.out.println("Login as Delivery Partner");
                    resultLabel.setText("Login Successful");
                    resultLabel.setTextFill(Color.BLUE);
                    try {
                        WelcomePage_DP deliveryPage = new WelcomePage_DP();
                        Scene scene = new Scene(deliveryPage.showMain(primaryStage), 1550, 800);
                        primaryStage.setScene(scene);
                        primaryStage.setTitle("Delivery Partner Dashboard");
                        // REMOVED: primaryStage.setFullScreen(true);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        resultLabel.setText("Error loading Delivery Partner dashboard");
                        resultLabel.setTextFill(Color.RED);
                    }
                } else {
                    resultLabel.setText("Invalid password for delivery partner");
                    resultLabel.setTextFill(Color.RED);
                }
            } else if (user.equals(SHOPKEEPER_EMAIL)) {
                if (pass.equals(SHOPKEEPER_PASSWORD)) {
                    System.out.println("Login as Shopkeeper");
                    resultLabel.setText("Login Successful");
                    resultLabel.setTextFill(Color.BLUE);
                    homepage.show(primaryStage);
                } else {
                    resultLabel.setText("Invalid password for shopkeeper");
                    resultLabel.setTextFill(Color.RED);
                }
            } else if ("Business_Owner".equals(selectrole)) {
                System.out.println("Login as Business Owner via Firebase");
                try {
                    success = signInController.signInWithEmailAndPassword(user, pass);
                    if (success) {
                        homePage_bo businessOwnerPage = new homePage_bo();
                        Scene scene = new Scene(businessOwnerPage.createHomePage(primaryStage), 1550, 800);
                        primaryStage.setScene(scene);
                        primaryStage.setTitle("Business Owner Dashboard");
                        // REMOVED: primaryStage.setFullScreen(true);
                    } else {
                        resultLabel.setText("Failed to Login");
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                    resultLabel.setText("Error loading dashboard");
                    resultLabel.setTextFill(Color.RED);
                }
            } else {
                resultLabel.setText("Invalid email or password");
                resultLabel.setTextFill(Color.RED);
            }
        });

        loginContent.getChildren().addAll(desc, loginTitle, usernameField, passwordField, loginBtn, resultLabel,
                roleLabel);

        VBox loginForm = new VBox(loginContent);
        loginForm.setPadding(new Insets(20));
        loginForm.setAlignment(Pos.CENTER_LEFT);

        // Role selection
        VBox imageButtons = new VBox(20);
        imageButtons.setPadding(new Insets(40));
        imageButtons.setAlignment(Pos.TOP_CENTER);

        Text imageTitle = new Text("Sign Up As");
        imageTitle.setFill(Color.WHITE);
        imageTitle.setFont(Font.font("Arial", 30));

        Button spiceBtn = createStyledImageButton("/Assets/image/bussinessowner.jpg");
        spiceBtn.setOnAction(e -> {
            setSelectionRole("Business_Owner"); // Set role explicitly
            initializeSpiceSeller();
            primaryStage.setScene(spiceSellerScene);
            // REMOVED: primaryStage.setFullScreen(true);
        });

        Button milkBtn = createStyledImageButton("/Assets/image/delevarypart.jpg");
        milkBtn.setOnAction(e -> {
            RegisterPage_DP regiDP = new RegisterPage_DP();
            regiDP.setStage(mainStage);
            Scene regiDpScene = new Scene(regiDP.createScene(this::handleRegisterback), 1550, 800);
            regiDP.setScene(regiDpScene);
            primaryStage.setScene(regiDpScene);
        });

        Button basketBtn = createStyledImageButton("/Assets/image/shopkeeper.jpg");
        basketBtn.setOnAction(e -> {
            login loginPage = new login();
            Scene loginScene = new Scene(loginPage.createScene(() -> {
                primaryStage.setScene(welcomeScene);
                primaryStage.setTitle("NukkadDrop - Welcome");
                // REMOVED: primaryStage.setFullScreen(true);
            }), 1200, 750);
            primaryStage.setScene(loginScene);
            // REMOVED: primaryStage.setFullScreen(true);
            primaryStage.setTitle("Shopkeeper Login");
        });

        imageButtons.getChildren().addAll(
                imageTitle,
                spiceBtn, createRoleLabel("Business Owner"),
                milkBtn, createRoleLabel("Delivery Partner"),
                basketBtn, createRoleLabel("Shopkeeper"));
        imageButtons.setTranslateX(500);
        imageButtons.setTranslateY(-50);

        HBox centerContent = new HBox(60);
        centerContent.setPadding(new Insets(50));
        centerContent.setAlignment(Pos.CENTER_LEFT);
        centerContent.getChildren().addAll(loginForm, imageButtons);

        VBox root = new VBox();
        root.getChildren().addAll(navBar, centerContent);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #0B1C3E, #1B3A70);");

        BackgroundImage backgroundImage = new BackgroundImage(
                new Image("/Assets/image/deliveryregi.jpg", 1550, 850, false, true),
                BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        root.setBackground(new Background(backgroundImage));

        return root;
    }

    public void handleRegisterback() {
        primaryStage.setScene(welcomeScene);
    }

    private void initializeSpiceSeller() {
        boRegistration boReg = new boRegistration();
        spiceSellerScene = new Scene(boReg.createScene(this::handleBackToWelcome), 1550, 800);
    }

    private void initializePlans() {
        planPage planePage = new planPage();
        planScene = new Scene(planePage.createScene(this::handleNextFromPlans, this::handleBackToWelcome), 1550, 800);
    }

    private void initializePayment() {
        paymentpage paymentPage = new paymentpage();
        paymentScene = new Scene(paymentPage.createPaymentScene(primaryStage, () -> {
            System.out.println("Payment completed!");
            showBusinessOwnerDashboard();
        }, this::handleBackToWelcome), 1200, 750);
    }

    private void showBusinessOwnerDashboard() {
        homePage_bo dashboard = new homePage_bo();
        Scene dashScene = new Scene(dashboard.createHomePage(primaryStage), 1550, 800);
        primaryStage.setScene(dashScene);
        primaryStage.setTitle("Business Owner Dashboard");
    }

    private void handleBackToWelcome() {
        primaryStage.setScene(welcomeScene);
    }

    private void handleNextFromPlans() {
        initializePayment();
        primaryStage.setScene(paymentScene);
    }

    private Button createStyledImageButton(String imagePath) {
        ImageView img = new ImageView(new Image(imagePath));
        img.setFitWidth(120);
        img.setFitHeight(120);
        Button btn = new Button("", img);
        btn.setStyle(
                "-fx-background-color: white; -fx-background-radius: 20; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);");
        btn.setPadding(new Insets(10));
        return btn;
    }

    private Text createRoleLabel(String label) {
        Text txt = new Text(label);
        txt.setFill(Color.WHITE);
        txt.setFont(Font.font("Arial", 18));
        return txt;
    }

    public static void main(String[] args) {
        launch(args);
    }
}