package com.prabhat.view;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.prabhat.controller.ProductController;
import com.prabhat.model.Product;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField; 
import javafx.scene.control.Tooltip;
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

public class ProductInventoryPage {

    private ProductController controller = new ProductController();
    private List<Product> allProducts = new ArrayList<>();
    private Stage mainStage;

    // UI Elements
    private StackPane rootStack;
    private GridPane productGrid;
    private TextField searchField;
    private ComboBox<String> categoryFilter;
    private ComboBox<String> sortFilter;
    private VBox profilePopup;
    private boolean isProfileVisible = false;
    private Text resultCountText;

    // Theme Colors
    private final String ACCENT_COLOR = "#3498db";
    private final String ACCENT_HOVER = "#2980b9";
    private final String TEXT_DARK = "#1e293b";
    private final String TEXT_MUTED = "#64748b";
    private final String BG_COLOR = "#f5f7fa";
    private final String CARD_BG = "#ffffff";
    private final String BORDER_COLOR = "#e2e8f0";

    public Parent createScene(Stage primaryStage) {
        this.mainStage = primaryStage;

        rootStack = new StackPane();
        rootStack.setStyle("-fx-background-color: " + BG_COLOR + "; -fx-font-family: 'Arial', sans-serif;");

        BorderPane mainLayout = new BorderPane();

        // ==========================================
        // 1. LEFT SIDEBAR (CLEANED)
        // ==========================================
        VBox sidebar = new VBox(10);
        sidebar.setPrefWidth(250);
        sidebar.setPadding(new Insets(20, 15, 20, 15));
        sidebar.setStyle("-fx-background-color: " + CARD_BG + "; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 15, 0, 2, 0);");

        Text brandLogo = new Text("NukkadDrop.");
        brandLogo.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 24));
        brandLogo.setFill(Color.web(ACCENT_COLOR));
        VBox.setMargin(brandLogo, new Insets(0, 0, 30, 10));

        // ✅ REMOVED: dashboardBtn and driversBtn declarations entirely
        Button productsBtn = createSidebarButton("🌐", "All Products", true); // ACTIVE
        Button myProductsBtn = createSidebarButton("📦", "My Products", false); 
        Button addProductBtn = createSidebarButton("➕", "Add Product", false);
        Button notificationsBtn = createSidebarButton("🔔", "Notifications", false);
        Button analyticsBtn = createSidebarButton("📈", "Analytics", false);
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        
        Button settingsBtn = createSidebarButton("⚙", "Settings/Plans", false);
        Button contactBtn = createSidebarButton("💬", "Contact Support", false);

        // Centralized Navigation Logic (Dashboard and Fleet routes removed)
        productsBtn.setOnAction(e -> navigate(new ProductInventoryPage().createScene(mainStage)));
        myProductsBtn.setOnAction(e -> navigate(new MyProductsPage().createScene(mainStage))); 
        addProductBtn.setOnAction(e -> navigate(new addProduct().createScene(mainStage)));
        notificationsBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));
        analyticsBtn.setOnAction(e -> navigate(new analyticsPage_bo().createScene(mainStage)));
        contactBtn.setOnAction(e -> navigate(new chatbotPage().createScene(mainStage)));
        settingsBtn.setOnAction(e -> initializePlans());

        // ✅ REMOVED: dashboardBtn and driversBtn node layout assembly inputs
        sidebar.getChildren().addAll(
            brandLogo, productsBtn, myProductsBtn, addProductBtn, 
            notificationsBtn, analyticsBtn, sideSpacer, settingsBtn, contactBtn
        );
        mainLayout.setLeft(sidebar);

        // ==========================================
        // 2. TOP BAR & SEARCH
        // ==========================================
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: " + CARD_BG + "; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);");

        Text pageTitle = new Text("Product Inventory");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer1 = new Region();
        HBox.setHgrow(topSpacer1, Priority.ALWAYS);

        // Advanced Search Box
        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 20; -fx-padding: 8 15; -fx-border-color: transparent; -fx-border-radius: 20; -fx-border-width: 1.5;");
        
        Text searchIcon = new Text("🔍"); 
        searchIcon.setFill(Color.web(TEXT_MUTED));
        
        searchField = new TextField();
        searchField.setPromptText("Search products...");
        searchField.setStyle("-fx-background-color: transparent; -fx-pref-width: 250; -fx-font-size: 14px;");
        
        Text clearIcon = new Text("✖");
        clearIcon.setFill(Color.web(TEXT_MUTED));
        clearIcon.setStyle("-fx-cursor: hand;");
        clearIcon.setVisible(false);

        searchField.focusedProperty().addListener((obs, oldV, newV) -> {
            if (newV) searchBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 20; -fx-padding: 8 15; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 20; -fx-border-width: 1.5; -fx-effect: dropshadow(gaussian, rgba(52,152,219,0.3), 8, 0, 0, 0);");
            else searchBox.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 20; -fx-padding: 8 15; -fx-border-color: transparent; -fx-border-radius: 20; -fx-border-width: 1.5;");
        });

        searchField.setOnAction(e -> applyFilters());

        searchBox.getChildren().addAll(searchIcon, searchField, clearIcon);

        Region topSpacer2 = new Region();
        HBox.setHgrow(topSpacer2, Priority.ALWAYS);

        Button topNotifBtn = createIconBtn("🔔");
        topNotifBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));

        Button profileIconBtn = createIconBtn("👤");
        profileIconBtn.setOnAction(e -> toggleProfilePopup());
        
        topBar.getChildren().addAll(pageTitle, topSpacer1, searchBox, topSpacer2, topNotifBtn, profileIconBtn);
        mainLayout.setTop(topBar);

        // ==========================================
        // 3. MAIN CONTENT (Header + Filters + Grid)
        // ==========================================
        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(40, 50, 40, 50));

        // --- Header Section ---
        VBox headerSection = new VBox(5);
        Text contentTitle = new Text("Manage Inventory");
        contentTitle.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 28));
        contentTitle.setFill(Color.web(TEXT_DARK));
        
        Text contentSubtitle = new Text("Track, edit, and manage all your store products in one place.");
        contentSubtitle.setFont(Font.font("Arial", 15));
        contentSubtitle.setFill(Color.web(TEXT_MUTED));
        headerSection.getChildren().addAll(contentTitle, contentSubtitle);

        // --- Filter Bar ---
        HBox filterBar = new HBox(15);
        filterBar.setAlignment(Pos.CENTER_LEFT);
        filterBar.setPadding(new Insets(10, 0, 10, 0));

        resultCountText = new Text("Showing 0 results");
        resultCountText.setFont(Font.font("Arial", 14));
        resultCountText.setFill(Color.web(TEXT_MUTED));

        Region filterSpacer = new Region();
        HBox.setHgrow(filterSpacer, Priority.ALWAYS);

        categoryFilter = new ComboBox<>();
        categoryFilter.getItems().addAll("All Categories", "Groceries", "Fresh Produce", "Dairy Products", "Snacks & Namkeen", "Spices & Masala", "Beverages", "Packaged Foods", "Personal Care", "Home Essentials", "Stationery", "Hardware & Tools", "Electronics", "Clothing", "Local Handmade Products", "Other");
        categoryFilter.setValue("All Categories");
        categoryFilter.setStyle("-fx-background-color: white; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 4 10; -fx-font-size: 14px; -fx-cursor: hand;");

        sortFilter = new ComboBox<>();
        sortFilter.getItems().addAll("Sort by: Newest", "Price: Low to High", "Price: High to Low");
        sortFilter.setValue("Sort by: Newest");
        sortFilter.setStyle("-fx-background-color: white; -fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 4 10; -fx-font-size: 14px; -fx-cursor: hand;");

        filterBar.getChildren().addAll(resultCountText, filterSpacer, categoryFilter, sortFilter);

        // --- Products Grid ---
        productGrid = new GridPane();
        productGrid.setHgap(25);
        productGrid.setVgap(25);
        productGrid.setPadding(new Insets(10, 0, 40, 0));

        mainContent.getChildren().addAll(headerSection, filterBar, productGrid);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStylesheets().add(createScrollStyle());
        mainLayout.setCenter(scrollPane);

        // ==========================================
        // 4. FLOATING ACTION BUTTON & PROFILE POPUP
        // ==========================================
        Button fab = new Button("➕ Add Product");
        fab.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        fab.setStyle("-fx-background-color: linear-gradient(to right, #3498db, #2980b9); -fx-text-fill: white; -fx-background-radius: 30; -fx-padding: 15 25; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(52,152,219,0.4), 15, 0, 0, 5);");
        addHoverScale(fab);
        fab.setOnAction(e -> navigate(new addProduct().createScene(mainStage)));
        
        StackPane.setAlignment(fab, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(fab, new Insets(0, 40, 40, 0));

        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, allProducts);

        rootStack.getChildren().addAll(mainLayout, fab, profilePopup);

        // Load Data
        loadDataWithSpinner();

        // Listeners
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            clearIcon.setVisible(!newVal.isEmpty());
            applyFilters();
        });
        clearIcon.setOnMouseClicked(e -> {
            searchField.clear();
            searchField.requestFocus();
        });
        categoryFilter.valueProperty().addListener(e -> applyFilters());
        sortFilter.valueProperty().addListener(e -> applyFilters());

        return rootStack;
    }

    // ==========================================
    // CENTRALIZED NAVIGATION LOGIC
    // ==========================================
    private void navigate(Parent root) {
        if (mainStage != null && mainStage.getScene() != null) {
            mainStage.getScene().setRoot(root);
        }
    }

    private void initializePlans() {
        planPage plan = new planPage();
        Runnable onNext = () -> {
            navigate(new paymentpage().createPaymentScene(
                mainStage, 
                () -> System.out.println("Payment confirmed"), 
                () -> navigate(plan.createScene(() -> System.out.println("Next"), () -> navigate(new ProductInventoryPage().createScene(mainStage))))) // Falls back cleanly to products
            );
        };
        Runnable onBack = () -> navigate(new ProductInventoryPage().createScene(mainStage));
        navigate(plan.createScene(onNext, onBack));
    }

    // ==========================================
    // FILTER & SEARCH LOGIC
    // ==========================================
    private void loadDataWithSpinner() {
        productGrid.getChildren().clear();
        
        VBox loadingState = new VBox(15);
        loadingState.setAlignment(Pos.CENTER);
        loadingState.setPadding(new Insets(60));
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setStyle("-fx-progress-color: " + ACCENT_COLOR + ";");
        Text loadTxt = new Text("Loading inventory...");
        loadTxt.setFont(Font.font("Arial", 14));
        loadTxt.setFill(Color.web(TEXT_MUTED));
        loadingState.getChildren().addAll(spinner, loadTxt);
        productGrid.add(loadingState, 0, 0);
        GridPane.setColumnSpan(loadingState, 4);

        Task<List<Product>> task = new Task<>() {
            @Override
            protected List<Product> call() throws Exception {
                Thread.sleep(400); // UI Polish
                return controller.getProdDataList("Product");
            }
        };

        task.setOnSucceeded(e -> {
            List<Product> fetchedData = task.getValue();
            if (fetchedData != null) {
                allProducts.clear();
                allProducts.addAll(fetchedData);
                
                rootStack.getChildren().remove(profilePopup);
                profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, allProducts);
                rootStack.getChildren().add(profilePopup);
            }
            applyFilters();
        });

        new Thread(task).start();
    }

    private void applyFilters() {
        String searchText = searchField.getText().toLowerCase().trim();
        String sortOption = sortFilter.getValue();
        String catOption = categoryFilter.getValue();

        List<Product> filteredList = new ArrayList<>();

        for (Product p : allProducts) {
            String name = p.getProductName() != null ? p.getProductName().toLowerCase() : "";
            String desc = p.getProductDescription() != null ? p.getProductDescription().toLowerCase() : "";
            String catOfProd = p.getProductCategory() != null ? p.getProductCategory().toLowerCase() : "";
            
            boolean matchesSearch = searchText.isEmpty() || name.contains(searchText) || desc.contains(searchText);
            boolean matchesCategory = catOption.equals("All Categories") || catOfProd.equalsIgnoreCase(catOption.toLowerCase());

            if (matchesSearch && matchesCategory) {
                filteredList.add(p);
            }
        }

        if (sortOption.equals("Price: Low to High")) {
            filteredList.sort((p1, p2) -> Double.compare(parsePrice(p1.getProductPrice()), parsePrice(p2.getProductPrice())));
        } else if (sortOption.equals("Price: High to Low")) {
            filteredList.sort((p1, p2) -> Double.compare(parsePrice(p2.getProductPrice()), parsePrice(p1.getProductPrice())));
        }

        updateProductGrid(filteredList);
    }

    private double parsePrice(String priceStr) {
        if (priceStr == null || priceStr.isEmpty()) return 0.0;
        try { return Double.parseDouble(priceStr.replaceAll("[^\\d.]", "")); } 
        catch (Exception e) { return 0.0; }
    }

    private void updateProductGrid(List<Product> productsToDisplay) {
        productGrid.getChildren().clear();
        resultCountText.setText("Showing " + productsToDisplay.size() + " results");

        if (productsToDisplay.isEmpty()) {
            VBox emptyState = new VBox(15);
            emptyState.setAlignment(Pos.CENTER);
            emptyState.setPadding(new Insets(80));
            emptyState.setStyle("-fx-background-color: white; -fx-background-radius: 16; -fx-border-color: #e2e8f0; -fx-border-radius: 16; -fx-border-style: dashed;");
            
            Text emptyIcon = new Text("📦"); emptyIcon.setFont(Font.font(60));
            Text emptyTitle = new Text("No products found");
            emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20)); emptyTitle.setFill(Color.web(TEXT_DARK));
            Text emptySub = new Text("Try adjusting your search or filters.");
            emptySub.setFont(Font.font("Arial", 15)); emptySub.setFill(Color.web(TEXT_MUTED));
            
            emptyState.getChildren().addAll(emptyIcon, emptyTitle, emptySub);
            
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
        productCard.setPrefSize(240, 350);
        productCard.setStyle(
            "-fx-background-color: " + CARD_BG + "; " +
            "-fx-background-radius: 15; " +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4); " +
            "-fx-border-color: " + BORDER_COLOR + "; -fx-border-radius: 15; -fx-border-width: 1;"
        );

        StackPane imageContainer = new StackPane();
        imageContainer.setPrefHeight(180);
        imageContainer.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 15 15 0 0;");

        String displayCategory = p.getProductCategory() != null ? p.getProductCategory() : "Product";
        Label catTag = new Label(displayCategory);
        catTag.setStyle("-fx-background-color: #e0f2fe; -fx-text-fill: #0284c7; -fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4 8; -fx-background-radius: 6;");
        StackPane.setAlignment(catTag, Pos.TOP_LEFT);
        StackPane.setMargin(catTag, new Insets(10));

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
            System.err.println("Inventory Image Loader Engine Exception: " + e.getMessage());
            productImage = new ImageView(new Image("https://via.placeholder.com/180"));
        }
        productImage.setPreserveRatio(true);
        productImage.setFitWidth(150); productImage.setFitHeight(150);
        imageContainer.getChildren().addAll(productImage, catTag);

        VBox infoContainer = new VBox(8);
        infoContainer.setPadding(new Insets(15));
        
        Text productTitle = new Text(p.getProductName());
        productTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        productTitle.setStyle("-fx-font-weight: bold;");
        productTitle.setFill(Color.web(TEXT_DARK));
        
        Text productDesc = new Text(p.getProductDescription() != null ? p.getProductDescription() : "");
        productDesc.setFont(Font.font("Arial", 12));
        productDesc.setFill(Color.web(TEXT_MUTED));
        productDesc.setWrappingWidth(200);
        
        Text stockTxt = new Text("Qty: " + p.getProductQuantity());
        stockTxt.setFont(Font.font("Arial", 12));
        stockTxt.setStyle("-fx-font-weight: bold;");
        stockTxt.setFill(Color.web("#f59e0b")); 

        Region spacer = new Region(); VBox.setVgrow(spacer, Priority.ALWAYS);

        HBox bottomRow = new HBox(10);
        bottomRow.setAlignment(Pos.CENTER_LEFT);
        
        Text price = new Text("₹" + p.getProductPrice());
        price.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 18));
        price.setFill(Color.web("#10b981")); 

        Region rowSpacer = new Region(); HBox.setHgrow(rowSpacer, Priority.ALWAYS);

        Button viewBtn = new Button("👁 View Details");
        viewBtn.setStyle("-fx-background-color: #f1f5f9; -fx-text-fill: #3b82f6; -fx-font-weight: bold; -fx-padding: 6 14; -fx-background-radius: 6; -fx-cursor: hand;");
        viewBtn.setTooltip(new Tooltip("View Product Details"));
        addHoverScale(viewBtn);

        viewBtn.setOnAction(e -> {
            ProductDetailsPage detailsPage = new ProductDetailsPage(p);
            navigate(detailsPage.createScene(mainStage));
        });
        
        bottomRow.getChildren().addAll(price, rowSpacer, viewBtn);

        infoContainer.getChildren().addAll(productTitle, productDesc, stockTxt, spacer, bottomRow);
        VBox.setVgrow(infoContainer, Priority.ALWAYS);
        productCard.getChildren().addAll(imageContainer, infoContainer);

        ScaleTransition stScale = new ScaleTransition(Duration.millis(200), productCard);
        TranslateTransition ttLift = new TranslateTransition(Duration.millis(200), productCard);
        
        productCard.setOnMouseEntered(e -> {
            stScale.setToX(1.02); stScale.setToY(1.02);
            stScale.playFromStart();
            ttLift.setToY(-5); ttLift.playFromStart();
            productCard.setStyle(productCard.getStyle().replace("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4);", "-fx-effect: dropshadow(gaussian, rgba(52,152,219,0.25), 20, 0, 0, 8);"));
        });
        productCard.setOnMouseExited(e -> {
            stScale.setToX(1.0); stScale.setToY(1.0); stScale.playFromStart();
            ttLift.setToY(0); ttLift.playFromStart();
            productCard.setStyle(productCard.getStyle().replace("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4);", "-fx-effect: dropshadow(gaussian, rgba(52,152,219,0.25), 20, 0, 0, 8);"));
        });

        return productCard;
    }

    private Button createSidebarButton(String iconStr, String text, boolean isActive) {
        Button btn = new Button(iconStr + "   " + text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 15));
        
        if (isActive) {
            btn.setStyle("-fx-background-color: #ebf5fb; -fx-text-fill: " + ACCENT_COLOR + "; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
        } else {
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + "; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;");
            btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #f8fafc; -fx-text-fill: " + ACCENT_COLOR + "; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
            btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: " + TEXT_MUTED + "; -fx-background-radius: 10; -fx-padding: 12 15; -fx-cursor: hand;"));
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

    private void addHoverScale(Button btn) {
        ScaleTransition stIn = new ScaleTransition(Duration.millis(150), btn); stIn.setToX(1.05); stIn.setToY(1.05);
        ScaleTransition stOut = new ScaleTransition(Duration.millis(150), btn); stOut.setToX(1.0); stOut.setToY(1.0);
        btn.setOnMouseEntered(e -> { stOut.stop(); stIn.play(); });
        btn.setOnMouseExited(e -> { stIn.stop(); stOut.play(); });
    }

    private String createScrollStyle() {
        return "data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-pane { -fx-background-color: transparent; } .scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } .scroll-bar:vertical .thumb { -fx-background-color: #cbd5e1; -fx-background-radius: 4; } .scroll-bar:horizontal { -fx-opacity: 0; }";
    }
}