package com.prabhat.view;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.prabhat.controller.shocontroller;
import com.prabhat.dao.OrderDAO;
import com.prabhat.model.OrderData;
import com.prabhat.model.shopmodel;
import com.prabhat.view.PaymentGatewayBridge; 

import javafx.application.Application;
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

public class order1 extends Application {

    Stage primaryStage;
    Scene primaryScene;

    private final shopmodel shopModel = new shopmodel();
    private final shocontroller shocontrollerInstance = new shocontroller();
    
    private String selectedPaymentMethod = "COD"; 

    public StackPane createOrderPage(Stage stage, String productName, String productPrice, String quantity, String ownerEmail) {
        this.primaryStage = stage;

        double unitPrice = Double.parseDouble(productPrice);
        int qty = Integer.parseInt(quantity);
        double subtotal = unitPrice * qty;
        double shippingFee = subtotal > 0 ? 5.0 : 0.0;
        double estimatedTax = subtotal * 0.05;
        double finalTotal = subtotal + shippingFee + estimatedTax;

        VBox mainContainer = new VBox(20);
        mainContainer.setPadding(new Insets(30, 60, 30, 60));
        mainContainer.setStyle("-fx-background-color: #F8FAFC;");
        mainContainer.setAlignment(Pos.TOP_CENTER);

        HBox navbarHeader = new HBox();
        navbarHeader.setAlignment(Pos.CENTER_LEFT);
        Button backNavbarBtn = new Button("← Back to Dashboard");
        backNavbarBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #64748B; -fx-font-weight: bold; -fx-font-size: 14px; -fx-cursor: hand;");
        backNavbarBtn.setOnAction(e -> homepage.show(stage));
        navbarHeader.getChildren().add(backNavbarBtn);
        mainContainer.getChildren().add(navbarHeader);

        HBox bodySplitWorkspace = new HBox(40);
        bodySplitWorkspace.setAlignment(Pos.TOP_CENTER);

        VBox leftDataColumn = new VBox(25);
        leftDataColumn.setPrefWidth(700);

        VBox shippingAddressCard = new VBox(15);
        shippingAddressCard.setPadding(new Insets(24));
        shippingAddressCard.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.05), 15, 0, 0, 4);");

        Label shippingTitleLbl = new Label("Shipping Address");
        shippingTitleLbl.setFont(Font.font("System", FontWeight.BOLD, 18));
        shippingTitleLbl.setTextFill(Color.web("#0F172A"));

        TextField shopNameField = new TextField();
        styleInputField(shopNameField, "Enter recipient or shop name...");

        TextField locationField = new TextField();
        styleInputField(locationField, "421, Nukkad Street, Area Colony...");

        TextField phoneField = new TextField();
        styleInputField(phoneField, "+91 XXXXX XXXXX");

        shippingAddressCard.getChildren().addAll(shippingTitleLbl, createFieldLabel("Name / Shop Name"), shopNameField, createFieldLabel("Delivery Address"), locationField, createFieldLabel("Contact Phone Number"), phoneField);
        leftDataColumn.getChildren().add(shippingAddressCard);

        VBox paymentSelectorCard = new VBox(15);
        paymentSelectorCard.setPadding(new Insets(24));
        paymentSelectorCard.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.05), 15, 0, 0, 4);");

        Label paymentTitleLbl = new Label("Payment Method");
        paymentTitleLbl.setFont(Font.font("System", FontWeight.BOLD, 18));
        paymentTitleLbl.setTextFill(Color.web("#0F172A"));

        HBox toggleSegmentBar = new HBox(15);
        Button onlinePayOptionBtn = new Button("💳 Card / Online");
        Button cashPayOptionBtn = new Button("💵 Cash on Delivery (COD)");
        
        onlinePayOptionBtn.setPrefWidth(220);
        cashPayOptionBtn.setPrefWidth(220);
        
        applySegmentTabStyle(cashPayOptionBtn, true);
        applySegmentTabStyle(onlinePayOptionBtn, false);

        onlinePayOptionBtn.setOnAction(e -> {
            selectedPaymentMethod = "Online";
            applySegmentTabStyle(onlinePayOptionBtn, true);
            applySegmentTabStyle(cashPayOptionBtn, false);
        });

        cashPayOptionBtn.setOnAction(e -> {
            selectedPaymentMethod = "COD";
            applySegmentTabStyle(cashPayOptionBtn, true);
            applySegmentTabStyle(onlinePayOptionBtn, false);
        });

        toggleSegmentBar.getChildren().addAll(cashPayOptionBtn, onlinePayOptionBtn);
        paymentSelectorCard.getChildren().addAll(paymentTitleLbl, toggleSegmentBar);
        leftDataColumn.getChildren().add(paymentSelectorCard);
        bodySplitWorkspace.getChildren().add(leftDataColumn);

        VBox summaryStickCard = new VBox(20);
        summaryStickCard.setPadding(new Insets(24));
        summaryStickCard.setPrefWidth(420);
        summaryStickCard.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-effect: dropshadow(three-pass-box, rgba(15,23,42,0.05), 15, 0, 0, 4);");

        Label summaryHeaderLbl = new Label("Order Summary");
        summaryHeaderLbl.setFont(Font.font("System", FontWeight.BOLD, 18));
        summaryHeaderLbl.setTextFill(Color.web("#0F172A"));

        HBox productRowMetaBox = new HBox(12);
        productRowMetaBox.setAlignment(Pos.CENTER_LEFT);
        productRowMetaBox.setPadding(new Insets(10));
        productRowMetaBox.setStyle("-fx-background-color: #F8FAFC; -fx-background-radius: 8px;");

        Label productSummaryTitle = new Label(productName + " (x" + quantity + ")");
        productSummaryTitle.setFont(Font.font("System", FontWeight.SEMI_BOLD, 14));
        productSummaryTitle.setTextFill(Color.web("#334155"));
        
        Region summaryRowSpacer = new Region();
        HBox.setHgrow(summaryRowSpacer, Priority.ALWAYS);
        
        Label productSummaryCost = new Label("₹" + String.format("%.2f", subtotal));
        productSummaryCost.setFont(Font.font("System", FontWeight.BOLD, 14));
        productSummaryCost.setTextFill(Color.web("#0F172A"));
        productRowMetaBox.getChildren().addAll(productSummaryTitle, summaryRowSpacer, productSummaryCost);

        GridPane ledgerMatrixGrid = new GridPane();
        ledgerMatrixGrid.setVgap(12);
        ledgerMatrixGrid.setHgap(10);
        ColumnConstraints c1 = new ColumnConstraints(); c1.setHgrow(Priority.ALWAYS);
        ColumnConstraints c2 = new ColumnConstraints(); c2.setHalignment(HPos.RIGHT);
        ledgerMatrixGrid.getColumnConstraints().addAll(c1, c2);

        Label subLabel = new Label("Subtotal"); subLabel.setTextFill(Color.web("#64748B"));
        Label subVal = new Label("₹" + String.format("%.2f", subtotal));
        Label shipLabel = new Label("Shipping Delivery Fee"); shipLabel.setTextFill(Color.web("#64748B"));
        Label shipVal = new Label("₹" + String.format("%.2f", shippingFee));
        Label taxLabel = new Label("Estimated Tax (5%)"); taxLabel.setTextFill(Color.web("#64748B"));
        Label taxVal = new Label("₹" + String.format("%.2f", estimatedTax));
        Label grandLabel = new Label("Total Outstanding Payout"); grandLabel.setFont(Font.font("System", FontWeight.BOLD, 15));
        Label grandVal = new Label("₹" + String.format("%.2f", finalTotal)); grandVal.setFont(Font.font("System", FontWeight.EXTRA_BOLD, 18)); grandVal.setTextFill(Color.web("#10B981"));

        ledgerMatrixGrid.add(subLabel, 0, 0); ledgerMatrixGrid.add(subVal, 1, 0);
        ledgerMatrixGrid.add(shipLabel, 0, 1); ledgerMatrixGrid.add(shipVal, 1, 1);
        ledgerMatrixGrid.add(taxLabel, 0, 2); ledgerMatrixGrid.add(taxVal, 1, 2);
        ledgerMatrixGrid.add(new Separator(), 0, 3, 2, 1);
        ledgerMatrixGrid.add(grandLabel, 0, 4); ledgerMatrixGrid.add(grandVal, 1, 4);

        Button commitPurchaseOrderBtn = new Button("Confirm & Place Order");
        commitPurchaseOrderBtn.setMaxWidth(Double.MAX_VALUE);
        commitPurchaseOrderBtn.setStyle("-fx-background-color: #4F46E5; -fx-text-fill: white; -fx-padding: 14; -fx-background-radius: 8px; -fx-font-weight: bold; -fx-font-size: 15px; -fx-cursor: hand;");
        
        commitPurchaseOrderBtn.setOnAction(e -> {
            if (shopNameField.getText().trim().isEmpty() || locationField.getText().trim().isEmpty() || phoneField.getText().trim().isEmpty()) {
                Alert warningModal = new Alert(Alert.AlertType.WARNING, "Please fill all address fields!");
                warningModal.showAndWait();
                return;
            }

            String email = (welcomePage.userEmail == null) ? "user@nukkaddrop.com" : welcomePage.userEmail;
            String formattedPrice = "₹" + String.format("%.2f", finalTotal);
            String inputName = shopNameField.getText().trim();
            String destination = locationField.getText().trim();
            String inputPhone = phoneField.getText().trim();

            if ("Online".equals(selectedPaymentMethod)) {
                PaymentGatewayBridge.initiateTransaction(finalTotal, "ND-ORD-" + System.currentTimeMillis(), () -> Platform.runLater(() -> {
                    saveLocalAndRemoteOrder(email, inputName, destination, inputPhone, productName, qty, formattedPrice, ownerEmail);
                    OrderPlacedPage.show(stage, productName, quantity, formattedPrice, destination, "ONLINE");
                }), () -> Platform.runLater(() -> new Alert(Alert.AlertType.ERROR, "Payment Failed!").showAndWait()));
            } else {
                saveLocalAndRemoteOrder(email, inputName, destination, inputPhone, productName, qty, formattedPrice + " (COD)", ownerEmail);
                OrderPlacedPage.show(stage, productName, quantity, formattedPrice, destination, "COD");
            }
        });

        summaryStickCard.getChildren().addAll(summaryHeaderLbl, productRowMetaBox, ledgerMatrixGrid, new Separator(), commitPurchaseOrderBtn);
        bodySplitWorkspace.getChildren().add(summaryStickCard);
        mainContainer.getChildren().add(bodySplitWorkspace);

        ScrollPane scrollRootWrapper = new ScrollPane(mainContainer);
        scrollRootWrapper.setFitToWidth(true);
        scrollRootWrapper.setStyle("-fx-background: #F8FAFC;");
        return new StackPane(scrollRootWrapper);
    }

    private void saveLocalAndRemoteOrder(String email, String shopName, String location, String phone, String productName, int qty, String pricePayload, String ownerEmail) {
        new Thread(() -> {
            try {
                com.google.cloud.firestore.Firestore db = com.google.firebase.cloud.FirestoreClient.getFirestore();
                com.google.cloud.firestore.DocumentSnapshot doc = db.collection("shops").document(ownerEmail).get().get();
                
                String actualOwnerName = "Unknown Owner";
                if (doc.exists()) {
                    actualOwnerName = doc.getString("ownerName");
                }

                String dateStr = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                String cleanOrderIdStr = "ND-ORD-" + System.currentTimeMillis();
                List<String> items = new ArrayList<>(); 
                items.add(productName);

                OrderData firestoreOrder = new OrderData(
                    cleanOrderIdStr, email, dateStr, pricePayload, items, qty, 
                    shopName, location, phone, actualOwnerName, ownerEmail, "Pending"
                );

                new OrderDAO().saveOrder(firestoreOrder);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void styleInputField(TextField field, String prompt) {
        field.setPromptText(prompt);
        field.setPrefHeight(40);
        field.setStyle("-fx-background-color: #F8FAFC; -fx-border-color: #E2E8F0; -fx-border-radius: 6px;");
    }

    private Label createFieldLabel(String labelText) {
        Label lbl = new Label(labelText);
        lbl.setFont(Font.font("System", FontWeight.SEMI_BOLD, 12));
        lbl.setTextFill(Color.web("#475569"));
        return lbl;
    }

    private void applySegmentTabStyle(Button btn, boolean isActive) {
        btn.setStyle(isActive ? "-fx-background-color: white; -fx-text-fill: #4F46E5; -fx-border-color: #4F46E5; -fx-border-radius: 8px; -fx-padding: 12px;" 
                            : "-fx-background-color: #F8FAFC; -fx-text-fill: #64748B; -fx-border-color: #E2E8F0; -fx-border-radius: 8px; -fx-padding: 12px;");
    }

    @Override
    public void start(Stage stage) throws Exception { }
}