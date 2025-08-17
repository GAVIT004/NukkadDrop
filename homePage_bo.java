package com.prabhat.view;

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
import javafx.stage.Modality;
import javafx.stage.Stage;

import com.prabhat.controller.ProductController;
import com.prabhat.model.Product;

import java.util.ArrayList;
import java.util.List;

public class homePage_bo {
    private ProductController controller = new ProductController();
    public static List<Product> productList = new ArrayList<>();
    Scene homeScene, notificationScene, driverListScene, planScene;
    Stage mainStage;

    private StackPane rootStack;
    private VBox profilePopup;

    public BorderPane createHomePage(Stage primaryStage) {
        this.mainStage = primaryStage;

        BorderPane root = new BorderPane();
        root.setStyle(
            "-fx-background-color: #f5f7fa;"  // Changed to light background
        );

        // Top Bar - Same as before but with light theme
        HBox topBar = new HBox(24);
        topBar.setPadding(new Insets(16));
        topBar.setStyle(
            "-fx-background-color: #ffffff;" +  // White background
            "-fx-background-radius: 0 0 30 30;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 2);"  // Subtle shadow
        );
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label("NukkadDrop Dashboard");
        titleLabel.setTextFill(Color.web("#2c3e50"));  // Dark text
        titleLabel.setFont(Font.font("Inter", 22));

        Button plansBtn = createTopBarButton("Plans");
        Button contactBtn = createTopBarButton("Contact Us");

        plansBtn.setOnAction(e -> initializePlans());

        contactBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            chatbotPage chat = new chatbotPage();
            Scene scene = new Scene(chat.createScene(mainStage));
            mainStage.setScene(scene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        topBar.getChildren().addAll(titleLabel, plansBtn, contactBtn);
        root.setTop(topBar);

        // Center Section – Products Grid Container
        VBox gridContainer = new VBox(20);
        gridContainer.setPadding(new Insets(30));
        gridContainer.setAlignment(Pos.TOP_CENTER);
        gridContainer.setStyle("-fx-background-color: transparent;");
        
        // Grid Title
        Label gridTitle = new Label("Your Products");
        gridTitle.setFont(Font.font("Inter", 28));
        gridTitle.setTextFill(Color.web("#2c3e50"));
        gridTitle.setStyle("-fx-font-weight: bold;");
        gridTitle.setPadding(new Insets(0, 0, 20, 0));
        
        // Products Grid - Redesigned for classic shopping look
        GridPane productGrid = new GridPane();
        productGrid.setPadding(new Insets(20));
        productGrid.setHgap(30);
        productGrid.setVgap(30);
        productGrid.setAlignment(Pos.TOP_CENTER);
        productGrid.setStyle("-fx-background-color: transparent;");

        List<Product> products = controller.getProdDataList("Product");

        if (products != null && !products.isEmpty()) {
            for (int i = 0; i < products.size(); i++) {
                Product prodModel = products.get(i);
                VBox productCard = createProductCard(prodModel);
                int col = i % 4;  // 4 columns per row
                int row = i / 4;
                productGrid.add(productCard, col, row);
            }
        } else {
            Label noProducts = new Label("No products available");
            noProducts.setFont(Font.font("Inter", 18));
            noProducts.setTextFill(Color.web("#7f8c8d"));
            productGrid.add(noProducts, 0, 0);
        }
        
        gridContainer.getChildren().addAll(gridTitle, productGrid);

        ScrollPane scrollPane = new ScrollPane(gridContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        root.setCenter(scrollPane);

        // Bottom Navigation Bar - Same as before but with light theme
        HBox navBar = new HBox(40);
        navBar.setAlignment(Pos.CENTER);
        navBar.setPadding(new Insets(18));
        navBar.setStyle(
                "-fx-background-color: #ffffff;" +  // White background
                "-fx-border-color: #e0e0e0;" +      // Light border
                "-fx-border-width: 1 0 0 0;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, -2);"  // Top shadow
        );

        Button homeBtn = createNavButton("🏠");
        Button truckBtn = createNavButton("🚚");
        Button addBtn = createNavButton("➕");
        Button notificationBtn = createNavButton("🔔");
        Button profileBtn = createNavButton("👤");

        navBar.getChildren().addAll(homeBtn, truckBtn, addBtn, notificationBtn, profileBtn);
        root.setBottom(navBar);

        // Navigation and Actions - Preserve window size on all transitions
        addBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            addProduct addProductPage = new addProduct();
            Scene addScene = new Scene(addProductPage.createScene(mainStage));
            mainStage.setScene(addScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        profileBtn.setOnAction(e -> showProfilePopup());

        notificationBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            notification_bo notificationPage = new notification_bo();
            Scene notifScene = new Scene(notificationPage.createScene(mainStage));
            mainStage.setScene(notifScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });
        
        truckBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            driverList driverListPage = new driverList();
            Scene driverScene = new Scene(driverListPage.createScene(mainStage));
            mainStage.setScene(driverScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        homeBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            Scene scene = new Scene(createHomePage(mainStage));
            mainStage.setScene(scene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        return root;
    }

    // ---- Styling Helpers ----
    // Top bar button style updated for light theme
    private Button createTopBarButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Inter", 15));
        btn.setTextFill(Color.web("#2c3e50"));  // Dark text
        btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: transparent;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #3498db;" +  // Blue hover
            "-fx-text-fill: white;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 6 16;" +
            "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #2c3e50;" +  // Dark text
            "-fx-border-color: transparent;"
        ));
        return btn;
    }

    // COMPLETELY REDESIGNED PRODUCT CARD - Classic shopping style
    private VBox createProductCard(Product p) {
        VBox productCard = new VBox();
        productCard.setPrefSize(220, 300);
        productCard.setAlignment(Pos.TOP_CENTER);
        productCard.setStyle(
            "-fx-background-color: #ffffff;" +  // White background
            "-fx-background-radius: 10px;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);" +  // Subtle shadow
            "-fx-border-color: #eeeeee;" +
            "-fx-border-width: 1px;" +
            "-fx-border-radius: 10px;"
        );

        // Product Image Container
        StackPane imageContainer = new StackPane();
        imageContainer.setPrefHeight(160);
        imageContainer.setStyle(
            "-fx-background-color: #f8f9fa;" +  // Light gray background
            "-fx-background-radius: 10px 10px 0 0;"
        );

        ImageView productImage;
        try {
            String imageUrl = p.getImage();
            if (imageUrl != null && !imageUrl.isEmpty()) {
                productImage = new ImageView(new Image(imageUrl));
            } else {
                productImage = new ImageView(new Image("https://via.placeholder.com/150"));
            }
        } catch (Exception e) {
            productImage = new ImageView(new Image("https://via.placeholder.com/150"));
        }
        productImage.setPreserveRatio(true);
        productImage.setFitWidth(140);
        productImage.setFitHeight(140);
        imageContainer.getChildren().add(productImage);

        // Product Info Container
        VBox infoContainer = new VBox(10);
        infoContainer.setPadding(new Insets(15));
        infoContainer.setAlignment(Pos.TOP_LEFT);

        Label productLabel = new Label(p.getProductName());
        productLabel.setFont(Font.font("Inter", 16));
        productLabel.setTextFill(Color.web("#2c3e50"));  // Dark text
        productLabel.setStyle("-fx-font-weight: bold;");
        productLabel.setMaxWidth(180);
        productLabel.setWrapText(true);

        Label productDesc = new Label(p.getProductDescription());
        productDesc.setFont(Font.font("Inter", 12));
        productDesc.setTextFill(Color.web("#7f8c8d"));  // Gray text
        productDesc.setMaxWidth(180);
        productDesc.setWrapText(true);
        productDesc.setMaxHeight(40);

        HBox priceContainer = new HBox();
        priceContainer.setAlignment(Pos.CENTER_LEFT);
        
        Label productPrice = new Label("₹" + p.getProductPrice());
        productPrice.setFont(Font.font("Inter", 18));
        productPrice.setTextFill(Color.web("#27ae60"));  // Green price
        productPrice.setStyle("-fx-font-weight: bold;");

        priceContainer.getChildren().add(productPrice);

        infoContainer.getChildren().addAll(productLabel, productDesc, priceContainer);
        productCard.getChildren().addAll(imageContainer, infoContainer);

        // Hover effect - subtle shadow change
        productCard.setOnMouseEntered(e -> {
            productCard.setStyle(
                "-fx-background-color: #ffffff;" +
                "-fx-background-radius: 10px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 15, 0, 0, 5);" +  // Stronger shadow on hover
                "-fx-border-color: #e0e0e0;" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 10px;"
            );
        });
        productCard.setOnMouseExited(e -> {
            productCard.setStyle(
                "-fx-background-color: #ffffff;" +
                "-fx-background-radius: 10px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);" +  // Normal shadow
                "-fx-border-color: #eeeeee;" +
                "-fx-border-width: 1px;" +
                "-fx-border-radius: 10px;"
            );
        });

        return productCard;
    }

    // Navigation button style updated for light theme
    private Button createNavButton(String label) {
        Button btn = new Button(label);
        btn.setFont(Font.font("Inter", 22));
        btn.setTextFill(Color.web("#7f8c8d"));  // Gray text
        btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-cursor: hand;"
        );
        btn.setPrefSize(54, 54);

        btn.setOnMouseEntered(e -> {
            btn.setTextFill(Color.web("#3498db"));  // Blue on hover
            btn.setStyle("-fx-background-color: rgba(52,152,219,0.1); -fx-background-radius: 16;");
        });
        btn.setOnMouseExited(e -> {
            btn.setTextFill(Color.web("#7f8c8d"));  // Gray text
            btn.setStyle("-fx-background-color: transparent;");
        });
        return btn;
    }

