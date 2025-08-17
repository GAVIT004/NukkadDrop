package com.prabhat.controller;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class FirebaseAuthController {
    static String apiKey = "AIzaSyBrG_NmewlXfIOHtVZNJvpUuKdcQlnNIcM";

    public static boolean apiConnectivity(String email, String password) {

        // String finalLink =
        // "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="
        // + apiKey;
        String finalLink = "https://identitytoolkit.googleapis.com/v1/accounts:signUp?key=" + apiKey;

        try {
            URL url = new URL(finalLink);
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setDoOutput(true);
            String payLoad = String.format(
                    "{\"email\":\"%s\",\"password\":\"%s\",\"returnSecureToken\":true}",
                    email, password);
            OutputStream os = null;
            os = httpURLConnection.getOutputStream();
            os.write(payLoad.getBytes());
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                System.out.println("Account created sucessfully!!!");
                // login successful
                return true;
            } else {
                System.out.println("Cannot create account!!");
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    
}