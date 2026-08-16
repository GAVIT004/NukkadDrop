package com.prabhat.view;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.prabhat.dao.FeedbackDAO;
import com.prabhat.dao.OrderDAO;
import com.prabhat.dao.ProductDao;
import com.prabhat.model.FeedbackData;
import com.prabhat.model.OrderData;
import com.prabhat.model.Product;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class HistoryPageFinal extends Application {

    private Stage mainStage;
    private VBox historyItemsContainer;
    private Label statusLabel = new Label("🔄 Loading your purchase history...");

    private List<Product> masterInventory = new ArrayList<>();

    // Summary Card Labels
    private Label itemsCountLabel;
    private Label subtotalPriceLabel;
    private Label taxAmountLabel;
    private Label totalCostLabel;

    @Override
    public void start(Stage primaryStage) {
        this.mainStage = primaryStage;

        // Sync product inventory data to find matching local thumbnails
        try {
            this.masterInventory = new ProductDao().getDataList("Product");
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F8FAFC;");

        // ======= Top Header Breadcrumb Trace Navigation Step (Cart > Shipping > Payment > Review) =======
        HBox stepperTrace = new HBox(8);
        stepperTrace.setPadding(new Insets(25, 50, 5, 50));
        stepperTrace.setAlignment(Pos.CENTER_LEFT);

        Label step1 = new Label("Cart");
        Label sep1 = new Label(">");
        Label step2 = new Label("Shipping");
        Label sep2 = new Label(">");
        Label step3 = new Label("Payment");
        Label sep3 = new Label(">");
        Label step4 = new Label("Review");

        String dimStyle = "-fx-text-fill: #94A3B8; -fx-font-size: 13px;";
        step1.setStyle(dimStyle);
        sep1.setStyle(dimStyle);
        step2.setStyle(dimStyle);
        sep2.setStyle(dimStyle);
        step3.setStyle(dimStyle);
        sep3.setStyle(dimStyle);
        step4.setStyle("-fx-text-fill: #475569; -fx-font-weight: bold; -fx-font-size: 13px;");

        stepperTrace.getChildren().addAll(step1, sep1, step2, sep2, step3, sep3, step4);
        root.setTop(stepperTrace);

        // ======= Main Premium Layout Framework Split Panel =======
        HBox bodySplitPanel = new HBox(40);
        bodySplitPanel.setPadding(new Insets(15, 50, 30, 50));
        bodySplitPanel.setAlignment(Pos.TOP_CENTER);

        // --- Left Side: Purchase Manifest Timeline Panel ---
        VBox leftManifestBox = new VBox(15);
        leftManifestBox.setPrefWidth(900);

        Label pageTitle = new Label("Shopping Cart History");
        pageTitle.setFont(Font.font("System", FontWeight.BOLD, 32));
        pageTitle.setTextFill(Color.web("#0F172A"));

        statusLabel.setStyle("-fx-text-fill: #64748B; -fx-font-size: 14px;");

        // Column Header Matrix Text Alignments
        GridPane matrixHeader = new GridPane();
        matrixHeader.setPadding(new Insets(15, 0, 5, 0));
        ColumnConstraints colDesc = new ColumnConstraints(520);
        ColumnConstraints colQty = new ColumnConstraints(150);
        ColumnConstraints colPrice = new ColumnConstraints(150);
        colQty.setHalignment(HPos.CENTER);
        colPrice.setHalignment(HPos.RIGHT);
        matrixHeader.getColumnConstraints().addAll(colDesc, colQty, colPrice);

        Label hDetails = new Label("Product details");
        Label hQty = new Label("Quantity / Rating");
        Label hPrice = new Label("Price");
        String hStyle = "-fx-text-fill: #475569; -fx-font-weight: bold; -fx-font-size: 14px;";
        hDetails.setStyle(hStyle);
        hQty.setStyle(hStyle);
        hPrice.setStyle(hStyle);

        matrixHeader.add(hDetails, 0, 0);
        matrixHeader.add(hQty, 1, 0);
        matrixHeader.add(hPrice, 2, 0);

        Separator headingLine = new Separator();
        headingLine.setStyle("-fx-background-color: #E2E8F0;");

        // Dynamic Scrollpane for order lists
        historyItemsContainer = new VBox(25);
        ScrollPane itemsScrollPane = new ScrollPane(historyItemsContainer);
        itemsScrollPane.setFitToWidth(true);
        itemsScrollPane.setPrefHeight(520);
        itemsScrollPane.setStyle(
                "-fx-background: transparent; -fx-background-color: transparent; -fx-viewport-background: transparent;");

        // Back link navigation controls
        HBox bottomNavRow = new HBox();
        bottomNavRow.setPadding(new Insets(15, 0, 0, 0));
        bottomNavRow.setAlignment(Pos.CENTER_LEFT);

        Hyperlink backCatalogLink = new Hyperlink("← Continue shopping");
        backCatalogLink
                .setStyle("-fx-text-fill: #64748B; -fx-font-weight: bold; -fx-font-size: 15px; -fx-underline: false;");
        backCatalogLink.setOnAction(e -> {
            new homepage().start(mainStage);
        });
        bottomNavRow.getChildren().add(backCatalogLink);

        leftManifestBox.getChildren().addAll(pageTitle, statusLabel, matrixHeader, headingLine, itemsScrollPane,
                bottomNavRow);

        // --- Right Side: Clean Asymmetric Summary Ledger Card Panel ---
        VBox rightSummaryCard = createAsymmetricSummaryCard();

        bodySplitPanel.getChildren().addAll(leftManifestBox, rightSummaryCard);
        root.setCenter(bodySplitPanel);

        // Async read from Firestore Order Database
        loadOrderHistory(welcomePage.userEmail);

        Scene scene = new Scene(root, 1550, 850);
        primaryStage.setTitle("Order History - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private VBox createAsymmetricSummaryCard() {
        VBox card = new VBox(25);
        card.setPadding(new Insets(30, 35, 30, 35));
        card.setPrefWidth(420);
        card.setMinWidth(420);
        card.setStyle("-fx-background-color: #F8FAFC; -fx-border-color: #E2E8F0; -fx-border-width: 0 0 0 1px;");

        Label summaryTitle = new Label("Summary");
        summaryTitle.setFont(Font.font("System", FontWeight.BOLD, 24));
        summaryTitle.setTextFill(Color.web("#0F172A"));

        GridPane matrix = new GridPane();
        matrix.setVgap(18);
        ColumnConstraints labelCol = new ColumnConstraints();
        labelCol.setHgrow(Priority.ALWAYS);
        ColumnConstraints valueCol = new ColumnConstraints();
        valueCol.setHalignment(HPos.RIGHT);
        matrix.getColumnConstraints().addAll(labelCol, valueCol);

        itemsCountLabel = new Label("0 items");
        itemsCountLabel.setStyle("-fx-text-fill: #64748B; -fx-font-size: 15px;");
        subtotalPriceLabel = new Label("₹0.00");
        subtotalPriceLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A; -fx-font-size: 15px;");

        Label taxTitle = new Label("Tax (5%)");
        taxTitle.setStyle("-fx-text-fill: #64748B; -fx-font-size: 15px;");
        taxAmountLabel = new Label("₹0.00");
        taxAmountLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A; -fx-font-size: 15px;");

        Label shippingTitle = new Label("Shipping fee *");
        shippingTitle.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 15px;");
        Label shippingValue = new Label("₹0");
        shippingValue.setStyle("-fx-font-weight: bold; -fx-text-fill: #0F172A; -fx-font-size: 15px;");

        matrix.add(itemsCountLabel, 0, 0);
        matrix.add(subtotalPriceLabel, 1, 0);
        matrix.add(taxTitle, 0, 1);
        matrix.add(taxAmountLabel, 1, 1);
        matrix.add(shippingTitle, 0, 2);
        matrix.add(shippingValue, 1, 2);

        // ✅ FIX 1: Stripped away unmapped custom package annotation definitions
        Separator separationLine = new Separator();
        separationLine.setPadding(new Insets(10, 0, 10, 0));

        GridPane totalMatrix = new GridPane();
        totalMatrix.getColumnConstraints().addAll(labelCol, valueCol);

        Label totalCostTitle = new Label("Total cost");
        totalCostTitle.setFont(Font.font("System", FontWeight.BOLD, 16));
        totalCostTitle.setTextFill(Color.web("#0F172A"));

        totalCostLabel = new Label("₹0.00");
        totalCostLabel.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 22));
        totalCostLabel.setTextFill(Color.web("#10B981"));

        totalMatrix.add(totalCostTitle, 0, 0);
        totalMatrix.add(totalCostLabel, 1, 0);

        card.getChildren().addAll(summaryTitle, matrix, separationLine, totalMatrix);
        return card;
    }

    private void loadOrderHistory(String email) {
    if (email == null) {
        statusLabel.setText("❌ No active profile logged in.");
        return;
    }

    new Thread(() -> {
        List<OrderData> history = new OrderDAO().getUserOrderHistory(email);

        Platform.runLater(() -> {
            historyItemsContainer.getChildren().clear();
            if (history == null || history.isEmpty()) {
                statusLabel.setText("No purchase history matches your profile.");
                updateSummaryLedger(0, 0);
            } else {
                statusLabel.setText("Showing " + history.size() + " processed orders.");

                double cumulativeSubtotal = 0;
                int finalItemsCount = 0;

                // --- UPDATED LOOP: Handle multi-item orders correctly ---
                for (int i = history.size() - 1; i >= 0; i--) {
                    OrderData order = history.get(i);
                    
                    // 1. Get the first item name for image lookup
                    String firstItemName = (order.getItems() == null || order.getItems().isEmpty()) ? "Premium Product"
                            : order.getItems().get(0);
                    
                    // 2. Get the full string for display
                    String displayTitle = (order.getItems() == null || order.getItems().isEmpty()) ? "Premium Product"
                            : String.join(", ", order.getItems());

                    String orderPriceText = (order.getTotalAmount() != null) ? order.getTotalAmount() : "0";
                    orderPriceText = orderPriceText.replace("(COD)", "").replace("₹", "").trim();

                    double orderPriceValue = 0;
                    try {
                        orderPriceValue = Double.parseDouble(orderPriceText);
                    } catch (NumberFormatException ex) {
                        orderPriceValue = 0;
                    }

                    cumulativeSubtotal += orderPriceValue;
                    finalItemsCount++;

                    // Add to container: Pass lookup name and display title separately
                    historyItemsContainer.getChildren()
                        .add(createAsymmetricHistoryRow(firstItemName, displayTitle, order.getDate(), orderPriceValue));                }

                updateSummaryLedger(cumulativeSubtotal, finalItemsCount);
            }
        });
    }).start();
}

    private void updateSummaryLedger(double subtotal, int count) {
        double estimatedTax = subtotal * 0.05;
        double aggregateGrandTotal = subtotal + estimatedTax;

        itemsCountLabel.setText(count + " items");
        subtotalPriceLabel.setText(String.format("₹%.2f", subtotal));
        taxAmountLabel.setText(String.format("₹%.2f", estimatedTax));
        totalCostLabel.setText(String.format("₹%.2f", aggregateGrandTotal));
    }

    private GridPane createAsymmetricHistoryRow(String lookupName, String displayTitle, String dateText, double orderPrice)  {
    GridPane row = new GridPane();
    row.setPadding(new Insets(5, 0, 5, 0));
    row.setAlignment(Pos.CENTER_LEFT);

    ColumnConstraints colDesc = new ColumnConstraints(520);
    ColumnConstraints colQty = new ColumnConstraints(150);
    ColumnConstraints colPrice = new ColumnConstraints(150);
    colQty.setHalignment(HPos.CENTER);
    colPrice.setHalignment(HPos.RIGHT);
    row.getColumnConstraints().addAll(colDesc, colQty, colPrice);

    // Product Details Column
    HBox productBlock = new HBox(20);
    productBlock.setAlignment(Pos.CENTER_LEFT);

    StackPane imgPlaceholderFrame = new StackPane();
    imgPlaceholderFrame.setPrefSize(90, 90);
    imgPlaceholderFrame.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 12px;");

    Product matchingProduct = masterInventory.stream()
            .filter(p -> p.getProductName() != null && p.getProductName().equalsIgnoreCase(displayTitle))
            .findFirst().orElse(null);

    // --- COMPLETE IMAGE LOADING LOGIC ---
    ImageView thumbnail = new ImageView();
    try {
        String path = (matchingProduct != null) ? matchingProduct.getDisplayImage() : null;
        System.out.println("DEBUG: History Page loading for " + displayTitle + ": " + path);
        
        if (path != null && !path.trim().isEmpty()) {
            // 1. If Web URL
            if (path.toLowerCase().startsWith("http")) {
                thumbnail.setImage(new Image(path, 70, 70, true, true, true));
            } 
            // 2. If Local Resource
            else {
                String cleanPath = path.startsWith("/") ? path.substring(1) : path;
                cleanPath = cleanPath.replace("\\", "/");
                
                InputStream stream = getClass().getClassLoader().getResourceAsStream(cleanPath);
                if (stream != null) {
                    thumbnail.setImage(new Image(stream));
                } else {
                    // 3. Fallback to Physical Disk
                    File localFile = new File("src/main/resources/" + cleanPath);
                    if (localFile.exists()) {
                        thumbnail.setImage(new Image(localFile.toURI().toString()));
                    } else {
                        System.err.println("❌ IMAGE MISSING: " + cleanPath);
                        thumbnail.setImage(new Image("https://via.placeholder.com/90", true));
                    }
                }
            }
        } else {
            thumbnail.setImage(new Image("https://via.placeholder.com/90", true));
        }
    } catch (Exception ex) {
        System.err.println("DEBUG: History image error: " + ex.getMessage());
        thumbnail.setImage(new Image("https://via.placeholder.com/90", true));
    }
    
    thumbnail.setFitWidth(70);
    thumbnail.setFitHeight(70);
    thumbnail.setPreserveRatio(true);
    thumbnail.setSmooth(true);
    thumbnail.setCache(true);
    imgPlaceholderFrame.getChildren().add(thumbnail);
    // ------------------------------------

    VBox labelsStack = new VBox(4);
    labelsStack.setAlignment(Pos.CENTER_LEFT);

    Label titleLabel = new Label(displayTitle);
    titleLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
    titleLabel.setTextFill(Color.web("#0F172A"));

    String categorySubtitle = (matchingProduct != null && matchingProduct.getProductCategory() != null)
            ? matchingProduct.getProductCategory()
            : "Handmade Essentials";
    Label vendorLabel = new Label(categorySubtitle);
    vendorLabel.setFont(Font.font("System", 13));
    vendorLabel.setTextFill(Color.web("#64748B"));

    Label dateLabel = new Label("Ordered: " + (dateText != null ? dateText : "Recent"));
    dateLabel.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 12px;");

    labelsStack.getChildren().addAll(titleLabel, vendorLabel, dateLabel);
    productBlock.getChildren().addAll(imgPlaceholderFrame, labelsStack);

    // Star Picker + Feedback logic
    VBox actionFeedbackBox = new VBox(6);
    actionFeedbackBox.setAlignment(Pos.CENTER);

    HBox stars = new HBox(2);
    stars.setAlignment(Pos.CENTER);
    final int[] rating = { 0 };
    Button[] starButtons = new Button[5];

    for (int i = 0; i < 5; i++) {
        int starIndex = i;
        Button star = new Button("☆");
        star.setStyle("-fx-background-color: transparent; -fx-text-fill: #F59E0B; -fx-font-size: 15; -fx-cursor: hand; -fx-padding: 2;");
        star.setOnAction(e -> {
            rating[0] = starIndex + 1;
            for (int j = 0; j < 5; j++) {
                starButtons[j].setText(j <= starIndex ? "★" : "☆");
            }
        });
        starButtons[i] = star;
        stars.getChildren().add(star);
    }

    Button feedbackBtn = new Button("Submit Review");
    feedbackBtn.setStyle("-fx-background-color: #F1F5F9; -fx-text-fill: #475569; -fx-background-radius: 6px; -fx-font-size: 11px; -fx-font-weight: bold; -fx-cursor: hand; -fx-padding: 4 10;");
    
    feedbackBtn.setOnAction(e -> {
        if (rating[0] == 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please tap stars to select a rating value first!");
            alert.show();
        } else {
            String email = welcomePage.userEmail != null ? welcomePage.userEmail : "user@nukkaddrop.com";
            FeedbackData feedbackObj = new FeedbackData(email, lookupName, rating[0]);
            new Thread(() -> {
                try {
                    new FeedbackDAO().submitFeedback(feedbackObj);
                    Platform.runLater(() -> {
                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Review Complete");
                        alert.setHeaderText("Feedback Registered!");
                        alert.setContentText("Thank you! Your " + rating[0] + "-star review for \"" + displayTitle + "\" has been saved.");
                        alert.show();
                    });
                } catch (Exception ex) {
                    System.err.println("❌ Database write fail: " + ex.getMessage());
                }
            }).start();
        }
    });

    actionFeedbackBox.getChildren().addAll(stars, feedbackBtn);

    Label totalItemPriceLabel = new Label(String.format("₹%.2f", orderPrice));
    totalItemPriceLabel.setFont(Font.font("System", FontWeight.BOLD, 16));
    totalItemPriceLabel.setTextFill(Color.web("#0F172A"));

    row.add(productBlock, 0, 0);
    row.add(actionFeedbackBox, 1, 0);
    row.add(totalItemPriceLabel, 2, 0);

    return row;
}

    public static void main(String[] args) {
        launch(args);
    }
}