    // PROFILE POPUP - FULLY PRESERVED
    private void showProfilePopup() {
        if (profilePopup != null && rootStack != null && rootStack.getChildren().contains(profilePopup)) {
            rootStack.getChildren().remove(profilePopup);
            return;
        }

        if (rootStack == null) {
            if (mainStage != null && mainStage.getScene() != null) {
                Parent root = mainStage.getScene().getRoot();
                if (root instanceof StackPane) {
                    rootStack = (StackPane) root;
                } else {
                    rootStack = new StackPane(root);
                    mainStage.getScene().setRoot(rootStack);
                }
            } else {
                rootStack = new StackPane();
            }
        }

        profilePopup = new VBox(14);
        profilePopup.setPadding(new Insets(20));
        profilePopup.setAlignment(Pos.TOP_CENTER);
        profilePopup.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #1e2243, #2a2f59);" +
            "-fx-background-radius: 18px;" +
            "-fx-effect: dropshadow(gaussian, rgba(33,255,232,0.35), 25, 0.3, 0, 8);"
        );
        profilePopup.setMaxWidth(240);

        ImageView imageView = new ImageView(new Image("https://cdn-icons-png.flaticon.com/512/147/147144.png"));
        imageView.setFitWidth(72);
        imageView.setFitHeight(72);

