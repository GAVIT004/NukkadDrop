package com.prabhat.view;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.dao.OrderDAO;
import com.prabhat.dao.ProductDao;
import com.prabhat.model.OrderData;
import com.prabhat.model.Product;

import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;
import javafx.util.Duration;

public class homepage extends Application {

    private Stage mainStage;
    private StackPane rootStack;
    private VBox profilePopup;
    private List<Product> list = new ArrayList<>();
    private VBox dynamicContentArea;
    private TextField searchBar;
    private BorderPane mainOuterLayout;

    // In-memory cart to store items programmatically
    private final Map<String, Integer> cartMap = new HashMap<>();
    private Button cartBtn;

    // Global tracking button and state reference to handle the dynamic bell notifications badge
    private Button notificationBtn;
    private static boolean hasReadNotificationsThisSession = false;

    // Static counter variable to capture real-time checkout changes across views
    private static int sessionUpdateCount = 0;

    public static void setSessionUpdateCount(int count) {
        sessionUpdateCount = count;
        hasReadNotificationsThisSession = false; 
    }

    public homepage() {
    try {
        System.out.println("DEBUG: Homepage constructor called.");
        // We use ProductDao just like in your working Business Owner page
        this.list = new ProductDao().getDataList("Product");
        
        System.out.println("DEBUG: Total products successfully fetched into list: " + list.size());
    } catch (Exception e) {
        System.err.println("DAO Error in constructor: " + e.getMessage());
        e.printStackTrace();
    }
}

    @Override
    public void start(Stage primaryStage) {
        this.mainStage = primaryStage;

        mainOuterLayout = new BorderPane();
        mainOuterLayout.setStyle("-fx-background-color: #F8FAFC;");

        // ======= Global Top Bar Section (Stays permanently accessible) =======
        HBox topBar = createGlobalTopBar();
        mainOuterLayout.setTop(topBar);

        // Core Dynamic Presentation Panel
        dynamicContentArea = new VBox(35);
        dynamicContentArea.setPadding(new Insets(30, 50, 40, 50));
        dynamicContentArea.setStyle("-fx-background-color: transparent;");

        // App Catalog Entry Views
        showMainCatalogView();

        rootStack = new StackPane(mainOuterLayout);
        Scene scene = new Scene(rootStack, 1550, 850);
        primaryStage.setTitle("NukkadDrop - Unified Dashboard");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Sync Firestore asynchronously right after screen initialization parameters load
        fetchLiveNotificationBadgeMetrics(welcomePage.userEmail);
    }

