package com.prabhat.view;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import com.prabhat.controller.ProductController;
import com.prabhat.dao.ProductDao;
import com.prabhat.model.Product;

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

public class homePage_bo {

    private ProductController controller = new ProductController();
    public static List<Product> productList = new ArrayList<>();
    private Stage mainStage;

    private StackPane rootStack;
    private VBox profilePopup;
    private BorderPane mainLayout;
    private boolean isProfileVisible = false;

    // --- Search & Filter Variables ---
    private List<Product> allProducts = new ArrayList<>();
    private GridPane productGrid;
    private TextField searchField;
    private ComboBox<String> categoryFilter;
    private ComboBox<String> sortFilter;
    private Text resultCountText;

    // Theme Colors
    private final String ACCENT_COLOR = "#3498db";
    private final String TEXT_DARK = "#1e293b";
    private final String TEXT_MUTED = "#64748b";

    public StackPane createHomePage(Stage primaryStage) {
        this.mainStage = primaryStage;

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
        Button productsBtn = createSidebarButton("🌐", "All Products", false);
        Button myProductsBtn = createSidebarButton("📦", "My Products", false);
        Button addProductBtn = createSidebarButton("➕", "Add Product", false);
        Button notificationsBtn = createSidebarButton("🔔", "Notifications", false);
        Button analyticsBtn = createSidebarButton("📈", "Analytics", false);

        Region sidebarSpacer = new Region();
        VBox.setVgrow(sidebarSpacer, Priority.ALWAYS);

        Button settingsBtn = createSidebarButton("⚙", "Settings/Plans", false);
        Button contactBtn = createSidebarButton("💬", "Contact Support", false);

        // Navigation Action Routing
        productsBtn.setOnAction(e -> navigate(new ProductInventoryPage().createScene(mainStage)));
        notificationsBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));
        analyticsBtn.setOnAction(e -> navigate(new analyticsPage_bo().createScene(mainStage)));
        contactBtn.setOnAction(e -> navigate(new chatbotPage().createScene(mainStage)));

        myProductsBtn.setOnAction(e -> {
            MyProductsPage vendorPage = new MyProductsPage();
            navigate(vendorPage.createScene(mainStage));
        });

        addProductBtn.setOnAction(e -> navigate(new addProduct().createScene(mainStage)));

        // Settings/Plans Navigation Logic
        settingsBtn.setOnAction(e -> {
            planPage plan = new planPage();
            Runnable onNext = () -> {
                navigate(new paymentpage().createPaymentScene(
                    mainStage,
                    () -> System.out.println("Payment Success"),
                    () -> navigate(plan.createScene(
                        () -> System.out.println("Next"),
                        () -> navigate(this.createHomePage(mainStage))
                    ))
                ));
            };
            Runnable onBack = () -> navigate(this.createHomePage(mainStage));
            navigate(plan.createScene(onNext, onBack));
        });

        // ✅ REMOVED: Dashboard and Drivers buttons from the layout assembly
        sidebar.getChildren().addAll(
            brandLogo, productsBtn, myProductsBtn, addProductBtn,
            notificationsBtn, analyticsBtn, sidebarSpacer, settingsBtn, contactBtn
        );
        mainLayout.setLeft(sidebar);

        // ==========================================
        // 2. TOP BAR & SEARCH
        // ==========================================
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 2);");

        Text pageTitle = new Text("Dashboard Overview");
        pageTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        pageTitle.setFill(Color.web(TEXT_DARK));

        Region topSpacer1 = new Region();
        HBox.setHgrow(topSpacer1, Priority.ALWAYS);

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
            if (newV) searchBox.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 20; -fx-padding: 8 15; -fx-border-color: #3498db; -fx-border-radius: 20; -fx-border-width: 1.5; -fx-effect: dropshadow(gaussian, rgba(52,152,219,0.3), 8, 0, 0, 0);");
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
        // 3. MAIN CONTENT
        // ==========================================
        VBox mainContent = new VBox(25);
        mainContent.setPadding(new Insets(30));

        HBox statsRow = new HBox(20);
        statsRow.getChildren().addAll(
            createStatCard("Total Products", "16", "📦", "#3498db"),
            createStatCard("Active Orders", "5", "🛒", "#2ecc71"),
            createStatCard("Total Revenue", "₹1,240", "💰", "#9b59b6"),
            createStatCard("Fleet Drivers", "4", "🚚", "#f1c40f")
        );

        HBox filterBar = new HBox(15);
        filterBar.setAlignment(Pos.CENTER_LEFT);

        Text gridTitle = new Text("Product Inventory");
        gridTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        gridTitle.setFill(Color.web(TEXT_DARK));

        resultCountText = new Text("Showing 0 results");
        resultCountText.setFont(Font.font("Arial", 14));
        resultCountText.setFill(Color.web(TEXT_MUTED));

        Region filterSpacer = new Region();
        HBox.setHgrow(filterSpacer, Priority.ALWAYS);

        categoryFilter = new ComboBox<>();
        categoryFilter.getItems().addAll("All Categories", "Groceries", "Fresh Produce", "Dairy Products", "Snacks & Namkeen", "Spices & Masala", "Beverages", "Packaged Foods", "Personal Care", "Home Essentials", "Stationery", "Hardware & Tools", "Electronics", "Clothing", "Local Handmade Products", "Other");
        categoryFilter.setValue("All Categories");
        categoryFilter.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-cursor: hand;");

        sortFilter = new ComboBox<>();
        sortFilter.getItems().addAll("Sort by: Newest", "Price: Low to High", "Price: High to Low");
        sortFilter.setValue("Sort by: Newest");
        sortFilter.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-radius: 6; -fx-background-radius: 6; -fx-cursor: hand;");

        filterBar.getChildren().addAll(gridTitle, resultCountText, filterSpacer, categoryFilter, sortFilter);

        productGrid = new GridPane();
        productGrid.setHgap(25);
        productGrid.setVgap(25);

        mainContent.getChildren().addAll(statsRow, filterBar, productGrid);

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

        // ✅ FIXED: Connected to central factory engine to match global lookups
        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, allProducts);

        rootStack.getChildren().addAll(mainLayout, fab, profilePopup);

        // Load Data
        loadDataWithSpinner();

        // Filter Action Property Change Listeners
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

    private void navigate(Parent root) {
        if (mainStage != null && mainStage.getScene() != null) {
            mainStage.getScene().setRoot(root);
        }
    }

    private void loadDataWithSpinner() {
        productGrid.getChildren().clear();

        VBox loadingState = new VBox(15);
        loadingState.setAlignment(Pos.CENTER);
        loadingState.setPadding(new Insets(60));
        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setStyle("-fx-progress-color: " + ACCENT_COLOR + ";");
        Text loadTxt = new Text("Loading products...");
        loadTxt.setFont(Font.font("Arial", 14));
        loadTxt.setFill(Color.web(TEXT_MUTED));
        loadingState.getChildren().addAll(spinner, loadTxt);
        productGrid.add(loadingState, 0, 0);
        GridPane.setColumnSpan(loadingState, 4);

        Task<List<Product>> task = new Task<>() {
    @Override
    protected List<Product> call() throws Exception {
        return new ProductDao().getDataList("Product");
    }
};

        task.setOnSucceeded(e -> {
            List<Product> fetchedData = task.getValue();
            if (fetchedData != null) {
                allProducts.clear();
                allProducts.addAll(fetchedData);

                // ✅ RE-SYNC: Refreshes card items metric counts when database pipeline finishes fetching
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
            Text emptyTitle = new Text("No Products Found");
            emptyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 20));
            emptyTitle.setFill(Color.web(TEXT_DARK));
            Text emptySub = new Text("Try changing filters or add a new product.");
            emptySub.setFont(Font.font("Arial", 15));
            emptySub.setFill(Color.web(TEXT_MUTED));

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
    productCard.setPrefSize(240, 340);
    productCard.setStyle(
        "-fx-background-color: #ffffff; " +
        "-fx-background-radius: 15; " +
        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4); " +
        "-fx-border-color: #f1f5f9; -fx-border-radius: 15; -fx-border-width: 1;"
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
        // Use the new helper logic to get the path
        String imageStr = p.getImage(); 

        if (imageStr != null && !imageStr.isEmpty() && !imageStr.contains("via.placeholder")) {
            // Standardize path: remove leading slash for resource loading
            String resourcePath = imageStr.startsWith("/") ? imageStr.substring(1) : imageStr;
            
            // Try loading as a classpath resource first (best for compiled JARs/builds)
            InputStream stream = getClass().getClassLoader().getResourceAsStream(resourcePath);
            
            if (stream != null) {
                productImage = new ImageView(new Image(stream));
            } else {
                // If not in resources, treat as a direct file path
                File file = new File(imageStr);
                if (file.exists()) {
                    productImage = new ImageView(new Image(file.toURI().toString()));
                } else {
                    // Final fallback to placeholder
                    productImage = new ImageView(new Image("https://via.placeholder.com/180", true));
                }
            }
        } else {
            productImage = new ImageView(new Image("https://via.placeholder.com/180", true));
        }
    } catch (Exception e) {
        System.err.println("Image Load Error: " + e.getMessage());
        productImage = new ImageView(new Image("https://via.placeholder.com/180", true));
    }

    productImage.setPreserveRatio(true);
    productImage.setFitWidth(150); 
    productImage.setFitHeight(150);
    imageContainer.getChildren().addAll(productImage, catTag);

    // --- Info Container and rest of your original UI code remains exactly the same ---
    VBox infoContainer = new VBox(8);
    infoContainer.setPadding(new Insets(15));

    Text productTitle = new Text(p.getProductName());
    productTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
    productTitle.setFill(Color.web(TEXT_DARK));

    Text productDesc = new Text(p.getProductDescription() != null ? p.getProductDescription() : "");
    productDesc.setFont(Font.font("Arial", 12));
    productDesc.setFill(Color.web(TEXT_MUTED));
    productDesc.setWrappingWidth(200);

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
    infoContainer.getChildren().addAll(productTitle, productDesc, spacer, bottomRow);
    VBox.setVgrow(infoContainer, Priority.ALWAYS);
    productCard.getChildren().addAll(imageContainer, infoContainer);

    // --- Transitions ---
    ScaleTransition stScale = new ScaleTransition(Duration.millis(200), productCard);
    TranslateTransition ttLift = new TranslateTransition(Duration.millis(200), productCard);

    productCard.setOnMouseEntered(e -> {
        stScale.setToX(1.02); stScale.setToY(1.02); stScale.playFromStart();
        ttLift.setToY(-5); ttLift.playFromStart();
    });
    productCard.setOnMouseExited(e -> {
        stScale.setToX(1.0); stScale.setToY(1.0); stScale.playFromStart();
        ttLift.setToY(0); ttLift.playFromStart();
    });

    return productCard;
}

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

    private VBox createStatCard(String title, String value, String iconStr, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefWidth(250);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 10, 0, 0, 3);");

        HBox top = new HBox();
        Text titleTxt = new Text(title); titleTxt.setFont(Font.font("Arial", 14)); titleTxt.setFill(Color.web(TEXT_MUTED));
        Region statSpacer = new Region(); HBox.setHgrow(statSpacer, Priority.ALWAYS);
        Text iconTxt = new Text(iconStr); iconTxt.setFont(Font.font(20));

        StackPane iconBg = new StackPane(iconTxt);
        iconBg.setPrefSize(40, 40);
        iconBg.setStyle("-fx-background-color: " + color + "22; -fx-background-radius: 10;");

        top.getChildren().addAll(titleTxt, statSpacer, iconBg);

        Text valueTxt = new Text(value);
        valueTxt.setFont(Font.font("Arial", FontWeight.BOLD, 26));
        valueTxt.setFill(Color.web(TEXT_DARK));

        card.getChildren().addAll(top, valueTxt);
        return card;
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