        Label profileTitle = new Label("Profile");
        profileTitle.setFont(Font.font("Inter", 18));
        profileTitle.setTextFill(Color.web("#21ffe8"));

        Label nameLabel = new Label("Name: Aditya Gavit");
        nameLabel.setFont(Font.font("Inter", 14));
        nameLabel.setTextFill(Color.web("#a1d6e2"));

        Label bizLabel = new Label("Business: Gavit Foods Pvt Ltd");
        bizLabel.setFont(Font.font("Inter", 14));
        bizLabel.setTextFill(Color.web("#a1d6e2"));

        Button analyticsBtn = new Button("📊 View Analytics");
        styleAccentButton(analyticsBtn);
        analyticsBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            analyticsPage analytics = new analyticsPage();
            Scene analyticsScene = new Scene(analytics.createScene(mainStage));
            mainStage.setScene(analyticsScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        Button logoutBtn = new Button("🚪 Logout");
        styleLogoutButton(logoutBtn);
        logoutBtn.setOnAction(e -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            welcomePage welcome = new welcomePage();
            Scene welcomeScene = new Scene(welcome.createScene(mainStage));
            mainStage.setScene(welcomeScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        });

        profilePopup.getChildren().addAll(imageView, profileTitle, nameLabel, bizLabel, analyticsBtn, logoutBtn);

        StackPane.setAlignment(profilePopup, Pos.TOP_RIGHT);
        StackPane.setMargin(profilePopup, new Insets(70, 32, 0, 0));
        rootStack.getChildren().add(profilePopup);
    }