    private HBox createGlobalTopBar() {
        HBox topBar = new HBox(15);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setStyle("-fx-background-color: #0F172A; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 4);");
        topBar.setAlignment(Pos.CENTER_LEFT);

        Label appName = new Label("NukkadDrop");
        appName.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 26));
        appName.setTextFill(Color.web("#38BDF8"));

        searchBar = new TextField();
        searchBar.setPromptText("🔍 Search premium handmade products...");
        searchBar.setPrefWidth(420);
        searchBar.setStyle("-fx-background-radius: 30; -fx-padding: 10 18; -fx-background-color: #1E293B; -fx-text-fill: white; -fx-prompt-text-fill: #94A3B8;");

        searchBar.textProperty().addListener((observable, oldValue, newValue) -> {
            if (mainOuterLayout.getCenter() instanceof ScrollPane) {
                buildCategorizedCatalog(newValue);
            }
        });

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        // Initialized button globally
        notificationBtn = new Button("🔔");
        Button historyBtn = new Button("📜 History");
        Button supportBtn = new Button("❓ Support");
        cartBtn = new Button("🛒 Cart (0)");
        Button profileBtn = new Button("👤 Profile");

        styleIconButton(notificationBtn);
        styleIconButton(historyBtn);
        styleIconButton(supportBtn);
        styleIconButton(cartBtn);
        styleIconButton(profileBtn);

        // CLICK DISAPPEAR LOGIC: Clear all update state trackers upon view launch
        notificationBtn.setOnAction(e -> {
            hasReadNotificationsThisSession = true;
            sessionUpdateCount = 0; 
            notificationBtn.setText("🔔"); 
            styleIconButton(notificationBtn); 
            com.prabhat.view.notification.show(mainStage);
        });

        historyBtn.setOnAction(e -> new HistoryPageFinal().start(mainStage));
        supportBtn.setOnAction(e -> helpsupport.show(mainStage));

        cartBtn.setOnAction(e -> {
            CartPage cartView = new CartPage(mainStage, cartMap, list, this);
            mainStage.setScene(cartView.createCartPage());
        });

        profileBtn.setOnAction(e -> toggleProfilePopup());

        topBar.getChildren().addAll(appName, leftSpacer, searchBar, rightSpacer,
                notificationBtn, historyBtn, supportBtn, cartBtn, profileBtn);
        return topBar;
    }

    private void fetchLiveNotificationBadgeMetrics(String email) {
        if (sessionUpdateCount > 0 && !hasReadNotificationsThisSession) {
            notificationBtn.setText("🔔 (" + sessionUpdateCount + ")");
            notificationBtn.setStyle("-fx-background-color: #1E293B; -fx-text-fill: #F59E0B; -fx-background-radius: 20px; -fx-font-weight: bold; -fx-padding: 8 16; -fx-cursor: hand;");
            return;
        }

        if (email == null || hasReadNotificationsThisSession)
            return;

        new Thread(() -> {
            try {
                List<OrderData> history = new OrderDAO().getUserOrderHistory(email);
                String todayDateStr = java.time.LocalDate.now().toString();
                long currentUnreadAlertsCount = 0;

                if (history != null) {
                    for (OrderData order : history) {
                        if (order.getTotalAmount() != null 
                                && order.getTotalAmount().contains("(COD)") 
                                && todayDateStr.equals(order.getDate())) {
                            currentUnreadAlertsCount++;
                        }
                    }
                }

                final long finalBadgeValue = currentUnreadAlertsCount;
                Platform.runLater(() -> {
                    if (finalBadgeValue > 0 && !hasReadNotificationsThisSession) {
                        notificationBtn.setText("🔔 (" + finalBadgeValue + ")");
                        notificationBtn.setStyle("-fx-background-color: #1E293B; -fx-text-fill: #F59E0B; -fx-background-radius: 20px; -fx-font-weight: bold; -fx-padding: 8 16; -fx-cursor: hand;");
                    }
                });
            } catch (Throwable t) {
                System.err.println("Notification Metric Thread Error: " + t.getMessage());
            }
        }).start();
    }

    public void showMainCatalogView() {
    dynamicContentArea.getChildren().clear();
    searchBar.setDisable(true); // Disable while loading

    // Show a loading indicator
    Label loadingLbl = new Label("Refreshing catalog...");
    dynamicContentArea.getChildren().add(loadingLbl);

    // Fetch fresh data asynchronously
    new Thread(() -> {
        try {
            // Force a fresh fetch from the server
            List<Product> freshList = new ProductDao().getDataList("Product");
            
            Platform.runLater(() -> {
                this.list = freshList; // Update your class-level list
                dynamicContentArea.getChildren().clear(); // Clear loading label

                // Re-add Hero Section
                VBox heroSection = new VBox(5);
                Label headline = new Label("Explore Local Masterpieces");
                headline.setFont(Font.font("System", FontWeight.BOLD, 32));
                headline.setTextFill(Color.web("#1E293B"));
                Label subheadline = new Label("Directly from native Indian micro-entrepreneurs and weavers");
                subheadline.setFont(Font.font("System", 16));
                subheadline.setTextFill(Color.web("#64748B"));
                heroSection.getChildren().addAll(headline, subheadline);
                
                dynamicContentArea.getChildren().add(heroSection);
                
                // Re-build UI
                searchBar.setDisable(false);
                buildCategorizedCatalog("");
            });
        } catch (Exception e) {
            Platform.runLater(() -> loadingLbl.setText("❌ Failed to load products."));
            e.printStackTrace();
        }
    }).start();

    ScrollPane mainScrollPane = new ScrollPane(dynamicContentArea);
    mainScrollPane.setFitToWidth(true);
    mainScrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-viewport-background: transparent;");

    mainOuterLayout.setCenter(mainScrollPane);
}

