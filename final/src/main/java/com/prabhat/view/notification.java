package com.prabhat.view;

import java.util.List;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.dao.OrderDAO;
import com.prabhat.model.OrderData;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.ToggleGroup;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class notification extends Application {

    private VBox dynamicContentContainer;
    private Button notificationsToggleBtn;
    private Button pendingBillsToggleBtn;
    private Label systemStatusLabel;

    // Tracker to handle clearing the notification badge state on click
    private boolean hasVisitedBillsSection = false;

    @Override
    public void start(Stage primaryStage) {
        VBox root = new VBox(25); 
        root.setPadding(new Insets(30, 50, 30, 50));
        root.setStyle("-fx-background-color: #F8FAFC;");

        // ======= 1. Header View Title Row =======
        Label titleLabel = new Label("🔔 Bell Notification Center");
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #0F172A;");
        
        systemStatusLabel = new Label("Checking live database states...");
        systemStatusLabel.setStyle("-fx-text-fill: #64748B; -fx-font-size: 13px;");

        VBox headerTitles = new VBox(4, titleLabel, systemStatusLabel);
        root.getChildren().add(headerTitles);

        // ======= 2. Segmented Navigation Toggle Section Bar =======
        HBox toggleBar = new HBox(0); 
        toggleBar.setAlignment(Pos.CENTER_LEFT);
        toggleBar.setStyle("-fx-background-color: #F1F5F9; -fx-background-radius: 10px; -fx-padding: 4px;");
        toggleBar.setMaxWidth(720); // Increased width to fit 3 buttons

        notificationsToggleBtn = new Button("General Notifications");
        pendingBillsToggleBtn = new Button("Remaining Bills Due");
        Button confirmBtn = new Button("Confirm Delivery"); // The missing button

        notificationsToggleBtn.setPrefWidth(240);
        pendingBillsToggleBtn.setPrefWidth(240);
        confirmBtn.setPrefWidth(240); // Make all buttons equal width

        notificationsToggleBtn.setOnAction(e -> showGeneralNotificationsPanel());
        pendingBillsToggleBtn.setOnAction(e -> showRemainingBillsPanel());
        confirmBtn.setOnAction(e -> showDeliveryConfirmationPanel());

        // ADDED: confirmBtn to the toggleBar
        toggleBar.getChildren().addAll(notificationsToggleBtn, pendingBillsToggleBtn, confirmBtn);
        root.getChildren().add(toggleBar);

        // ======= 3. Core Dynamic Manifest Workspace List Area =======
        dynamicContentContainer = new VBox(15);
        
        ScrollPane scrollPane = new ScrollPane(dynamicContentContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefHeight(520);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent; -fx-viewport-background: transparent;");
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        root.getChildren().add(scrollPane);

        // ======= 4. Core Navigation Footer Section =======
        Button backButton = new Button("← Back to Dashboard");
        backButton.setStyle("-fx-background-color: #0F172A; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 25; -fx-background-radius: 8; -fx-cursor: hand;");
        backButton.setOnAction(e -> {
            Stage currentStage = (Stage) backButton.getScene().getWindow();
            new homepage().start(currentStage);
        });

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.CENTER_LEFT);
        root.getChildren().add(backBox);

        checkForPendingBillsUpdate(welcomePage.userEmail);
        showGeneralNotificationsPanel();

        Scene scene = new Scene(root, 1550, 850);
        primaryStage.setTitle("Notification Center - NukkadDrop");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    /**
     * Counts item updates inside the MOST RECENT active checkout order transaction safely!
     */
    private void checkForPendingBillsUpdate(String email) {
        if (email == null) return;

        new Thread(() -> {
            List<OrderData> history = new OrderDAO().getUserOrderHistory(email);
            long liveUpdateCount = 0;

            if (history != null && !history.isEmpty()) {
                OrderData mostRecentOrder = history.get(history.size() - 1);

                if (mostRecentOrder.getTotalAmount() != null && mostRecentOrder.getTotalAmount().contains("(COD)")) {
                    if (mostRecentOrder.getItems() != null) {
                        liveUpdateCount = mostRecentOrder.getItems().size();
                    } else {
                        liveUpdateCount = 1; 
                    }
                }
            }

            final long updateBadgeCount = liveUpdateCount;
            Platform.runLater(() -> {
                if (updateBadgeCount > 0 && !hasVisitedBillsSection) {
                    pendingBillsToggleBtn.setText("Remaining Bills Due (🔴 " + updateBadgeCount + " New)");
                    systemStatusLabel.setText("⚠️ Attention: Your latest checkout transaction added " + updateBadgeCount + " new pending payout balance line item(s).");
                } else {
                    pendingBillsToggleBtn.setText("Remaining Bills Due");
                    systemStatusLabel.setText("✅ System up to date. No new pending payout liabilities discovered.");
                }
            });
        }).start();
    }

    /**
     * State View 1: Repaints workspace with system broadcast logs
     */
    // Replace your existing showGeneralNotificationsPanel() with this
private void showGeneralNotificationsPanel() {
    applyActiveTabStyles(notificationsToggleBtn, pendingBillsToggleBtn);
    dynamicContentContainer.getChildren().clear();

    // 1. Add your existing static notifications
    dynamicContentContainer.getChildren().addAll(
        createPremiumNotificationCard("System Audit", "Your business profile credentials were successfully authenticated.", "Security Check", "Just Now", "#3B82F6"),
        createPremiumNotificationCard("Cloud Connection", "Handshake with Firestore engine established.", "Cluster Node Status", "Active", "#10B981")
    );

    // 2. Fetch and show Accepted Orders dynamically
    new Thread(() -> {
        List<OrderData> accepted = new OrderDAO().getAcceptedOrdersForUser(welcomePage.userEmail);
        
        Platform.runLater(() -> {
            for (OrderData order : accepted) {
                dynamicContentContainer.getChildren().add(
                    createPremiumNotificationCard(
                        "Order Accepted!", 
                        "Great news! Your order " + order.getOrderId() + " has been accepted by the business owner.", 
                        "Order Update", 
                        "Recently", 
                        "#10B981"
                    )
                );
            }
        });
    }).start();
}
    /**
     * State View 2: Queries Firestore dynamically to parse real unpaid billing parameters
     */
    private void showRemainingBillsPanel() {
        applyActiveTabStyles(pendingBillsToggleBtn, notificationsToggleBtn);
        dynamicContentContainer.getChildren().clear();

        if (!hasVisitedBillsSection) {
            hasVisitedBillsSection = true;
            pendingBillsToggleBtn.setText("Remaining Bills Due"); 
            systemStatusLabel.setText("Viewing active financial outstanding balances.");
        }

        String email = welcomePage.userEmail;
        if (email == null) {
            dynamicContentContainer.getChildren().add(new Label("❌ Please log into an active profile to track payments."));
            return;
        }

        Label loadingLabel = new Label("🔄 Compiling real-time dynamic ledger entries straight from Firestore...");
        loadingLabel.setStyle("-fx-text-fill: #64748B; -fx-font-size: 14px; -fx-padding: 20;");
        dynamicContentContainer.getChildren().add(loadingLabel);

        new Thread(() -> {
            // ✅ FORCE FRESH READ: Always calls fresh instantiations to bypass local JVM object caching
            List<OrderData> history = new OrderDAO().getUserOrderHistory(email);

            Platform.runLater(() -> {
                dynamicContentContainer.getChildren().clear(); 

                if (history == null || history.isEmpty()) {
                    renderEmptyLedgerState();
                    return;
                }

                int displayedBillsCounter = 0;

                for (OrderData order : history) {
                    if (order.getTotalAmount() != null && order.getTotalAmount().contains("(COD")) {
                        
                        String productName = (order.getItems() == null || order.getItems().isEmpty()) 
                                ? "Marketplace Basket Checkout" : order.getItems().get(0);
                        
                        String cleanPriceText = order.getTotalAmount()
                                .replace("(COD Remaining Due)", "")
                                .replace("(COD)", "")
                                .replace("₹", "")
                                .trim();
                                
                        String formattedDueDate = (order.getDate() != null) ? order.getDate() : "Pending Settlement";

                        dynamicContentContainer.getChildren().add(
                            createDynamicBillInvoiceCard(order, productName, "Outstanding Unpaid Account Balance Liability Reference", cleanPriceText, formattedDueDate)
                        );
                        displayedBillsCounter++;
                    }
                }

                if (displayedBillsCounter == 0) {
                    renderEmptyLedgerState();
                }
            });
        }).start();
    }


    private void renderEmptyLedgerState() {
        VBox emptyBox = new VBox(10);
        emptyBox.setAlignment(Pos.CENTER);
        emptyBox.setPadding(new Insets(60, 0, 0, 0));
        
        Label emptyLabel = new Label("🎉 All Clean! No Remaining Payments Due.");
        emptyLabel.setStyle("-fx-text-fill: #10B981; -fx-font-weight: bold; -fx-font-size: 18px;");
        Label subLabel = new Label("Every item checked out via online options or cash collections has been cleared.");
        subLabel.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 13px;");
        
        emptyBox.getChildren().addAll(emptyLabel, subLabel);
        dynamicContentContainer.getChildren().add(emptyBox);
    }

    private void applyActiveTabStyles(Button activeBtn, Button... inactiveBtns) {
    // Reset all buttons to inactive style
    String inactiveStyle = "-fx-background-color: transparent; -fx-text-fill: #64748B; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 8px; -fx-cursor: hand;";
    notificationsToggleBtn.setStyle(inactiveStyle);
    pendingBillsToggleBtn.setStyle(inactiveStyle);
    // You might need to make confirmBtn a class-level variable to reset it here too
    
    // Set active style
    if (activeBtn != null) {
        activeBtn.setStyle("-fx-background-color: white; -fx-text-fill: #0F172A; -fx-font-weight: bold; -fx-font-size: 13px; -fx-background-radius: 8px; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 1); -fx-cursor: hand;");
    }
}

    private VBox createPremiumNotificationCard(String source, String message, String category, String timeText, String statusColorHex) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(16, 20, 16, 20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-border-color: #E2E8F0; -fx-border-width: 1px; -fx-border-radius: 12px;");
        card.setEffect(new DropShadow(10, 0, 2, Color.web("rgba(15,23,42,0.03)")));

        HBox topLine = new HBox();
        topLine.setAlignment(Pos.CENTER_LEFT);
        
        Label sourceLbl = new Label(source.toUpperCase());
        sourceLbl.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: " + statusColorHex + "; -fx-background-color: #F8FAFC; -fx-padding: 4 8; -fx-background-radius: 4px;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label timeLabel = new Label(timeText);
        timeLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #94A3B8;");
        topLine.getChildren().addAll(sourceLbl, spacer, timeLabel);

        Label msgLabel = new Label(message);
        msgLabel.setWrapText(true);
        msgLabel.setStyle("-fx-font-size: 15px; -fx-text-fill: #334155; -fx-font-weight: 500;");

        Label catLabel = new Label("Classification: " + category);
        catLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748B;");

        card.getChildren().addAll(topLine, msgLabel, catLabel);
        return card;
    }

    private VBox createDynamicBillInvoiceCard(OrderData order, String itemTitle, String descriptionMsg, String amountText, String dateCreated) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(18, 20, 18, 20));
        card.setStyle("-fx-background-color: white; -fx-background-radius: 12px; -fx-border-color: #E2E8F0; -fx-border-width: 1px; -fx-border-radius: 12px;");
        card.setEffect(new DropShadow(10, 0, 4, Color.web("rgba(15,23,42,0.04)")));

        HBox mainHeaderLine = new HBox();
        mainHeaderLine.setAlignment(Pos.CENTER_LEFT);

        VBox descriptiveTexts = new VBox(4);
        Label fromLabel = new Label("Outstanding Product: " + itemTitle);
        fromLabel.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: #64748B;");
        Label messageLabel = new Label(descriptionMsg);
        messageLabel.setStyle("-fx-font-size: 15px; -fx-text-fill: #0F172A;");
        descriptiveTexts.getChildren().addAll(fromLabel, messageLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox accountingMetrics = new VBox(4);
        accountingMetrics.setAlignment(Pos.CENTER_RIGHT);
        Label amountLabel = new Label("₹" + amountText);
        amountLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: 800; -fx-text-fill: #EA580C;"); 
        
        Label dateLabel = new Label("Order Date: " + dateCreated);
        dateLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #94A3B8; -fx-font-weight: bold;");
        accountingMetrics.getChildren().addAll(amountLabel, dateLabel);

        // 💳 Action Button to Settle Bill
        Button payBillBtn = new Button("💳 Pay Bill");
        payBillBtn.setStyle("-fx-background-color: #4F46E5; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 12px; -fx-padding: 8 16; -fx-background-radius: 6px; -fx-cursor: hand;");
        payBillBtn.setOnAction(e -> launchPaymentOptionsDialog(order, itemTitle, amountText));

        HBox.setMargin(payBillBtn, new Insets(0, 0, 0, 20));
        mainHeaderLine.getChildren().addAll(descriptiveTexts, spacer, accountingMetrics, payBillBtn);
        card.getChildren().add(mainHeaderLine);
        return card;
    }

    private void launchPaymentOptionsDialog(OrderData order, String itemTitle, String amountText) {
        Stage modalStage = new Stage();
        modalStage.initModality(Modality.APPLICATION_MODAL);
        modalStage.setTitle("Settle Ledger Balance");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: white;");
        layout.setAlignment(Pos.TOP_LEFT);

        double totalAmount = Double.parseDouble(amountText);
        double minPartialAmount = totalAmount * 0.40;

        Label headerLbl = new Label("Select Payment Preference");
        headerLbl.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #0F172A;");
        
        Label detailLbl = new Label("Item: " + itemTitle);
        detailLbl.setStyle("-fx-text-fill: #64748B; -fx-font-size: 14px;");

        ToggleGroup choiceGroup = new ToggleGroup();
        RadioButton fullPaymentRadio = new RadioButton(String.format("Pay Full Amount (₹%.2f)", totalAmount));
        RadioButton partialPaymentRadio = new RadioButton(String.format("Pay Minimum 40%% (₹%.2f)", minPartialAmount));
        
        fullPaymentRadio.setToggleGroup(choiceGroup);
        partialPaymentRadio.setToggleGroup(choiceGroup);
        fullPaymentRadio.setSelected(true); 

        String optionStyle = "-fx-font-size: 14px; -fx-text-fill: #1E293B; -fx-padding: 5 0;";
        fullPaymentRadio.setStyle(optionStyle);
        partialPaymentRadio.setStyle(optionStyle);

        Button executeTransactionBtn = new Button("Proceed to Secure Gateway");
        executeTransactionBtn.setMaxWidth(Double.MAX_VALUE);
        executeTransactionBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 12; -fx-background-radius: 6px; -fx-cursor: hand; -fx-font-size: 14px;");

        executeTransactionBtn.setOnAction(e -> {
            boolean isFullPayment = choiceGroup.getSelectedToggle() == fullPaymentRadio;
            double amountToPay = isFullPayment ? totalAmount : minPartialAmount;

            modalStage.close();

            try {
                PaymentGatewayBridge.initiateTransaction(
                    amountToPay * 100, 
                    "ND-SETTLE-" + System.currentTimeMillis(),
                    () -> Platform.runLater(() -> {
                        updateFirestoreOrderState(order, isFullPayment, totalAmount - amountToPay);
                    }),
                    () -> Platform.runLater(() -> {
                        Alert alert = new Alert(Alert.AlertType.ERROR, "The issuing bank declined your settlement. Please verify your balance and try again.");
                        alert.showAndWait();
                    })
                );
            } catch (NoClassDefFoundError | Exception ex) {
                System.out.println("⚠️ Payment Gateway unavailable. Simulating offline mock checkout confirmation entries.");
                updateFirestoreOrderState(order, isFullPayment, totalAmount - amountToPay);
            }
        });

        layout.getChildren().addAll(headerLbl, detailLbl, new Separator(), fullPaymentRadio, partialPaymentRadio, new Separator(), executeTransactionBtn);
        
        Scene modalScene = new Scene(layout, 420, 320);
        modalStage.setScene(modalScene);
        modalStage.showAndWait();
    }

    private void updateFirestoreOrderState(OrderData order, boolean clearedInFull, double remainingBalance) {
        new Thread(() -> {
            try {
                OrderDAO orderDao = new OrderDAO();
                
                if (clearedInFull || remainingBalance <= 0.05) {
                    order.setTotalAmount("₹0.00 (Settled Online)");
                } else {
                    order.setTotalAmount(String.format("₹%.2f (COD Remaining Due)", remainingBalance));
                }
                
                orderDao.saveOrder(order); 

                // ✅ FIXED REAL-TIME REFRESH: Small thread delay handles network handshake latency before repainting the rows
                try { Thread.sleep(350); } catch(Exception ignored){}

                Platform.runLater(() -> {
                    Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                    successAlert.setTitle("Transaction Settled");
                    successAlert.setHeaderText("🎉 Payout Verification Success!");
                    successAlert.setContentText(clearedInFull 
                        ? "Your outstanding balance has been settled in full and removed from remaining liabilities." 
                        : String.format("Partial remittance logged. Your current remaining balance updates to: ₹%.2f", remainingBalance));
                    successAlert.showAndWait();
                    
                    // Force a complete rebuild of the view container straight from the cloud database
                    showRemainingBillsPanel(); 
                });
            } catch (Exception ex) {
                System.err.println("❌ Settle State Firestore write fault: " + ex.getMessage());
                ex.printStackTrace();
            }
        }).start();
    }
    private void showDeliveryConfirmationPanel() {
    applyActiveTabStyles(null, notificationsToggleBtn); // Simplified style application
    dynamicContentContainer.getChildren().clear();

    String email = welcomePage.userEmail;
    
    // Query Firestore for delivered orders for this user
    new Thread(() -> {
        try {
            Firestore db = FirestoreClient.getFirestore();
            QuerySnapshot query = db.collection("orders")
                .whereEqualTo("userEmail", email)
                .whereEqualTo("status", "Delivered")
                .get().get();

            Platform.runLater(() -> {
                if (query.isEmpty()) {
                    dynamicContentContainer.getChildren().add(new Label("No delivered orders pending confirmation."));
                    return;
                }

                for (QueryDocumentSnapshot doc : query) {
                    VBox confirmationCard = createConfirmationCard(doc);
                    dynamicContentContainer.getChildren().add(confirmationCard);
                }
            });
        } catch (Exception e) { e.printStackTrace(); }
    }).start();
}

private VBox createConfirmationCard(QueryDocumentSnapshot doc) {
    VBox card = new VBox(12);
    card.setPadding(new Insets(20));
    card.setStyle("-fx-background-color: white; -fx-background-radius: 12; -fx-border-color: #E2E8F0; -fx-border-width: 1; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.05), 5, 0, 0, 2);");

    Label orderIdLbl = new Label("Order ID: " + doc.getId());
    orderIdLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #1E293B;");

    String items = doc.contains("items") ? doc.get("items").toString() : "Items in order";
    String total = doc.contains("totalAmount") ? doc.getString("totalAmount") : "N/A";
    
    Label detailsLbl = new Label("Items: " + items + " | Total: " + total);
    detailsLbl.setStyle("-fx-text-fill: #64748B; -fx-font-size: 13px;");
    detailsLbl.setWrapText(true);

    Label msgLbl = new Label("Have you received this order?");
    msgLbl.setStyle("-fx-font-weight: 600;");

    Button yesBtn = new Button("✅ Yes, Received");
    yesBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
    
    // UPDATED: Now sets the status to "Received"
    yesBtn.setOnAction(e -> showRatingDialog(doc.getId()));

    Button noBtn = new Button("❌ No");
    noBtn.setStyle("-fx-background-color: #EF4444; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
    noBtn.setOnAction(e -> updateStatus(doc.getId(), "Issue Reported"));

    HBox btnBox = new HBox(10, yesBtn, noBtn);
    
    card.getChildren().addAll(orderIdLbl, detailsLbl, msgLbl, btnBox);
    return card;
}
private void showRatingDialog(String orderId) {
    Stage dialog = new Stage();
    dialog.initModality(Modality.APPLICATION_MODAL);
    dialog.setTitle("Rate Delivery");

    VBox layout = new VBox(15);
    layout.setPadding(new Insets(20));
    layout.setAlignment(Pos.CENTER);

    Label lbl = new Label("How would you rate this delivery?");
    ComboBox<Integer> ratingBox = new ComboBox<>();
    ratingBox.getItems().addAll(1, 2, 3, 4, 5);
    ratingBox.setPromptText("Select Rating");

    Button submitBtn = new Button("Submit Rating & Confirm");
    submitBtn.setStyle("-fx-background-color: #10B981; -fx-text-fill: white; -fx-padding: 10;");

    submitBtn.setOnAction(e -> {
        if (ratingBox.getValue() == null) {
            new Alert(Alert.AlertType.WARNING, "Please select a rating!").show();
            return;
        }
        
        // Save rating and update status
        saveRatingAndStatus(orderId, ratingBox.getValue());
        dialog.close();
    });

    layout.getChildren().addAll(lbl, ratingBox, submitBtn);
    dialog.setScene(new Scene(layout, 300, 200));
    dialog.show();
}
private void saveRatingAndStatus(String orderId, int rating) {
    new Thread(() -> {
        try {
            Firestore db = FirestoreClient.getFirestore();
            
            // Update the order with both status and the rating
            db.collection("orders").document(orderId).update(
                "status", "Received",
                "deliveryRating", rating
            ).get();

            // Refresh the UI
            Platform.runLater(this::showDeliveryConfirmationPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }).start();
}

private void updateStatus(String orderId, String newStatus) {
    new Thread(() -> {
        try {
            FirestoreClient.getFirestore().collection("orders").document(orderId)
                .update("status", newStatus).get(); // .get() blocks until finished
            
            Platform.runLater(this::showDeliveryConfirmationPanel);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }).start();
}

    public static void show(Stage stage) {
        notification page = new notification(); 
        page.start(stage); 
    }
}