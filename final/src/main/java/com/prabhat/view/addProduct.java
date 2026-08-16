package com.prabhat.view;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.prabhat.controller.busscontroller;
import com.prabhat.model.Product;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

public class addProduct {

    private Stage mainStage;
    private File selectedFile;
    private busscontroller controller = new busscontroller();
    public static List<Product> productList = new ArrayList<>();
    
    // ROOT & PROFILE VARIABLES
    private StackPane rootStack;
    private VBox profilePopup;
    private boolean isProfileVisible = false;
    
    // UI Elements
    private ImageView imagePreview = new ImageView();
    private TextField productNameField, priceField, qtyField;
    private TextArea descriptionArea;
    private ComboBox<String> categoryBox;
    private Button saveButton;
    private Button saveDraftBtn;
    
    private VBox uploadBox;
    private Label uploadLabel;
    private Text uploadIcon;
    private HBox imageActionBox;

    // --- Live Preview Components ---
    private Text previewTitle, previewPrice;
    private Label previewQtyTag;
    private ImageView previewImage;

    // Colors
    private final String ACCENT_COLOR = "#3498db";
    private final String TEXT_DARK = "#1e293b";
    private final String TEXT_MUTED = "#64748b";
    private final String SUCCESS_COLOR = "#10b981";
    private final String ERROR_COLOR = "#ef4444";

    // MASTER CATEGORY LIST
    private List<String> allCategories = List.of(
        "Groceries", "Fresh Produce", "Dairy Products", "Snacks & Namkeen",
        "Spices & Masala", "Beverages", "Packaged Foods", "Personal Care",
        "Home Essentials", "Stationery", "Hardware & Tools", "Electronics",
        "Clothing", "Local Handmade Products", "Other"
    );