private void buildCategorizedCatalog(String searchQuery) {
        System.out.println("DEBUG: Building catalog. Current list size: " + list.size());
        
        if (dynamicContentArea.getChildren().size() > 1) {
            dynamicContentArea.getChildren().remove(1, dynamicContentArea.getChildren().size());
        }

        Map<String, List<Integer>> categoryMap = new HashMap<>();
        String filter = searchQuery.toLowerCase().trim();
        boolean hasMatches = false;

        for (int i = 0; i < list.size(); i++) {
            Product p = list.get(i);
            
            // DEBUG: See exactly what we are working with
            String name = p.getProductName() != null ? p.getProductName().toLowerCase() : "Unnamed";
            String cat = (p.getProductCategory() != null && !p.getProductCategory().isEmpty()) 
                         ? p.getProductCategory() : "Handmade Essentials";

            System.out.println("DEBUG: Checking Product: " + p.getProductName() + " | Cat: " + cat);

            if (filter.isEmpty() || name.contains(filter) || cat.toLowerCase().contains(filter)) {
                categoryMap.computeIfAbsent(cat, k -> new ArrayList<>()).add(i);
                hasMatches = true;
            }
        }

        if (!hasMatches) {
            System.out.println("DEBUG: No matches found for filter.");
            return;
        }

        // Build Sections
        for (Map.Entry<String, List<Integer>> entry : categoryMap.entrySet()) {
            System.out.println("DEBUG: Building UI section for: " + entry.getKey());
            
            VBox sectionRow = new VBox(15);
            HBox sectionHeader = new HBox();
            sectionHeader.setAlignment(Pos.BOTTOM_LEFT);
            Label categoryTitle = new Label("⚡ " + entry.getKey());
            categoryTitle.setFont(Font.font("System", FontWeight.BOLD, 22));
            categoryTitle.setTextFill(Color.web("#0F172A"));

            Region spacing = new Region();
            HBox.setHgrow(spacing, Priority.ALWAYS);
            Hyperlink viewAllLink = new Hyperlink("See All →");
            viewAllLink.setStyle("-fx-text-fill: #2196F3; -fx-font-weight: bold; -fx-underline: false;");

            sectionHeader.getChildren().addAll(categoryTitle, spacing, viewAllLink);

            FlowPane cardGrid = new FlowPane();
            cardGrid.setHgap(20);
            cardGrid.setVgap(20);
            cardGrid.setPrefWrapLength(1400);

            for (Integer productIndex : entry.getValue()) {
                cardGrid.getChildren().add(createPremiumProductCard(productIndex));
            }

            sectionRow.getChildren().addAll(sectionHeader, cardGrid);
            dynamicContentArea.getChildren().add(sectionRow);
        }
    }

    private VBox createPremiumProductCard(int index) {
    Product p = list.get(index);
    VBox card = new VBox(12);
    card.setPadding(new Insets(15));
    card.setPrefWidth(260);
    card.setMinWidth(260);
    card.setMaxWidth(260);
    card.setAlignment(Pos.TOP_CENTER);
    card.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.06), 12, 0, 0, 4);");

    StackPane imgContainer = new StackPane();
    imgContainer.setPrefSize(230, 180);
    imgContainer.setMinSize(230, 180);
    imgContainer.setMaxSize(230, 180);
    imgContainer.setStyle("-fx-background-color: #F8FAFC; -fx-background-radius: 12px; -fx-padding: 10;");

    // --- COMPLETE IMAGE LOADING LOGIC ---
    ImageView img = new ImageView();
    try {
        String pathString = p.getDisplayImage();
        System.out.println("DEBUG: Homepage loading image for " + p.getProductName() + ": " + pathString);
        
        if (pathString != null && !pathString.trim().isEmpty()) {
            if (pathString.toLowerCase().startsWith("http")) {
                img.setImage(new Image(pathString, 160, 150, true, true, true));
            } else {
                String cleanPath = pathString.startsWith("/") ? pathString.substring(1) : pathString;
                cleanPath = cleanPath.replace("\\", "/");

                InputStream stream = getClass().getClassLoader().getResourceAsStream(cleanPath);
                if (stream != null) {
                    img.setImage(new Image(stream));
                } else {
                    File localFile = new File("src/main/resources/" + cleanPath);
                    if (localFile.exists()) {
                        img.setImage(new Image(localFile.toURI().toString()));
                    } else {
                        System.err.println("❌ IMAGE MISSING: " + cleanPath);
                        img.setImage(new Image("https://via.placeholder.com/150", true));
                    }
                }
            }
        } else {
            img.setImage(new Image("https://via.placeholder.com/150", true));
        }
    } catch (Throwable t) {
        System.err.println("DEBUG: Image error: " + t.getMessage());
        img.setImage(new Image("https://via.placeholder.com/150", true));
    }

    img.setFitWidth(160);
    img.setFitHeight(150);
    img.setPreserveRatio(true);
    img.setSmooth(true);
    img.setCache(true); 
    imgContainer.getChildren().add(img);
    // ------------------------------------

    VBox metaContainer = new VBox(4);
    metaContainer.setAlignment(Pos.CENTER_LEFT);
    metaContainer.setPadding(new Insets(5, 5, 5, 5));

    Label title = new Label(p.getProductName());
    title.setFont(Font.font("System", FontWeight.BOLD, 16));
    title.setTextFill(Color.web("#1E293B"));

    Label qtyLabel = new Label(p.getProductQuantity() > 0 ? "● In Stock" : "○ Out of Stock");
    qtyLabel.setFont(Font.font("System", FontWeight.SEMI_BOLD, 11));
    qtyLabel.setTextFill(p.getProductQuantity() > 0 ? Color.web("#10B981") : Color.web("#EF4444"));

    HBox evaluationLine = new HBox();
    evaluationLine.setAlignment(Pos.CENTER_LEFT);
    Label price = new Label("₹" + p.getProductPrice());
    price.setTextFill(Color.web("#0F172A"));
    price.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 18));

    Region innerSpacer = new Region();
    HBox.setHgrow(innerSpacer, Priority.ALWAYS);

    Button actionView = new Button("👁 View");
    actionView.setStyle("-fx-background-color: #F1F5F9; -fx-text-fill: #475569; -fx-background-radius: 20; -fx-font-weight: bold; -fx-padding: 6 14; -fx-cursor: hand;");
    actionView.setOnAction(e -> showProductDetail(p));

    evaluationLine.getChildren().addAll(price, innerSpacer, actionView);
    metaContainer.getChildren().addAll(title, qtyLabel, evaluationLine);
    card.getChildren().addAll(imgContainer, metaContainer);

    // --- HOVER ANIMATION ---
    ScaleTransition hoverIn = new ScaleTransition(Duration.millis(150), card);
    hoverIn.setToX(1.03); hoverIn.setToY(1.03);

    ScaleTransition hoverOut = new ScaleTransition(Duration.millis(150), card);
    hoverOut.setToX(1.0); hoverOut.setToY(1.0);

    card.setOnMouseEntered(e -> {
        card.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.12), 20, 0, 0, 8);");
        hoverOut.stop(); hoverIn.playFromStart();
    });
    card.setOnMouseExited(e -> {
        card.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.06), 12, 0, 0, 4);");
        hoverIn.stop(); hoverOut.playFromStart();
    });

    return card;
}

    private void showProductDetail(Product p) {
        searchBar.setDisable(true);

        BorderPane detailPane = new BorderPane();
        detailPane.setStyle("-fx-background-color: #F8FAFC;");
        detailPane.setPadding(new Insets(40, 60, 40, 60));

        HBox splitBodyLayout = new HBox(50);
        splitBodyLayout.setAlignment(Pos.CENTER);

        VBox leftVisualBox = new VBox();
        leftVisualBox.setAlignment(Pos.CENTER);
        leftVisualBox.setPrefWidth(480);
        leftVisualBox.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 20px; -fx-padding: 30; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.05), 15, 0, 0, 6);");

        // --- UPDATED IMAGE LOADING LOGIC ---
    ImageView largeProductImage = new ImageView();
    try {
        String pathString = p.getDisplayImage();
        
        if (pathString != null && !pathString.trim().isEmpty()) {
            if (pathString.toLowerCase().startsWith("http")) {
                // Load from URL
                largeProductImage.setImage(new Image(pathString, 160, 150, true, true, true));
            } else {
                // Try classpath (resources)
                String cleanPath = pathString.startsWith("/") ? pathString.substring(1) : pathString;
                InputStream stream = getClass().getClassLoader().getResourceAsStream(cleanPath);
                
                if (stream != null) {
                    largeProductImage.setImage(new Image(stream));
                } else {
                    // FALLBACK: If missing from JAR/resources, check local disk directly
                    File localFile = new File("src/main/resources/" + cleanPath);
                    if (localFile.exists()) {
                        largeProductImage.setImage(new Image(localFile.toURI().toString()));
                    } else {
                        System.err.println("❌ IMAGE MISSING: " + cleanPath);
                        largeProductImage.setImage(new Image("https://via.placeholder.com/150"));
                    }
                }
            }
        } else {
            largeProductImage.setImage(new Image("https://via.placeholder.com/150"));
        }
    } catch (Throwable t) {
        largeProductImage.setImage(new Image("https://via.placeholder.com/150"));
    }

        largeProductImage.setFitWidth(360);
        largeProductImage.setFitHeight(360);
        largeProductImage.setPreserveRatio(true);
        largeProductImage.setSmooth(true);
        largeProductImage.setCache(true);
        leftVisualBox.getChildren().add(largeProductImage);

        // --- REST OF THE UI REMAINS THE SAME ---
        VBox rightDetailsInfoBox = new VBox(20);
        rightDetailsInfoBox.setPrefWidth(550);
        rightDetailsInfoBox.setAlignment(Pos.TOP_LEFT);

        String categoryText = (p.getProductCategory() != null) ? p.getProductCategory().toUpperCase() : "HANDMADE ITEM";
        Label categoryBadge = new Label(categoryText);
        categoryBadge.setStyle("-fx-background-color: #E0F2FE; -fx-text-fill: #0369A1; -fx-padding: 6 14; -fx-background-radius: 8; -fx-font-weight: bold; -fx-font-size: 11; -fx-letter-spacing: 1px;");

        Label productTitleLabel = new Label(p.getProductName());
        productTitleLabel.setFont(Font.font("System", FontWeight.BOLD, 36));
        productTitleLabel.setTextFill(Color.web("#0F172A"));

        Label productPriceLabel = new Label("₹" + p.getProductPrice());
        productPriceLabel.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 30));
        productPriceLabel.setTextFill(Color.web("#10B981"));

        VBox descriptionContainer = new VBox(8);
        Label descHeaderLabel = new Label("Product Description");
        descHeaderLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        descHeaderLabel.setTextFill(Color.web("#475569"));

        Label descContentLabel = new Label(p.getProductDescription());
        descContentLabel.setWrapText(true);
        descContentLabel.setMaxWidth(520);
        descContentLabel.setTextAlignment(TextAlignment.JUSTIFY);
        descContentLabel.setFont(Font.font("System", 15));
        descContentLabel.setTextFill(Color.web("#334155"));
        descContentLabel.setStyle("-fx-line-spacing: 5;");
        descriptionContainer.getChildren().addAll(descHeaderLabel, descContentLabel);

        HBox quantityControlRow = new HBox(12);
        quantityControlRow.setAlignment(Pos.CENTER_LEFT);

        Label quantityLabel = new Label("Quantity:");
        quantityLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        quantityLabel.setTextFill(Color.web("#475569"));

        TextField selectedQuantityField = new TextField("1");
        selectedQuantityField.setPrefWidth(45);
        selectedQuantityField.setAlignment(Pos.CENTER);
        selectedQuantityField.setEditable(false);
        selectedQuantityField.setStyle("-fx-background-radius: 6; -fx-font-weight: bold; -fx-padding: 6; -fx-border-color: #CBD5E1; -fx-border-radius: 6; -fx-background-color: white;");

        Button incrementButton = new Button("+");
        Button decrementButton = new Button("-");
        String counterButtonStyle = "-fx-background-color: #E2E8F0; -fx-font-weight: bold; -fx-background-radius: 6; -fx-padding: 6 12; -fx-cursor: hand; -fx-text-fill: #1E293B;";
        incrementButton.setStyle(counterButtonStyle);
        decrementButton.setStyle(counterButtonStyle);

        incrementButton.setOnAction(e -> selectedQuantityField
                .setText(String.valueOf(Integer.parseInt(selectedQuantityField.getText()) + 1)));
        decrementButton.setOnAction(e -> {
            int current = Integer.parseInt(selectedQuantityField.getText());
            if (current > 1)
                selectedQuantityField.setText(String.valueOf(current - 1));
        });
        quantityControlRow.getChildren().addAll(quantityLabel, decrementButton, selectedQuantityField, incrementButton);

        HBox operationsRowBox = new HBox(16);
        operationsRowBox.setPadding(new Insets(10, 0, 0, 0));

        Button directPurchaseButton = new Button("⚡ Secure Purchase");
        directPurchaseButton.setStyle("-fx-background-color: #38BDF8; -fx-text-fill: #0F172A; -fx-padding: 14 30; -fx-background-radius: 12; -fx-font-weight: bold; -fx-font-size: 15; -fx-cursor: hand;");
        directPurchaseButton.setOnAction(e -> {
            String selectedQty = selectedQuantityField.getText();
            String sellerEmail = (p.getUploadedBy() != null) ? p.getUploadedBy() : "sg@gmail.com"; 
            order1 addressPage = new order1();
            StackPane addressLayoutRoot = addressPage.createOrderPage(mainStage, p.getProductName(), p.getProductPrice(), selectedQty, sellerEmail);
            Scene addressScene = new Scene(addressLayoutRoot, 1550, 850);
            mainStage.setScene(addressScene);
        });

        Button addToCartButton = new Button("📥 Add to Cart");
        addToCartButton.setStyle("-fx-background-color: #1E293B; -fx-text-fill: #FFFFFF; -fx-padding: 14 30; -fx-background-radius: 12; -fx-font-weight: bold; -fx-font-size: 15; -fx-cursor: hand;");
        addToCartButton.setOnAction(e -> {
            int selectedQty = Integer.parseInt(selectedQuantityField.getText());
            cartMap.put(p.getProductName(), cartMap.getOrDefault(p.getProductName(), 0) + selectedQty);
            updateCartBadgeCount();
            Alert confirmation = new Alert(Alert.AlertType.INFORMATION);
            confirmation.setTitle("Cart Update");
            confirmation.setHeaderText(null);
            confirmation.setContentText("Added " + selectedQty + " unit(s) of " + p.getProductName() + " to your cart successfully!");
            confirmation.showAndWait();
        });

        Button catalogReturnButton = new Button("← Catalog");
        catalogReturnButton.setStyle("-fx-background-color: white; -fx-text-fill: #64748B; -fx-padding: 14 24; -fx-background-radius: 12; -fx-font-weight: bold; -fx-border-color: #E2E8F0; -fx-border-radius: 12; -fx-cursor: hand;");
        catalogReturnButton.setOnAction(e -> showMainCatalogView());

        operationsRowBox.getChildren().addAll(directPurchaseButton, addToCartButton, catalogReturnButton);

        rightDetailsInfoBox.getChildren().addAll(categoryBadge, productTitleLabel, productPriceLabel, new Separator(),
                descriptionContainer, quantityControlRow, operationsRowBox);
        splitBodyLayout.getChildren().addAll(leftVisualBox, rightDetailsInfoBox);

        detailPane.setCenter(splitBodyLayout);
        mainOuterLayout.setCenter(detailPane);
    }
    public void updateCartBadgeCount() {
        int totalCartItems = cartMap.values().stream().mapToInt(Integer::intValue).sum();
        cartBtn.setText("🛒 Cart (" + totalCartItems + ")");
    }

    public Scene getHomepageScene() {
        if (rootStack != null && rootStack.getScene() != null) {
            return rootStack.getScene();
        }
        return null;
    }

    private void toggleProfilePopup() {
        if (profilePopup != null && rootStack.getChildren().contains(profilePopup)) {
            rootStack.getChildren().remove(profilePopup);
            return;
        }

        profilePopup = new VBox(14);
        profilePopup.setPadding(new Insets(16));
        profilePopup.setStyle("-fx-background-color: #FFFFFF; -fx-background-radius: 12px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.15), 15, 0, 0, 6);");

        profilePopup.setPrefWidth(280); 
        profilePopup.setMaxWidth(280);
        profilePopup.setPrefHeight(VBox.USE_COMPUTED_SIZE);
        profilePopup.setMinHeight(VBox.USE_COMPUTED_SIZE);
        profilePopup.setMaxHeight(VBox.USE_COMPUTED_SIZE);
        VBox.setVgrow(profilePopup, Priority.NEVER);
        profilePopup.setAlignment(Pos.TOP_LEFT);

        HBox identityHeader = new HBox(10);
        identityHeader.setAlignment(Pos.CENTER_LEFT);

        StackPane avatarCircle = new StackPane();
        avatarCircle.setPrefSize(42, 42);
        avatarCircle.setMinSize(42, 42);
        avatarCircle.setStyle("-fx-background-color: #E0F2FE; -fx-background-radius: 50%;");
        Label avatarLetter = new Label("🏪"); 
        avatarLetter.setStyle("-fx-font-size: 16px;");
        avatarCircle.getChildren().add(avatarLetter);

        VBox userTitleBox = new VBox(2);
        Label shopNameLabel = new Label("Syncing...");
        shopNameLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        shopNameLabel.setTextFill(Color.web("#0F172A"));

        Label emailLabel = new Label(welcomePage.userEmail != null ? welcomePage.userEmail : "shop@nukkaddrop.com");
        emailLabel.setFont(Font.font("System", 11));
        emailLabel.setTextFill(Color.web("#94A3B8"));

        userTitleBox.getChildren().addAll(shopNameLabel, emailLabel);
        identityHeader.getChildren().addAll(avatarCircle, userTitleBox);

        VBox informationContent = new VBox(10);
        Label contactLabel = new Label("📞 Phone: Loading...");
        contactLabel.setFont(Font.font("System", 13));
        contactLabel.setTextFill(Color.web("#475569"));

        Label addressLabel = new Label("📍 Location: Loading...");
        addressLabel.setFont(Font.font("System", 13));
        addressLabel.setTextFill(Color.web("#475569"));
        addressLabel.setWrapText(true);

        informationContent.getChildren().addAll(contactLabel, addressLabel);

        if (welcomePage.userEmail != null) {
            new Thread(() -> {
                try {
                    String queryEmail = welcomePage.userEmail.trim().toLowerCase();
                    com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                    com.google.cloud.firestore.DocumentSnapshot snapshot = db.collection("Shopkeeper")
                                                                             .document(queryEmail)
                                                                             .get().get();
                    Platform.runLater(() -> {
                        if (snapshot.exists()) {
                            Map<String, Object> data = snapshot.getData();
                            if (data != null) {
                                shopNameLabel.setText(data.getOrDefault("shopName", "My Shop Studio").toString());
                                contactLabel.setText("📞 Phone: " + data.getOrDefault("phoneno", "Not Configured").toString());
                                addressLabel.setText("📍 Location: " + data.getOrDefault("address", "Not Configured").toString());
                            }
                        } else {
                            shopNameLabel.setText("Setup Store Profile");
                        }
                    });
                } catch (Exception e) { System.err.println("Profile lookup error: " + e.getMessage()); }
            }).start();
        }

        Button logoutBtn = new Button("🚪 Log Out Store");
        logoutBtn.setMaxWidth(Double.MAX_VALUE);
        logoutBtn.setStyle("-fx-background-color: #F8FAFC; -fx-text-fill: #EF4444; -fx-background-radius: 8px; -fx-font-weight: bold; -fx-padding: 8 0; -fx-border-color: #F1F5F9; -fx-border-radius: 8px; -fx-cursor: hand; -fx-font-size: 12;");
        logoutBtn.setOnAction(e -> {
            welcomePage.userEmail = null;
            new welcomePage().start(mainStage);
        });

        profilePopup.getChildren().addAll(identityHeader, new Separator(), informationContent, new Separator(), logoutBtn);
        StackPane.setAlignment(profilePopup, Pos.TOP_RIGHT);
        StackPane.setMargin(profilePopup, new Insets(65, 20, 0, 0));
        rootStack.getChildren().add(profilePopup);
    }

    private void styleIconButton(Button button) {
        button.setStyle("-fx-background-color: #1E293B; -fx-text-fill: #E2E8F0; -fx-background-radius: 20px; -fx-padding: 8 16; -fx-cursor: hand;");
    }

    public static void show(Stage stage) {
    new homepage().start(stage);
}
}