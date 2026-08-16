package com.prabhat;

import com.prabhat.configuration.FirebaseInitialization;
import com.prabhat.view.welcomePage;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        // Initialize Firebase first
        FirebaseInitialization.intializeFirebase();
        
        System.out.println("🚀 NukkadDrop System Starting...");
        
        // Launch the application
        Application.launch(welcomePage.class, args);
    }
}