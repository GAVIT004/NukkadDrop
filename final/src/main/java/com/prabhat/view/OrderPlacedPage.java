package com.prabhat.view;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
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

public class OrderPlacedPage extends Application {

    // Overloaded show method to accept parameters from order1.java dynamically
    public static void show(Stage stage, String itemName, String qty, String finalTotal, String location, String method) {
        Platform.runLater(() -> {
            OrderPlacedPage page = new OrderPlacedPage();
            page.renderReceiptPage(stage, itemName, qty, finalTotal, location, method);
        });
    }

    // Classic parameterless fallback compatibility mapping
    public static void show(Stage stage) {
        show(stage, "Handmade Item Bag", "1", "104.00", "Default Work Address Ledger", "COD");
    }

    @Override
    public void start(Stage primaryStage) {
        show(primaryStage);
    }

    /**
     * Modernized Invoice Blueprint Renderer matching image layout
     */
    public void renderReceiptPage(Stage stage, String itemName, String qty, String finalTotal, String location, String method) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F8FAFC;");

        VBox contentBox = new VBox(25);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(40, 20, 40, 20)); // Optimized padding for centered layouts
        contentBox.setMaxWidth(850); // Constrains maximum width matching professional web receipts
        HBox.setHgrow(contentBox, Priority.ALWAYS);

        // Headline Thank You Message
        Label thanksHeader = new Label("Thank You for Your Order!");
        thanksHeader.setFont(Font.font("System", FontWeight.BOLD, 28));
        thanksHeader.setTextFill(Color.web("#0F172A"));

        Label subHeader = new Label("Your order is in good hands! We'll notify you once it's en route. For now, here's a snapshot of your purchase.");
        subHeader.setFont(Font.font("System", 14));
        subHeader.setTextFill(Color.web("#64748B"));
        subHeader.setWrapText(true);
        subHeader.setAlignment(Pos.CENTER);

        // Core Invoice Card Window
        VBox receiptCard = new VBox(20);
        receiptCard.setPadding(new Insets(30));
        receiptCard.setStyle("-fx-background-color: white; -fx-background-radius: 16px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.05), 20, 0, 0, 4);");

        // Table Header
        HBox tableHeader = new HBox();
        Label itemHeaderLbl = new Label("Item"); itemHeaderLbl.setFont(Font.font("System", FontWeight.BOLD, 14)); itemHeaderLbl.setTextFill(Color.web("#475569"));
        Region thSpacer = new Region(); HBox.setHgrow(thSpacer, Priority.ALWAYS);
        Label totalHeaderLbl = new Label("Total"); totalHeaderLbl.setFont(Font.font("System", FontWeight.BOLD, 14)); totalHeaderLbl.setTextFill(Color.web("#475569"));
        tableHeader.getChildren().addAll(itemHeaderLbl, thSpacer, totalHeaderLbl);

        // Product Line Entry Item Row
        HBox lineItemRow = new HBox(15);
        lineItemRow.setAlignment(Pos.CENTER_LEFT);
        lineItemRow.setPadding(new Insets(15, 0, 15, 0));

        // Package Box Icon / Placeholder Image Frame
        StackPane iconFrame = new StackPane();
        iconFrame.setPrefSize(60, 60);
        iconFrame.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 8px;");
        Label boxEmoji = new Label("📦"); boxEmoji.setStyle("-fx-font-size: 24px;");
        iconFrame.getChildren().add(boxEmoji);

        VBox itemMeta = new VBox(4);
        Label itemTitleLbl = new Label(itemName);
        itemTitleLbl.setFont(Font.font("System", FontWeight.BOLD, 16));
        itemTitleLbl.setTextFill(Color.web("#0F172A"));
        Label itemQtyLbl = new Label("QTY: " + qty);
        itemQtyLbl.setFont(Font.font("System", 13));
        itemQtyLbl.setTextFill(Color.web("#94A3B8"));
        itemMeta.getChildren().addAll(itemTitleLbl, itemQtyLbl);

        Region lineSpacer = new Region();
        HBox.setHgrow(lineSpacer, Priority.ALWAYS);

        Label itemCostLbl = new Label("₹" + finalTotal);
        itemCostLbl.setFont(Font.font("System", FontWeight.BOLD, 16));
        itemCostLbl.setTextFill(Color.web("#0F172A"));
        lineItemRow.getChildren().addAll(iconFrame, itemMeta, lineSpacer, itemCostLbl);

        // Lower Metadata Breakdown Splitting Blocks
        HBox summaryMetaBlock = new HBox(40);
        summaryMetaBlock.setPadding(new Insets(20, 0, 0, 0));

        // Delivery Context Columns (Left Side)
        GridPane deliveryGrid = new GridPane();
        deliveryGrid.setVgap(14);
        deliveryGrid.setHgap(15);
        deliveryGrid.setPrefWidth(400);

        Label lbl1 = new Label("Delivery Address:"); lbl1.setTextFill(Color.web("#94A3B8")); lbl1.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        Label val1 = new Label(location); val1.setTextFill(Color.web("#334155")); val1.setFont(Font.font("System", FontWeight.SEMI_BOLD, 13)); val1.setWrapText(true);

        Label lbl2 = new Label("Payment Method:"); lbl2.setTextFill(Color.web("#94A3B8")); lbl2.setFont(Font.font("System", FontWeight.MEDIUM, 13));
        Label val2 = new Label(method); val2.setTextFill(Color.web("#334155")); val2.setFont(Font.font("System", FontWeight.BOLD, 13));

        deliveryGrid.add(lbl1, 0, 0); deliveryGrid.add(val1, 1, 0);
        deliveryGrid.add(lbl2, 0, 1); deliveryGrid.add(val2, 1, 1);

        // Pricing Matrix Column (Right Side)
        GridPane pricingGrid = new GridPane();
        pricingGrid.setVgap(12);
        pricingGrid.setHgap(30);
        ColumnConstraints col1 = new ColumnConstraints(); col1.setHgrow(Priority.ALWAYS);
        ColumnConstraints col2 = new ColumnConstraints(); col2.setHalignment(javafx.geometry.HPos.RIGHT);
        pricingGrid.getColumnConstraints().addAll(col1, col2);
        pricingGrid.setPrefWidth(350);

        Label subLbl = new Label("Subtotal"); subLbl.setTextFill(Color.web("#475569"));
        Label subVal = new Label("₹" + finalTotal); subVal.setFont(Font.font("System", FontWeight.MEDIUM, 14));

        Label totalLbl = new Label("Total Bill"); totalLbl.setFont(Font.font("System", FontWeight.BOLD, 15)); totalLbl.setTextFill(Color.web("#4F46E5"));
        Label totalVal = new Label("₹" + finalTotal); totalVal.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 18)); totalVal.setTextFill(Color.web("#6366F1"));

        pricingGrid.add(subLbl, 0, 0); pricingGrid.add(subVal, 1, 0);
        pricingGrid.add(new Separator(), 0, 1, 2, 1);
        pricingGrid.add(totalLbl, 0, 2); pricingGrid.add(totalVal, 1, 2);

        summaryMetaBlock.getChildren().addAll(deliveryGrid, pricingGrid);
        receiptCard.getChildren().addAll(tableHeader, new Separator(), lineItemRow, new Separator(), summaryMetaBlock);
        contentBox.getChildren().addAll(thanksHeader, subHeader, receiptCard);

        // Footer Action Interface Panel Row Buttons
        HBox controlActionRow = new HBox(20);
        controlActionRow.setAlignment(Pos.CENTER);
        controlActionRow.setPadding(new Insets(20, 0, 40, 0));

        Button backShoppingBtn = new Button("Back to Shopping");
        backShoppingBtn.setStyle("-fx-background-color: #F1F5F9; -fx-text-fill: #475569; -fx-padding: 12 30; -fx-background-radius: 8px; -fx-font-weight: bold; -fx-cursor: hand;");
        backShoppingBtn.setOnAction(e -> homepage.show(stage));

        Button trackHistoryBtn = new Button("Track My Order");
        trackHistoryBtn.setStyle("-fx-background-color: #4F46E5; -fx-text-fill: white; -fx-padding: 12 30; -fx-background-radius: 8px; -fx-font-weight: bold; -fx-cursor: hand;");
        trackHistoryBtn.setOnAction(e -> new HistoryPageFinal().start(stage));

        controlActionRow.getChildren().addAll(backShoppingBtn, trackHistoryBtn);
        contentBox.getChildren().add(controlActionRow);

        // ✅ FIXED: Wrapped content inside an expanding center-aligned StackPane wrapper to override ScrollPane's top-left snap anchor defaults
        StackPane scrollContentCenteringWrapper = new StackPane(contentBox);
        scrollContentCenteringWrapper.setAlignment(Pos.TOP_CENTER);
        scrollContentCenteringWrapper.setStyle("-fx-background-color: #F8FAFC;");

        ScrollPane rootScroll = new ScrollPane(scrollContentCenteringWrapper);
        rootScroll.setFitToWidth(true);
        rootScroll.setStyle("-fx-background: #F8FAFC; -fx-background-color: #F8FAFC; -fx-viewport-background: #F8FAFC;");
        
        root.setCenter(rootScroll);
        stage.setScene(new Scene(root, 1550, 850));
    }
}