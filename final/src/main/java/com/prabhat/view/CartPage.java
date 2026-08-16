package com.prabhat.view;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.prabhat.dao.OrderDAO;
import com.prabhat.model.OrderData;
import com.prabhat.model.Product;

import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class CartPage {

    private final Stage mainStage;
    private final Map<String, Integer> cartMap;
    private final List<Product> productList;
    private final homepage homeInstance;

    private VBox cartItemsContainer;
    private Label subtotalLabel;
    private Label taxLabel;
    private Label totalLabel;

    public CartPage(Stage stage, Map<String, Integer> cartMap, List<Product> productList, homepage homeInstance) {
        this.mainStage = stage;
        this.cartMap = cartMap;
        this.productList = productList;
        this.homeInstance = homeInstance;
    }

    public Scene createCartPage() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F8FAFC;");

        // ======= Header Area =======
        HBox header = new HBox();
        header.setPadding(new Insets(20, 40, 20, 40));
        header.setStyle("-fx-background-color: #0F172A;");
        header.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("🛒 Your Shopping Cart");
        title.setFont(Font.font("System", FontWeight.BOLD, 24));
        title.setTextFill(Color.web("#38BDF8"));
        header.getChildren().add(title);
        root.setTop(header);

        // ======= Main Split Layout =======
        HBox mainLayout = new HBox(40);
        mainLayout.setPadding(new Insets(30, 50, 30, 50));
        mainLayout.setAlignment(Pos.TOP_CENTER);

        // Left Side: Scrollable List of Cart Items
        cartItemsContainer = new VBox(15);
        cartItemsContainer.setPrefWidth(850);

        ScrollPane scrollPane = new ScrollPane(cartItemsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(600);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-viewport-background: transparent;");

        // Right Side: Order Summary Card
        VBox summaryCard = createOrderSummaryCard();

        mainLayout.getChildren().addAll(scrollPane, summaryCard);
        root.setCenter(mainLayout);

        // Populate and render items explicitly once on load
        renderCartItems();

        return new Scene(root, 1550, 850);
    }

    private void renderCartItems() {
        cartItemsContainer.getChildren().clear();

        if (cartMap.isEmpty()) {
            VBox emptyBox = new VBox(15);
            emptyBox.setAlignment(Pos.CENTER);
            emptyBox.setPadding(new Insets(100, 0, 0, 0));

            Label emptyLabel = new Label("Your cart feels light! Let's add some items.");
            emptyLabel.setFont(Font.font("System", 18));
            emptyLabel.setTextFill(Color.web("#64748B"));

            Button backBtn = new Button("🛍 Continue Shopping");
            backBtn.setStyle("-fx-background-color: #38BDF8; -fx-text-fill: #0F172A; -fx-padding: 10 20; -fx-background-radius: 8; -fx-font-weight: bold; -fx-cursor: hand;");

            backBtn.setOnAction(e -> {
                homeInstance.showMainCatalogView();
                Scene homeScene = homeInstance.getHomepageScene();
                if (homeScene != null) {
                    mainStage.setScene(homeScene);
                }
            });

            emptyBox.getChildren().addAll(emptyLabel, backBtn);
            cartItemsContainer.getChildren().add(emptyBox);
            updateSummaryPrices(0);
            return;
        }

        populateCartRows();
        recalculateCartTotal();
    }

    private void recalculateCartTotal() {
        double calculatedSubtotal = 0;

        for (Map.Entry<String, Integer> entry : cartMap.entrySet()) {
            String productName = entry.getKey();
            int quantity = entry.getValue();

            Product p = productList.stream()
                    .filter(prod -> prod.getProductName().equals(productName))
                    .findFirst()
                    .orElse(null);

            if (p != null) {
                double basePrice = Double.parseDouble(p.getProductPrice());
                calculatedSubtotal += (basePrice * quantity);
            }
        }
        updateSummaryPrices(calculatedSubtotal);
    }

    private HBox createCartItemRow(Product p, int quantity) {
        HBox row = new HBox(20);
        row.setPadding(new Insets(15));
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.04), 10, 0, 0, 2);");

        StackPane imgFrame = new StackPane();
        imgFrame.setPrefSize(80, 80);
        imgFrame.setStyle("-fx-background-color: #F8FAFC; -fx-background-radius: 8px;");

        ImageView thumbnail = new ImageView();
        try {
            String pathString = p.getDisplayImage();
            
            if (pathString != null && !pathString.trim().isEmpty()) {
                if (pathString.toLowerCase().startsWith("http")) {
                    thumbnail.setImage(new Image(pathString, 65, 65, true, true, true));
                } else {
                    String cleanPath = pathString.startsWith("/") ? pathString.substring(1) : pathString;
                    cleanPath = cleanPath.replace("\\", "/");

                    InputStream stream = getClass().getClassLoader().getResourceAsStream(cleanPath);
                    if (stream != null) {
                        thumbnail.setImage(new Image(stream));
                    } else {
                        // Physical Disk Fallback
                        File localFile = new File("src/main/resources/" + cleanPath);
                        if (localFile.exists()) {
                            thumbnail.setImage(new Image(localFile.toURI().toString()));
                        } else {
                            thumbnail.setImage(new Image("https://via.placeholder.com/80", true));
                        }
                    }
                }
            } else {
                thumbnail.setImage(new Image("https://via.placeholder.com/80", true));
            }
        } catch (Throwable t) {
            thumbnail.setImage(new Image("https://via.placeholder.com/80", true));
        }
        
        thumbnail.setFitWidth(65);
        thumbnail.setFitHeight(65);
        thumbnail.setPreserveRatio(true);
        imgFrame.getChildren().add(thumbnail);

        // --- REST OF YOUR UI ---
        VBox txtDetails = new VBox(4);
        txtDetails.setPrefWidth(260);
        Label name = new Label(p.getProductName());
        name.setFont(Font.font("System", FontWeight.BOLD, 16));
        name.setTextFill(Color.web("#0F172A"));

        Label category = new Label(p.getProductCategory() != null ? p.getProductCategory() : "Handmade Essentials");
        category.setFont(Font.font("System", 12));
        category.setTextFill(Color.web("#94A3B8"));
        txtDetails.getChildren().addAll(name, category);

        Label unitPrice = new Label("₹" + p.getProductPrice());
        unitPrice.setFont(Font.font("System", FontWeight.BOLD, 16));
        unitPrice.setTextFill(Color.web("#475569"));
        unitPrice.setPrefWidth(90);

        HBox quantityBox = new HBox(8);
        quantityBox.setAlignment(Pos.CENTER);
        quantityBox.setPrefWidth(120);

        TextField qtyField = new TextField(String.valueOf(quantity));
        qtyField.setPrefWidth(38);
        qtyField.setAlignment(Pos.CENTER);
        qtyField.setEditable(false);
        qtyField.setStyle("-fx-background-radius: 4; -fx-font-weight: bold; -fx-padding: 4; -fx-border-color: #CBD5E1; -fx-border-radius: 4; -fx-background-color: white;");

        Button plusBtn = new Button("+");
        Button minusBtn = new Button("-");
        String counterStyle = "-fx-background-color: #E2E8F0; -fx-font-weight: bold; -fx-background-radius: 4; -fx-padding: 4 10; -fx-cursor: hand; -fx-text-fill: #1E293B; -fx-font-size: 12;";
        plusBtn.setStyle(counterStyle);
        minusBtn.setStyle(counterStyle);

        plusBtn.setOnAction(e -> {
            int newQty = cartMap.get(p.getProductName()) + 1;
            cartMap.put(p.getProductName(), newQty);
            qtyField.setText(String.valueOf(newQty));
            homeInstance.updateCartBadgeCount(); 
            recalculateCartTotal(); 
        });

        minusBtn.setOnAction(e -> {
            int currentQty = cartMap.get(p.getProductName());
            if (currentQty > 1) {
                int newQty = currentQty - 1;
                cartMap.put(p.getProductName(), newQty);
                qtyField.setText(String.valueOf(newQty));
                homeInstance.updateCartBadgeCount();
                recalculateCartTotal();
            }
        });
        quantityBox.getChildren().addAll(minusBtn, qtyField, plusBtn);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button removeBtn = new Button("❌ Remove");
        removeBtn.setStyle("-fx-background-color: #FEF2F2; -fx-text-fill: #EF4444; -fx-background-radius: 6; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 6 12;");
        removeBtn.setOnAction(e -> {
            cartMap.remove(p.getProductName());
            homeInstance.updateCartBadgeCount();
            renderCartItems();
        });

        row.getChildren().addAll(imgFrame, txtDetails, unitPrice, quantityBox, spacer, removeBtn);
        return row;
    }
    private void populateCartRows() {
        cartItemsContainer.getChildren().clear();
        for (Map.Entry<String, Integer> entry : cartMap.entrySet()) {
            String productName = entry.getKey();
            int quantity = entry.getValue();

            Product p = productList.stream()
                    .filter(prod -> prod.getProductName().equals(productName))
                    .findFirst()
                    .orElse(null);

            if (p != null) {
                cartItemsContainer.getChildren().add(createCartItemRow(p, quantity));
            }
        }
    }

    private VBox createOrderSummaryCard() {
        VBox card = new VBox(15); 
        card.setPadding(new Insets(24));
        card.setPrefWidth(380);
        card.setMaxHeight(430); 
        card.setStyle("-fx-background-color: white; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.08), 20, 0, 0, 4);");

        Label summaryTitle = new Label("Order Summary");
        summaryTitle.setFont(Font.font("System", FontWeight.BOLD, 18));
        summaryTitle.setTextFill(Color.web("#0F172A"));

        GridPane matrix = new GridPane();
        matrix.setVgap(12);
        matrix.setHgap(10);
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setHgrow(Priority.ALWAYS);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHalignment(HPos.RIGHT);
        matrix.getColumnConstraints().addAll(col1, col2);

        Label subLbl = new Label("Subtotal");
        subLbl.setTextFill(Color.web("#475569"));
        subtotalLabel = new Label("₹0.00");
        subtotalLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        Label txlLbl = new Label("Estimated Tax (5%)");
        txlLbl.setTextFill(Color.web("#475569"));
        taxLabel = new Label("₹0.00");
        taxLabel.setFont(Font.font("System", FontWeight.BOLD, 14));

        Label totalLbl = new Label("Order Total");
        totalLbl.setFont(Font.font("System", FontWeight.BOLD, 16));
        totalLbl.setTextFill(Color.web("#0F172A"));
        totalLabel = new Label("₹0.00");
        totalLabel.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 18));
        totalLabel.setTextFill(Color.web("#10B981"));

        matrix.add(subLbl, 0, 0);
        matrix.add(subtotalLabel, 1, 0);
        matrix.add(txlLbl, 0, 1);
        matrix.add(taxLabel, 1, 1);
        matrix.add(new Separator(), 0, 2, 2, 1);
        matrix.add(totalLbl, 0, 3);
        matrix.add(totalLabel, 1, 3);

        // ======= Option 1: Digital Gateway Checkout (Razorpay Integration) =======
        Button checkoutBtn = new Button("🚀 Online Payment Options");
        checkoutBtn.setMaxWidth(Double.MAX_VALUE);
        checkoutBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-padding: 12; -fx-background-radius: 10; -fx-font-weight: bold; -fx-font-size: 14; -fx-cursor: hand;");
        
        checkoutBtn.setOnAction(e -> {
            if (cartMap.isEmpty())
                return;

            String clearTotalText = totalLabel.getText().replace("₹", "").trim();
            double grandTotalAmount = Double.parseDouble(clearTotalText);

            PaymentGatewayBridge.initiateTransaction(
                    grandTotalAmount,
                    "ND-ORD-" + System.currentTimeMillis(), 
                    () -> Platform.runLater(() -> {
                        System.out.println("💳 Payment Verified Successfully!");
                        saveOrderToFirestore("₹" + clearTotalText); 
                        String itemsString = String.join(", ", cartMap.keySet());
                        cartMap.clear(); 
                        homeInstance.updateCartBadgeCount();
                        order1 ord = new order1();
                        Scene checkoutScene = new Scene(
                                ord.createOrderPage(mainStage, "Multi-Item Order Ready", clearTotalText, "1", "sg@gmail.com"), 1550, 800);
                        mainStage.setScene(checkoutScene);
                    }),
                    () -> Platform.runLater(() -> {
                        Alert failureAlert = new Alert(Alert.AlertType.ERROR);
                        failureAlert.setTitle("Payment Declined");
                        failureAlert.setHeaderText("Transaction Unsuccessful");
                        failureAlert.setContentText("The processing bank rejected the request. Please check your balance and try again.");
                        failureAlert.showAndWait();
                        mainStage.setScene(createCartPage());
                    })
            );
        });

        // ======= Option 2: Cash on Delivery (COD Workflow Bypass) =======
        Button cashOnDeliveryBtn = new Button("💵 Pay with Cash on Delivery");
        cashOnDeliveryBtn.setMaxWidth(Double.MAX_VALUE);
        cashOnDeliveryBtn.setStyle("-fx-background-color: #475569; -fx-text-fill: white; -fx-padding: 12; -fx-background-radius: 10; -fx-font-weight: bold; -fx-font-size: 14; -fx-cursor: hand;");
        
        // ✅ UPDATED HANDLER: Generates a premium confirmation layout popup box window on-click
        cashOnDeliveryBtn.setOnAction(e -> {
            if (cartMap.isEmpty())
                return;

            String clearTotalText = totalLabel.getText().replace("₹", "").trim();

            // 1. Fire modern popup notification window
            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Order Placed Successfully");
            successAlert.setHeaderText("🎉 Success! Your Order Has Been Confirmed.");
            successAlert.setContentText("Your Cash on Delivery checkout totaling " + totalLabel.getText() + " was created. Tap OK to register your delivery tracking details.");
            successAlert.showAndWait();

            // 2. Commit transaction parameters down to cloud database instances
            saveOrderToFirestore("₹" + clearTotalText + " (COD)");

            // 3. Clear cart maps and sync navigation fields smoothly
            

            // 4. Pivot scene seamlessly down to the address data sheet page
            String itemsString = String.join(", ", cartMap.keySet());
            cartMap.clear(); 
            homeInstance.updateCartBadgeCount();
            order1 ord = new order1();
            Scene checkoutScene = new Scene(
                    ord.createOrderPage(mainStage, "Multi-Item Order Ready", clearTotalText, "1", "sg@gmail.com"), 1550, 800);
            mainStage.setScene(checkoutScene);
        });

        Button backBtn = new Button("← Continue Browsing");
        backBtn.setMaxWidth(Double.MAX_VALUE);
        backBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748B; -fx-padding: 5; -fx-font-weight: bold; -fx-cursor: hand;");
        backBtn.setOnAction(e -> {
            homeInstance.showMainCatalogView();
            homeInstance.updateCartBadgeCount();
            Scene homeScene = homeInstance.getHomepageScene();
            if (homeScene != null) {
                mainStage.setScene(homeScene);
            }
        });

        card.getChildren().addAll(summaryTitle, matrix, new Separator(), checkoutBtn, cashOnDeliveryBtn, backBtn);
        return card;
    }

    private void saveOrderToFirestore(String totalStringFormatted) {
        try {
            String email = welcomePage.userEmail;
            if (email != null) {
                List<String> itemsToSave = new ArrayList<>(cartMap.keySet());
                String currentDate = java.time.LocalDate.now().toString();
                
                OrderData newOrder = new OrderData();
                newOrder.setUserEmail(email);
                newOrder.setItems(itemsToSave);
                newOrder.setTotalAmount(totalStringFormatted);
                newOrder.setDate(currentDate);

                new Thread(() -> {
                    try {
                        new OrderDAO().saveOrder(newOrder); 
                        System.out.println("🔥 Dynamic collection snapshot saved to Cloud Firestore!");
                    } catch (Exception ex) {
                        System.err.println("❌ Database write failure exception: " + ex.getMessage());
                    }
                }).start();
            }
        } catch (Exception ex) {
            System.err.println("❌ Order schema processing mapping crash: " + ex.getMessage());
        }
    }

    private void updateSummaryPrices(double subtotal) {
        double estimatedTax = subtotal * 0.05;
        double finalTotal = subtotal + estimatedTax;

        subtotalLabel.setText(String.format("₹%.2f", subtotal));
        taxLabel.setText(String.format("₹%.2f", estimatedTax));
        totalLabel.setText(String.format("₹%.2f", finalTotal));
    }
}