    // PRESERVED STYLE METHODS
    private void styleAccentButton(Button btn) {
        btn.setFont(Font.font("Inter", 14));
        btn.setTextFill(Color.web("#181e29"));
        btn.setStyle(
            "-fx-background-color: #21ffe8;" +
            "-fx-background-radius: 16px;" +
            "-fx-padding: 10 24;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #5cecf2;" +
            "-fx-text-fill: #1b2239;" +
            "-fx-background-radius: 16px;" +
            "-fx-padding: 10 24;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: #21ffe8;" +
            "-fx-text-fill: #181e29;" +
            "-fx-background-radius: 16px;" +
            "-fx-padding: 10 24;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;"
        ));
    }

    private void styleLogoutButton(Button btn) {
        btn.setFont(Font.font("Inter", 14));
        btn.setTextFill(Color.web("#f44336"));
        btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: #f44336;" +
            "-fx-border-width: 2px;" +
            "-fx-border-radius: 16px;" +
            "-fx-padding: 8 20;" +
            "-fx-cursor: hand;"
        );
        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color: #f44336;" +
            "-fx-text-fill: white;" +
            "-fx-border-color: transparent;" +
            "-fx-border-radius: 16px;" +
            "-fx-padding: 8 20;" +
            "-fx-cursor: hand;"
        ));
        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-border-color: #f44336;" +
            "-fx-text-fill: #f44336;" +
            "-fx-border-width: 2px;" +
            "-fx-border-radius: 16px;" +
            "-fx-padding: 8 20;" +
            "-fx-cursor: hand;"
        ));
    }

    // PLANS PAGE NAVIGATION - Updated to preserve window size
    private void initializePlans() {
        planPage plan = new planPage();

        Runnable onNext = () -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            paymentpage payment = new paymentpage();
            Scene paymentScene = new Scene(payment.createPaymentScene(
                mainStage,
                () -> System.out.println("Payment confirmed"),
                () -> {
                    initializePlans();
                    mainStage.setScene(planScene);
                    mainStage.setWidth(currentWidth);
                    mainStage.setHeight(currentHeight);
                }));
            mainStage.setScene(paymentScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        };

        Runnable onBack = () -> {
            // Save current window size
            double currentWidth = mainStage.getWidth();
            double currentHeight = mainStage.getHeight();
            
            Scene homeScene = new Scene(createHomePage(mainStage));
            mainStage.setScene(homeScene);
            
            // Restore window size
            mainStage.setWidth(currentWidth);
            mainStage.setHeight(currentHeight);
        };

        // Save current window size before switching to plan scene
        double currentWidth = mainStage.getWidth();
        double currentHeight = mainStage.getHeight();
        
        planScene = new Scene(plan.createScene(onNext, onBack));
        mainStage.setScene(planScene);
        
        // Restore window size
        mainStage.setWidth(currentWidth);
        mainStage.setHeight(currentHeight);
    }

    public static void show(Stage primaryStage) {
        homePage_bo home = new homePage_bo();
        BorderPane root = home.createHomePage(primaryStage);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.setTitle("NukkadDrop");
        
        // Set initial size
        primaryStage.setWidth(1550);
        primaryStage.setHeight(800);
        primaryStage.show();
    }
}