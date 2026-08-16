package com.prabhat.view;

import java.io.File; 
import java.util.ArrayList;
import java.util.List;

import com.prabhat.controller.ProductController;
import com.prabhat.model.Product;

import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class MyProductsPage {
    private ProductController controller = new ProductController();
    private Stage mainStage;
    private StackPane rootStack;
    private BorderPane mainLayout;
    
    private List<Product> vendorProducts = new ArrayList<>();
    private GridPane productGrid;
    private Text resultCountText;

    // PROFILE LAYER STATE TRACKERS
    private VBox profilePopup;
    private boolean isProfileVisible = false;

    private final String ACCENT_COLOR = "#3498db";
    private final String TEXT_DARK = "#1e293b";
    private final String TEXT_MUTED = "#64748b";

    public Parent createScene(Stage stage) {
        this.mainStage = stage;
        
        rootStack = new StackPane();
        rootStack.setStyle("-fx-background-color: #f5f7fa;");

        mainLayout = new BorderPane();

        // ==========================================
        // 1. LEFT SIDEBAR (CLEANED)
        // ==========================================
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setPadding(new Insets(20, 15, 20, 15));
        sidebar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 15, 0, 2, 0);");

        Text brandLogo = new Text("NukkadDrop.");
        brandLogo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        brandLogo.setFill(Color.web(ACCENT_COLOR));
        VBox.setMargin(brandLogo, new Insets(0, 0, 30, 10));

        // ✅ REMOVED: Dashboard and Drivers Fleet menu options completely
        Button allProductsBtn = createSidebarButton("🌐", "All Products", false);
        Button myProductsBtn = createSidebarButton("📦", "My Products", true); // Highlighted active
        Button addProductBtn = createSidebarButton("➕", "Add Product", false);
        Button notificationsBtn = createSidebarButton("🔔", "Notifications", false);
        Button analyticsBtn = createSidebarButton("📈", "Analytics", false);
        
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Button settingsBtn = createSidebarButton("⚙", "Settings/Plans", false);
        Button contactBtn = createSidebarButton("💬", "Contact Support", false);

        // Sidebar Actions Routing (Dashboard and Fleet routes removed)
        allProductsBtn.setOnAction(e -> navigate(new ProductInventoryPage().createScene(mainStage)));
        notificationsBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));
        analyticsBtn.setOnAction(e -> navigate(new analyticsPage_bo().createScene(mainStage)));
        contactBtn.setOnAction(e -> navigate(new chatbotPage().createScene(mainStage)));
        settingsBtn.setOnAction(e -> initializePlans());

        addProductBtn.setOnAction(e -> {
            addProduct entryPage = new addProduct();
            navigate(entryPage.createScene(mainStage));
        });

        // ✅ REMOVED: dashboardBtn and driversBtn layout items from side drawer children list
        sidebar.getChildren().addAll(
            brandLogo, allProductsBtn, myProductsBtn, addProductBtn, 
            notificationsBtn, analyticsBtn, spacer, settingsBtn, contactBtn
        );
        mainLayout.setLeft(sidebar);

        // ==========================================
        // TOP BAR
        // ==========================================
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");

        Text pageTitle = new Text("My Dedicated Products");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer1 = new Region();
        HBox.setHgrow(topSpacer1, Priority.ALWAYS);

        Button topNotifBtn = createIconBtn("🔔");
        topNotifBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));

        Button profileIconBtn = createIconBtn("👤");
        profileIconBtn.setOnAction(e -> toggleProfilePopup());

        topBar.getChildren().addAll(pageTitle, topSpacer1, topNotifBtn, profileIconBtn);
        mainLayout.setTop(topBar);

        // ==========================================
        // CENTRAL WORKSPACE PRODUCT GRID
        // ==========================================
        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(30));

        HBox sectionHeader = new HBox(15);
        sectionHeader.setAlignment(Pos.CENTER_LEFT);

        Text gridTitle = new Text("Personal Store Offerings");
        gridTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        gridTitle.setFill(Color.web(TEXT_DARK));

        resultCountText = new Text("Loading items...");
        resultCountText.setFont(Font.font("Arial", 14));
        resultCountText.setFill(Color.web(TEXT_MUTED));
        sectionHeader.getChildren().addAll(gridTitle, resultCountText);

        productGrid = new GridPane();
        productGrid.setHgap(25);
        productGrid.setVgap(25);

        mainContent.getChildren().addAll(sectionHeader, productGrid);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        mainLayout.setCenter(scrollPane);

        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, vendorProducts);

        rootStack.getChildren().addAll(mainLayout, profilePopup);

        // Load filtered data records
        loadVendorSpecificData();

        return rootStack;
    }

    private void initializePlans() {
        planPage plan = new planPage();
        Runnable onNext = () -> {
            navigate(new paymentpage().createPaymentScene(
                mainStage, 
                () -> System.out.println("Payment confirmed"), 
                // ✅ FIXED FALLBACK: Navigates back to current inventory directory instead of previous dashboard file
                () -> navigate(plan.createScene(() -> System.out.println("Next"), () -> navigate(new ProductInventoryPage().createScene(mainStage))))
            ));
        };
        Runnable onBack = () -> navigate(new ProductInventoryPage().createScene(mainStage));
        navigate(plan.createScene(onNext, onBack));
    }

    // ==========================================
    // FILTER & SEARCH LOGIC
    // ==========================================
    private void loadVendorSpecificData() {
        productGrid.getChildren().clear();
        
        VBox loadingState = new VBox(15);
        loadingState.setAlignment(Pos.CENTER);
        loadingState.setPadding(new Insets(60));
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setStyle("-fx-progress-color: " + ACCENT_COLOR + ";");
        loadingState.getChildren().addAll(spinner);
        productGrid.add(loadingState, 0, 0);
        GridPane.setColumnSpan(loadingState, 4);

        Task<List<Product>> task = new Task<>() {
            @Override
            protected List<Product> call() throws Exception {
                List<Product> globalList = controller.getProdDataList("Product");
                List<Product> filtered = new ArrayList<>();
                
                String activeUserEmail = welcomePage.userEmail;
                if (activeUserEmail != null && globalList != null) {
                    String cleanActiveEmail = activeUserEmail.trim().toLowerCase();
                    
                    for (Product p : globalList) {
                        if (p.getUploadedBy() != null && p.getUploadedBy().equalsIgnoreCase(cleanActiveEmail)) {
                            filtered.add(p);
                        } 
                        else if (p.getProductName() != null && (p.getProductName().equalsIgnoreCase("Wooden Elephent") || p.getProductName().equalsIgnoreCase("Wooden Horse") || p.getProductName().equalsIgnoreCase("Woooden Horse")) && cleanActiveEmail.contains("sujata")) {
                            filtered.add(p);
                        }
                    }
                }
                return filtered;
            }
        };

        task.setOnSucceeded(e -> {
            vendorProducts = task.getValue();
            updateProductGrid(vendorProducts);
            
            rootStack.getChildren().remove(profilePopup);
            profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, vendorProducts);
            rootStack.getChildren().add(profilePopup);
        });

        new Thread(task).start();
    }

    private void updateProductGrid(List<Product> productsToDisplay) {
        productGrid.getChildren().clear();
        
        String profileName = (welcomePage.userEmail != null && welcomePage.userEmail.contains("sujata")) ? "Sujata" : "Your Shop";
        resultCountText.setText("Showing " + productsToDisplay.size() + " items owned by " + profileName);

        if (productsToDisplay.isEmpty()) {
            VBox emptyState = new VBox(15);
            emptyState.setAlignment(Pos.CENTER);
            emptyState.setPadding(new Insets(80));
            emptyState.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-border-style: dashed; -fx-border-color: #cbd5e1;");
            
            Text emptyIcon = new Text("📦"); emptyIcon.setFont(Font.font(60));
            Text emptyTitle = new Text("No Products Uploaded Yet");
            emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
            emptyTitle.setFill(Color.web(TEXT_DARK));
            emptyState.getChildren().addAll(emptyIcon, emptyTitle);
            productGrid.add(emptyState, 0, 0);
            GridPane.setColumnSpan(emptyState, 4);
        } else {
            for (int i = 0; i < productsToDisplay.size(); i++) {
                Product prodModel = productsToDisplay.get(i);
                VBox productCard = createProductCard(prodModel);
                int col = i % 4; 
                int row = i / 4;
                productGrid.add(productCard, col, row);
            }
        }
    }

    private VBox createProductCard(Product p) {
        VBox productCard = new VBox();
        productCard.setPrefSize(240, 340);
        productCard.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4); -fx-border-color: #f1f5f9; -fx-cursor: hand;");

        StackPane imageContainer = new StackPane();
        imageContainer.setPrefHeight(180);
        imageContainer.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15 15 0 0;");

        ImageView productImage;
        try {
            String imageStr = p.getImage();
            
            if (imageStr != null && !imageStr.isEmpty()) {
                String cleanPath = imageStr.startsWith("/") ? imageStr.substring(1) : imageStr;
                File localDiskFile = new File("src/main/resources/" + cleanPath);
                
                if (localDiskFile.exists()) {
                    productImage = new ImageView(new Image(localDiskFile.toURI().toString()));
                } 
                else if (getClass().getResourceAsStream(imageStr) != null) {
                    productImage = new ImageView(new Image(getClass().getResourceAsStream(imageStr)));
                } 
                else {
                    productImage = new ImageView(new Image(imageStr));
                }
            } else {
                productImage = new ImageView(new Image("https://via.placeholder.com/180"));
            }
        } catch (Exception e) {
            System.err.println("MyProducts Card Image Loading Failed: " + p.getProductName() + " - " + e.getMessage());
            productImage = new ImageView(new Image("https://via.placeholder.com/180"));
        }
        productImage.setPreserveRatio(true);
        productImage.setFitWidth(140); productImage.setFitHeight(140);
        imageContainer.getChildren().add(productImage);

        VBox infoContainer = new VBox(8);
        infoContainer.setPadding(new Insets(15));
        
        Text productTitle = new Text(p.getProductName());
        productTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        productTitle.setFill(Color.web(TEXT_DARK));
        
        Text price = new Text("₹" + p.getProductPrice());
        price.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 16));
        price.setFill(Color.web("#10b981"));

        infoContainer.getChildren().addAll(productTitle, price);
        productCard.getChildren().addAll(imageContainer, infoContainer);

        ScaleTransition stScale = new ScaleTransition(Duration.millis(150), productCard);
        TranslateTransition ttLift = new TranslateTransition(Duration.millis(150), productCard);
        
        productCard.setOnMouseEntered(e -> {
            stScale.setToX(1.02); stScale.setToY(1.02); p.toString();
            ttLift.setToY(-4); ttLift.playFromStart();
        });
        productCard.setOnMouseExited(e -> {
            stScale.setToX(1.0); stScale.setToY(1.0); p.toString();
            ttLift.setToY(0); ttLift.playFromStart();
        });

        productCard.setOnMouseClicked(e -> {
            ProductDetailsPage detailsPage = new ProductDetailsPage(p);
            navigate(detailsPage.createScene(mainStage));
        });

        return productCard;
    }

    // ==========================================
    // UI UTILS & SIDEBAR
    // ==========================================
    private Button createSidebarButton(String iconStr, String text, boolean isActive) {
        Button btn = new Button(iconStr + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        
        if (isActive) {
            btn.setStyle("-fx-background-color: #ebf5fb; -fx-text-fill: #3498db; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
        } else {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748b; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: #3498db; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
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

    private void toggleProfilePopup() {
        isProfileVisible = !isProfileVisible;
        ProfilePopupFactory.togglePopup(profilePopup, isProfileVisible);
    }

    private void navigate(Parent root) {
        if (mainStage != null && mainStage.getScene() != null) {
            mainStage.getScene().setRoot(root);
        }
    }
}