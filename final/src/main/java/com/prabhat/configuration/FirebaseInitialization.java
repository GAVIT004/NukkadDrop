package com.prabhat.configuration;

import java.io.FileInputStream;
import java.util.List;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.dao.ProductDao;
import com.prabhat.dao.delivarydao;
import com.prabhat.dao.shopdao;

public class FirebaseInitialization {

    public static void intializeFirebase() {
        try {
            // Check if Firebase is already initialized to avoid "app already exists" error
            List<FirebaseApp> firebaseApps = FirebaseApp.getApps();
            if (firebaseApps != null && !firebaseApps.isEmpty()) {
                System.out.println("ℹ️ Firebase already initialized, skipping...");
                return;
            }

            // Path to your JSON service account key
            FileInputStream serviceAccount = new FileInputStream(
                    "final/src/main/resources/superx-8132e-firebase-adminsdk-fbsvc-7ae8c382eb.json");

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .build();

            FirebaseApp.initializeApp(options);
            System.out.println("✅ Firebase initialized successfully!");

            // Get the Firestore instance
            Firestore db = FirestoreClient.getFirestore();

            // Link the database instance to your DAOs
            // bussdao.BussinessOwnerdb = db;
            delivarydao.DeliveryPartnerdb = db;
            shopdao.Shopkeeperdb = db;
            ProductDao.prodDb = db;
            
            // Note: If boRegistration.Registerdb is still needed, keep it, 
            // but usually, the registration UI should use the Controller/DAO.

        } catch (Exception e) {
            System.err.println("❌ Critical Error during Firebase Initialization: " + e.getMessage());
            e.printStackTrace();
        }
    }
}