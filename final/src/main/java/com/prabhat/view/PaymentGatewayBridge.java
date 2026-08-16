package com.prabhat.view;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;

public class PaymentGatewayBridge {

    // ⚠️ TODO: Replace this with your actual Test Key ID from your Razorpay Dashboard settings!
    private static final String RAZORPAY_KEY_ID = "rzp_test_SzZJ4Ko7xg87nu";

    public static void initiateTransaction(double amountInRupees, String orderReference, Runnable onSuccess, Runnable onFailure) {
        long amountInPaise = Math.round(amountInRupees * 100);

        // Generate a fully compliant standalone Razorpay Standard Checkout HTML file locally
        String htmlContent = 
            "<!DOCTYPE html>\n" +
            "<html>\n" +
            "<head>\n" +
            "   <title>NukkadDrop Secure Checkout</title>\n" +
            "   <meta name='viewport' content='width=device-width, initial-scale=1'>\n" +
            "   <script src='https://checkout.razorpay.com/v1/checkout.js'></script>\n" +
            "   <style>\n" +
            "       body { background-color: #F8FAFC; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }\n" +
            "       .card { background: white; padding: 40px; border-radius: 16px; box-shadow: 0 10px 25px rgba(15,23,42,0.08); text-align: center; max-width: 400px; }\n" +
            "       h2 { color: #0F172A; margin-bottom: 8px; }\n" +
            "       p { color: #64748B; margin-bottom: 24px; }\n" +
            "       .btn { background-color: #38BDF8; color: #0F172A; border: none; padding: 14px 28px; font-weight: bold; font-size: 16px; border-radius: 10px; cursor: pointer; transition: background 0.2s; }\n" +
            "       .btn:hover { background-color: #0EA5E9; }\n" +
            "   </style>\n" +
            "</head>\n" +
            "<body>\n" +
            "   <div class='card'>\n" +
            "       <h2>NukkadDrop Checkout</h2>\n" +
            "       <p>Processing payment of <b>₹" + amountInRupees + "</b><br>Reference: " + orderReference + "</p>\n" +
            "       <button class='btn' id='payBtn'>Click to Complete Payment</button>\n" +
            "   </div>\n" +
            "   <script>\n" +
            "       var options = {\n" +
            "           'key': '" + RAZORPAY_KEY_ID + "',\n" +
            "           'amount': '" + amountInPaise + "',\n" +
            "           'currency': 'INR',\n" +
            "           'name': 'NukkadDrop Marketplace',\n" +
            "           'description': 'Order Ref: " + orderReference + "',\n" +
            "           'handler': function (response) {\n" +
            "               alert('✅ Payment successful! Payment ID: ' + response.razorpay_payment_id);\n" +
            "               document.body.innerHTML = '<div class=\"card\"><h2>🎉 Payment Verified!</h2><p>You can return to the NukkadDrop desktop app window now.</p></div>';\n" +
            "           },\n" +
            "           'prefill': {\n" +
            "               'email': '" + (welcomePage.userEmail != null ? welcomePage.userEmail : "customer@nukkaddrop.com") + "'\n" +
            "           },\n" +
            "           'theme': { 'color': '#0F172A' }\n" +
            "       };\n" +
            "       var rzp = new Razorpay(options);\n" +
            "       document.getElementById('payBtn').onclick = function(e) { rzp.open(); };\n" +
            "       window.onload = function() { rzp.open(); };\n" + // Automatically auto-triggers checkout modal viewport bounds on load
            "   </script>\n" +
            "</body>\n" +
            "</html>";

        try {
            // Write out a temporary file to view inside browser execution contexts safely
            File tempCheckoutFile = File.createTempFile("nukkaddrop_checkout_", ".html");
            tempCheckoutFile.deleteOnExit(); // Automatically wipes cache on app close

            try (FileWriter writer = new FileWriter(tempCheckoutFile)) {
                writer.write(htmlContent);
            }

            // Launch standard system browser pointing to the temporary local checkout page
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(tempCheckoutFile.toURI());
                
                // Show tracking dialogue prompt overlay in JavaFX thread frame context box 
                Platform.runLater(() -> showVerificationDialog(onSuccess, onFailure));
            } else {
                throw new Exception("Desktop system browsing utilities not supported on host.");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            Platform.runLater(onFailure);
        }
    }

    private static void showVerificationDialog(Runnable onSuccess, Runnable onFailure) {
        Alert verificationPrompt = new Alert(Alert.AlertType.CONFIRMATION);
        verificationPrompt.setTitle("Secure Payment Verification");
        verificationPrompt.setHeaderText("Complete Your Secure Purchase");
        verificationPrompt.setContentText("We have opened the payment gateway sheet in your web browser.\n\nPlease click 'I Have Paid' once your transaction completes successfully.");

        ButtonType successBtnType = new ButtonType("✅ I Have Paid");
        ButtonType cancelBtnType = new ButtonType("❌ Cancel/Fail", ButtonBar.ButtonData.CANCEL_CLOSE);
        verificationPrompt.getButtonTypes().setAll(successBtnType, cancelBtnType);

        verificationPrompt.showAndWait().ifPresent(response -> {
            if (response == successBtnType) {
                onSuccess.run();
            } else {
                onFailure.run();
            }
        });
    }
}