    public Parent createScene(Stage stage) {
        this.mainStage = stage;
        
        rootStack = new StackPane();
        
        HBox splitLayout = new HBox();
        splitLayout.setStyle("-fx-background-color: #f1f5f9;");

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

        // ✅ REMOVED: Dashboard and Drivers Fleet sidebar options completely
        Button productsBtn = createSidebarButton("🌐", "All Products", false); 
        Button myProductsBtn = createSidebarButton("📦", "My Products", false);
        Button addProductBtn = createSidebarButton("➕", "Add Product", true); // ACTIVE
        Button notificationsBtn = createSidebarButton("🔔", "Notifications", false);
        Button analyticsBtn = createSidebarButton("📈", "Analytics", false);
        
        Region sideSpacer = new Region();
        VBox.setVgrow(sideSpacer, Priority.ALWAYS);
        
        Button settingsBtn = createSidebarButton("⚙", "Settings/Plans", false);
        Button contactBtn = createSidebarButton("💬", "Contact Support", false);

        // Sidebar Navigation Handling System (Dashboard and Fleet routes removed)
        productsBtn.setOnAction(e -> navigate(new ProductInventoryPage().createScene(mainStage)));
        myProductsBtn.setOnAction(e -> navigate(new MyProductsPage().createScene(mainStage)));
        notificationsBtn.setOnAction(e -> navigate(new notification_bo().createScene(mainStage)));
        analyticsBtn.setOnAction(e -> navigate(new analyticsPage_bo().createScene(mainStage)));
        contactBtn.setOnAction(e -> navigate(new chatbotPage().createScene(mainStage)));
        
        settingsBtn.setOnAction(e -> {
            planPage plan = new planPage();
            Runnable onNext = () -> {
                navigate(new paymentpage().createPaymentScene(
                    mainStage, 
                    () -> System.out.println("Payment confirmed"), 
                    () -> navigate(plan.createScene(() -> System.out.println("Next"), () -> navigate(new ProductInventoryPage().createScene(mainStage))))) // Fallback to inventory
                );
            };
            Runnable onBack = () -> navigate(new ProductInventoryPage().createScene(mainStage));
            navigate(plan.createScene(onNext, onBack));
        });

        // ✅ REMOVED: dashboardBtn and driversBtn layout items from side drawer tree
        sidebar.getChildren().addAll(
            brandLogo, productsBtn, myProductsBtn, addProductBtn, 
            notificationsBtn, analyticsBtn, sideSpacer, settingsBtn, contactBtn
        );

        // ==========================================
        // 2. MAIN CONTENT AREA
        // ==========================================
        VBox mainArea = new VBox();
        HBox.setHgrow(mainArea, Priority.ALWAYS);

        // --- TOP BAR MODULE ---
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setStyle("-fx-background-color: #ffffff; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.03), 10, 0, 0, 2);");

        HBox searchBox = new HBox(10);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 20; -fx-padding: 8 15;");
        Text searchIcon = new Text("🔍"); searchIcon.setFill(Color.web("#94a3b8"));
        TextField searchField = new TextField();
        searchField.setPromptText("Search products...");
        searchField.setStyle("-fx-background-color: transparent; -fx-pref-width: 200; -fx-font-size: 14px;");
        searchBox.getChildren().addAll(searchIcon, searchField);

        Region topSpacer = new Region();
        HBox.setHgrow(topSpacer, Priority.ALWAYS);

        saveDraftBtn = new Button("Save Draft");
        styleOutlineButton(saveDraftBtn);

        saveButton = new Button("Add Product");
        stylePrimaryButton(saveButton);
        saveButton.setDisable(true);

        Button profileIconBtn = createIconBtn("👤");
        profileIconBtn.setOnAction(e -> toggleProfilePopup());

        topBar.getChildren().addAll(searchBox, topSpacer, saveDraftBtn, saveButton, profileIconBtn);

        // --- TWO COLUMN FORM + PREVIEW INTEGRATION WORKSPACE ---
        HBox workspaceLayout = new HBox(40);
        workspaceLayout.setPadding(new Insets(40, 60, 40, 60));
        workspaceLayout.setAlignment(Pos.TOP_CENTER);
        
        initializeFields();

        // COLUMN 1: Real-Time Live Preview Card Panel
        VBox leftPreviewColumn = new VBox(20);
        leftPreviewColumn.setAlignment(Pos.TOP_CENTER);
        leftPreviewColumn.setPrefWidth(300);
        
        Text previewHeading = new Text("Live Card Preview");
        previewHeading.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        previewHeading.setFill(Color.web(TEXT_DARK));
        
        VBox liveCard = buildLivePreviewCard();
        leftPreviewColumn.getChildren().addAll(previewHeading, liveCard);

        // COLUMN 2: Full Detailed Input Form Card Block
        VBox rightFormFieldsColumn = new VBox(25);
        HBox.setHgrow(rightFormFieldsColumn, Priority.ALWAYS);

        VBox basicInfoCard = createCard("Basic Information");
        basicInfoCard.getChildren().addAll(
            createInputGroup("Product Name *", productNameField),
            createInputGroup("Description", descriptionArea)
        );

        VBox pricingCard = new VBox(25);
        pricingCard.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12; -fx-padding: 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.02), 10, 0, 0, 4);");
        Text pricingTitle = new Text("Pricing & Inventory");
        pricingTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16)); pricingTitle.setFill(Color.web("#0f172a"));
        
        HBox priceQtyRow = new HBox(20);
        VBox pBox = createInputGroup("Price (₹) *", priceField); HBox.setHgrow(pBox, Priority.ALWAYS);
        VBox qBox = createInputGroup("Available Quantity *", qtyField); HBox.setHgrow(qBox, Priority.ALWAYS);
        priceQtyRow.getChildren().addAll(pBox, qBox);
        pricingCard.getChildren().addAll(pricingTitle, priceQtyRow);

        VBox mediaCard = createCard("Product Media *");
        mediaCard.getChildren().add(createImageUploadSection(stage));

        VBox organizeCard = createCard("Organization");
        organizeCard.getChildren().add(createInputGroup("Category *", categoryBox));

        rightFormFieldsColumn.getChildren().addAll(basicInfoCard, pricingCard, mediaCard, organizeCard);
        
        workspaceLayout.getChildren().addAll(leftPreviewColumn, rightFormFieldsColumn);

        ScrollPane scrollPane = new ScrollPane(workspaceLayout);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.getStylesheets().add(createScrollStyle());

        mainArea.getChildren().addAll(topBar, scrollPane);
        splitLayout.getChildren().addAll(sidebar, mainArea);
        
        rootStack.getChildren().add(splitLayout);

        // ==========================================
        // CONNECTED DETACHED COMPONENT SYSTEM FACTORY
        // ==========================================
        profilePopup = ProfilePopupFactory.buildProfilePopup(mainStage, productList);
        rootStack.getChildren().add(profilePopup);

        // Synchronize listeners & validation engines
        setupValidation();
        setupSaveAction();
        setupRealTimePreviewListeners();

        // View Entrance Animation Sequences
        splitLayout.setOpacity(0);
        splitLayout.setTranslateY(15);
        FadeTransition ft = new FadeTransition(Duration.millis(600), splitLayout);
        ft.setToValue(1.0);
        TranslateTransition tt = new TranslateTransition(Duration.millis(600), splitLayout);
        tt.setToY(0);
        new ParallelTransition(ft, tt).play();

        return rootStack;
    }

    private void toggleProfilePopup() {
        isProfileVisible = !isProfileVisible;
        ProfilePopupFactory.togglePopup(profilePopup, isProfileVisible);
    }

    private Button createIconBtn(String icon) {
        Button btn = new Button(icon);
        btn.setStyle("-fx-background-color: #f1f5f9; -fx-background-radius: 50%; -fx-font-size: 16px; -fx-min-width: 40px; -fx-min-height: 40px; -fx-cursor: hand;");
        return btn;
    }

    private void navigate(Parent root) {
        if (mainStage != null) {
            Scene scene = new Scene(root, mainStage.getWidth(), mainStage.getHeight());
            mainStage.setScene(scene);
        }
    }

    private void setupSaveAction() {
        saveButton.setOnAction(e -> {
            String productName = productNameField.getText().trim();
            String productDescription = descriptionArea.getText().trim();
            String productPrice = priceField.getText().trim();
            String qtyStr = qtyField.getText().trim();
            String chosenCategory = categoryBox.getSelectionModel().getSelectedItem();
            
            if (chosenCategory == null) {
                chosenCategory = categoryBox.getEditor().getText().trim();
            }
            
            final String finalCategory = chosenCategory;

            try {
                double price = Double.parseDouble(productPrice);
                int quantity = qtyStr.isEmpty() ? 0 : Integer.parseInt(qtyStr);

                Map<String, Object> prodData = new HashMap<>();
                prodData.put("productName", productName);
                prodData.put("productDescription", productDescription);
                prodData.put("productPrice", productPrice);
                prodData.put("productQuantity", quantity);
                prodData.put("productCategory", finalCategory);
                
                if (welcomePage.userEmail != null) {
                    prodData.put("uploadedBy", welcomePage.userEmail.trim().toLowerCase());
                } else {
                    prodData.put("uploadedBy", "sujata@nukkaddrop.com"); 
                }

                List<String> firestoreMediaList = new ArrayList<>();
if (selectedFile != null) {
    // This ensures the path in Firestore is ALWAYS relative, 
    // regardless of where the app is installed.
    String safeFileName = selectedFile.getName().toLowerCase().replace(" ", "_");
    firestoreMediaList.add("/Assets/image/" + safeFileName);
} else {
    firestoreMediaList.add("/Assets/image/placeholder.png");
}
prodData.put("mediaList", firestoreMediaList);

                saveButton.setText("Uploading to Cloud...");
                saveButton.setDisable(true);

                controller.addBussinessProd(prodData);

                new Thread(() -> {
                    try {
                        com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                        String documentId = productName.toLowerCase().replaceAll("[^a-z0-9_ ]", "").replace(" ", "_");

                        db.collection("Product").document(documentId).set(prodData).get();

                        // ✅ FIXED LANDING: Routes straight back to All Products directory list after a successful document upload
                        Platform.runLater(() -> navigate(new ProductInventoryPage().createScene(mainStage)));

                    } catch (Exception ex) {
                        System.err.println("Firestore Broadcaster Dropped: " + ex.getMessage());
                        Platform.runLater(() -> {
                            saveButton.setText("Add Product");
                            saveButton.setDisable(false);
                        });
                    }
                }).start();

            } catch (NumberFormatException ex) {
                priceField.setStyle(getValidationStyle(false));
                qtyField.setStyle(getValidationStyle(false));
            }
        });
    }

    private void initializeFields() {
        productNameField = createStyledTextField("e.g. Wireless Headphones");
        
        categoryBox = new ComboBox<>();
        categoryBox.setEditable(true);
        categoryBox.setPromptText("Search or Select Category");
        categoryBox.setMaxWidth(Double.MAX_VALUE);
        categoryBox.getItems().addAll(allCategories);
        
        categoryBox.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 14px;");

        categoryBox.getEditor().textProperty().addListener((obs, oldVal, newVal) -> {
            if (categoryBox.getSelectionModel().getSelectedItem() != null && 
                categoryBox.getSelectionModel().getSelectedItem().equals(newVal)) {
                return;
            }

            Platform.runLater(() -> {
                if (newVal == null || newVal.isEmpty()) {
                    categoryBox.getItems().setAll(allCategories);
                    return;
                }
                List<String> filtered = new ArrayList<>();
                for (String cat : allCategories) {
                    if (cat.toLowerCase().contains(newVal.toLowerCase())) {
                        filtered.add(cat);
                    }
                }
                categoryBox.getItems().setAll(filtered);
                if (!categoryBox.getItems().isEmpty() && !categoryBox.isShowing() && categoryBox.getEditor().isFocused()) { 
                    categoryBox.show(); 
                }
            });
        });

        categoryBox.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                Platform.runLater(() -> {
                    categoryBox.getEditor().setText(newVal);
                    categoryBox.getEditor().positionCaret(newVal.length());
                    setupValidation(); 
                });
            }
        });

        descriptionArea = new TextArea();
        descriptionArea.setPromptText("Describe the product details, specs, etc.");
        descriptionArea.setPrefRowCount(4);
        descriptionArea.setWrapText(true);
        descriptionArea.setStyle("-fx-control-inner-background: #f8fafc; -fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 14px;");
        
        descriptionArea.focusedProperty().addListener((obs, oldV, newV) -> {
            if(newV) descriptionArea.setStyle("-fx-control-inner-background: #ffffff; -fx-background-color: #ffffff; -fx-border-color: " + ACCENT_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 14px; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.2), 8, 0, 0, 0);");
            else descriptionArea.setStyle("-fx-control-inner-background: #f8fafc; -fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: 14px;");
        });

        priceField = createStyledTextField("0.00");
        qtyField = createStyledTextField("0");
    }

    private void setupValidation() {
        Platform.runLater(() -> {
            String selectedCategory = categoryBox.getSelectionModel().getSelectedItem();
            if (selectedCategory == null) {
                selectedCategory = categoryBox.getEditor().getText();
            }

            boolean isValid = !productNameField.getText().trim().isEmpty() && 
                             !priceField.getText().trim().isEmpty() && 
                             !qtyField.getText().trim().isEmpty() &&
                             selectedCategory != null && !selectedCategory.trim().isEmpty() &&
                             selectedFile != null;
                             
            saveButton.setDisable(!isValid);
        });
    }

    private VBox buildLivePreviewCard() {
        VBox card = new VBox(12);
        card.setPadding(new Insets(15));
        card.setPrefSize(240, 340);
        card.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.04), 15, 0, 0, 4); -fx-border-color: #f1f5f9;");

        StackPane imgContainer = new StackPane();
        imgContainer.setPrefHeight(180);
        imgContainer.setStyle("-fx-background-color: #f8fafc; -fx-background-radius: 12 12 0 0;");

        previewImage = new ImageView(new Image("https://via.placeholder.com/150"));
        previewImage.setPreserveRatio(true);
        previewImage.setFitWidth(130); previewImage.setFitHeight(130);
        imgContainer.getChildren().add(previewImage);

        VBox meta = new VBox(6);
        previewTitle = new Text("Product Title");
        previewTitle.setFont(Font.font("Arial", FontWeight.BOLD, 15));
        previewTitle.setFill(Color.web("#1e293b"));

        previewQtyTag = new Label("○ Out of Stock");
        previewQtyTag.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-font-size: 11px;");

        previewPrice = new Text("₹0");
        previewPrice.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 16));
        previewPrice.setFill(Color.web("#10b981"));

        meta.getChildren().addAll(previewTitle, previewQtyTag, previewPrice);
        card.getChildren().addAll(imgContainer, meta);
        return card;
    }

    private void setupRealTimePreviewListeners() {
        productNameField.textProperty().addListener((obs, old, nv) -> {
            previewTitle.setText(nv.isEmpty() ? "Product Title" : nv);
            setupValidation();
        });
        priceField.textProperty().addListener((obs, old, nv) -> {
            previewPrice.setText(nv.isEmpty() ? "₹0" : "₹" + nv);
            setupValidation();
        });
        qtyField.textProperty().addListener((obs, old, nv) -> {
            try {
                int qty = Integer.parseInt(nv);
                previewQtyTag.setText(qty > 0 ? "● In Stock" : "○ Out of Stock");
                previewQtyTag.setStyle(qty > 0 ? "-fx-text-fill: #10b981; -fx-font-weight: bold; -fx-font-size: 11px;" : "-fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-font-size: 11px;");
            } catch (Exception e) {
                previewQtyTag.setText("○ Out of Stock");
                previewQtyTag.setStyle("-fx-text-fill: #ef4444; -fx-font-weight: bold; -fx-font-size: 11px;");
            }
            setupValidation();
        });
        
        priceField.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d*(\\.\\d*)?")) priceField.setText(oldV);
        });
        qtyField.textProperty().addListener((obs, oldV, newV) -> {
            if (!newV.matches("\\d*")) qtyField.setText(oldV);
        });
    }

    private VBox createImageUploadSection(Stage stage) {
        uploadBox = new VBox(12);
        uploadBox.setAlignment(Pos.CENTER);
        uploadBox.setPadding(new Insets(30));
        uploadBox.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-style: dashed; -fx-border-width: 2; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: hand;");

        uploadIcon = new Text("📤"); 
        uploadIcon.setFont(Font.font(36));
        
        uploadLabel = new Label("Click to browse image");
        uploadLabel.setTextFill(Color.web("#64748b"));
        uploadLabel.setFont(Font.font("Arial", 14));

        imagePreview.setFitWidth(200);
        imagePreview.setFitHeight(200);
        imagePreview.setPreserveRatio(true);
        imagePreview.setStyle("-fx-background-radius: 8;");
        imagePreview.setVisible(false);
        imagePreview.setManaged(false);

        imageActionBox = new HBox(10);
        imageActionBox.setAlignment(Pos.CENTER);
        imageActionBox.setVisible(false);
        imageActionBox.setManaged(false);

        Button replaceBtn = new Button("Replace");
        replaceBtn.setStyle("-fx-background-color: #e0f2fe; -fx-text-fill: #0284c7; -fx-background-radius: 6; -fx-cursor: hand; -fx-padding: 6 12; -fx-font-weight: bold;");
        
        Button removeBtn = new Button("Remove");
        removeBtn.setStyle("-fx-background-color: #fef2f2; -fx-text-fill: #ef4444; -fx-background-radius: 6; -fx-cursor: hand; -fx-padding: 6 12; -fx-font-weight: bold;");

        imageActionBox.getChildren().addAll(replaceBtn, removeBtn);
        uploadBox.getChildren().addAll(uploadIcon, uploadLabel, imagePreview, imageActionBox);

        Runnable triggerUpload = () -> {
    FileChooser fileChooser = new FileChooser();
    fileChooser.setTitle("Select Product Image");
    fileChooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
    
    File file = fileChooser.showOpenDialog(stage);
    if (file != null) {
        try {
            String safeFileName = file.getName().toLowerCase().replace(" ", "_");

            // 1. Copy to runtime (for immediate UI display)
            File runtimeDir = new File("target/classes/Assets/image");
            if (!runtimeDir.exists()) runtimeDir.mkdirs();
            File runtimeTargetFile = new File(runtimeDir, safeFileName);
            Files.copy(file.toPath(), runtimeTargetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            // 2. Copy to source (for persistence across rebuilds)
            File sourceDir = new File("src/main/resources/Assets/image");
            if (!sourceDir.exists()) sourceDir.mkdirs();
            File sourceTargetFile = new File(sourceDir, safeFileName);
            Files.copy(file.toPath(), sourceTargetFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            // 3. Keep a reference to the local file for UI previews
            selectedFile = runtimeTargetFile; 
            Image img = new Image(selectedFile.toURI().toString());
            imagePreview.setImage(img);
            previewImage.setImage(img); 
            
            // 4. Update UI visibility
            uploadIcon.setVisible(false); uploadIcon.setManaged(false);
            uploadLabel.setVisible(false); uploadLabel.setManaged(false);
            
            imagePreview.setVisible(true); imagePreview.setManaged(true);
            imageActionBox.setVisible(true); imageActionBox.setManaged(true);
            
            uploadBox.setStyle("-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-style: solid; -fx-border-width: 1; -fx-border-radius: 12; -fx-background-radius: 12;");
            
            // IMPORTANT: Trigger re-validation to enable the "Add Product" button
            setupValidation();

            System.out.println("DEBUG: Image stored locally. Relative Path: /Assets/image/" + safeFileName);

        } catch (Exception ex) {
            System.err.println("Enterprise dynamic file cloning module failed: " + ex.getMessage());
        }
    }
};

        uploadBox.setOnMouseClicked(e -> { if(selectedFile == null) triggerUpload.run(); });
        replaceBtn.setOnAction(e -> triggerUpload.run());

        removeBtn.setOnAction(e -> {
            selectedFile = null;
            imagePreview.setImage(null);
            previewImage.setImage(new Image("https://via.placeholder.com/150")); 
            
            uploadIcon.setVisible(true); uploadIcon.setManaged(true);
            uploadLabel.setVisible(true); uploadLabel.setManaged(true);
            
            imagePreview.setVisible(false); imagePreview.setManaged(false);
            imageActionBox.setVisible(false); imageActionBox.setManaged(false);
            
            uploadBox.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-style: dashed; -fx-border-width: 2; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: hand;");
            setupValidation();
        });

        uploadBox.setOnMouseEntered(e -> { if(selectedFile == null) uploadBox.setStyle("-fx-background-color: #f1f5f9; -fx-border-color: #0072ff; -fx-border-style: dashed; -fx-border-width: 2; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: hand;"); });
        uploadBox.setOnMouseExited(e -> { if(selectedFile == null) uploadBox.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-style: dashed; -fx-border-width: 2; -fx-border-radius: 12; -fx-background-radius: 12; -fx-cursor: hand;"); });

        return uploadBox;
    }

    private VBox createCard(String titleText) {
        VBox card = new VBox(20);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #e2e8f0; -fx-border-radius: 12; -fx-padding: 25; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.02), 10, 0, 0, 4);");
        Text title = new Text(titleText);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        title.setFill(Color.web("#0f172a"));
        card.getChildren().add(title);
        return card;
    }

    private TextField createStyledTextField(String prompt) {
        TextField tf = new TextField(); tf.setPromptText(prompt);
        tf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 15; -fx-font-size: 14px; -fx-text-fill: #0f172a;");
        tf.focusedProperty().addListener((obs, oldV, newV) -> {
            if(newV) tf.setStyle("-fx-background-color: #ffffff; -fx-border-color: #0072ff; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 15; -fx-font-size: 14px; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.2), 8, 0, 0, 0);");
            else tf.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 15; -fx-font-size: 14px;"); 
        });
        return tf;
    }

    private String getValidationStyle(boolean isValid) {
        return isValid ? 
            "-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 15; -fx-font-size: 14px;" : 
            "-fx-background-color: #fef2f2; -fx-border-color: " + ERROR_COLOR + "; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 10 15; -fx-font-size: 14px;";
    }

    private VBox createInputGroup(String labelStr, Control field) {
        Text label = new Text(labelStr); label.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 13)); label.setFill(Color.web("#475569"));
        return new VBox(6, label, field);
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

    private void stylePrimaryButton(Button btn) {
        btn.setPrefHeight(40); btn.setPadding(new Insets(0, 25, 0, 25));
        String normal = "-fx-background-color: linear-gradient(to right, #0072ff, #00c6ff); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand;";
        String hover = "-fx-background-color: linear-gradient(to right, #005bcf, #00a4e6); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 8; -fx-cursor: hand; -fx-effect: dropshadow(gaussian, rgba(0, 114, 255, 0.4), 10, 0, 0, 4);";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover)); btn.setOnMouseExited(e -> btn.setStyle(normal));
    }

    private void styleOutlineButton(Button btn) {
        btn.setPrefHeight(40); btn.setPadding(new Insets(0, 20, 0, 20));
        String normal = "-fx-background-color: white; -fx-border-color: #cbd5e1; -fx-border-radius: 8; -fx-text-fill: #334155; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        String hover = "-fx-background-color: #f8fafc; -fx-border-color: #94a3b8; -fx-border-radius: 8; -fx-text-fill: #0f172a; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;";
        btn.setStyle(normal);
        btn.setOnMouseEntered(e -> btn.setStyle(hover)); btn.setOnMouseExited(e -> btn.setStyle(normal));
    }

    private String createScrollStyle() {
        return "data:text/css,.scroll-pane > .viewport { -fx-background-color: transparent; } .scroll-pane { -fx-background-color: transparent; } .scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8; } .scroll-bar:vertical .thumb { -fx-background-color: #cbd5e1; -fx-background-radius: 4; } .scroll-bar:horizontal { -fx-opacity: 0; }";
    }
}