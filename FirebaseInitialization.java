package com.prabhat.configuration;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.dao.ProductDao;
import com.prabhat.dao.bussdao;
import com.prabhat.dao.delivarydao;
import com.prabhat.dao.shopdao;
// import com.vivek.dao.impl.admindaofirestoreimpl;
import com.prabhat.model.BusinessOwnerDataAd;
import com.prabhat.view.LoginPage_DP;
import com.prabhat.view.boRegistration;

import java.io.FileInputStream;
import java.io.IOException;

public class FirebaseInitialization {
    // static {

    // intializeFirebase();

    // }

    public static void intializeFirebase() {
        try {

            FileInputStream ServiceAccount = new FileInputStream(
                    "final/src/main/resources/superx-8132e-firebase-adminsdk-fbsvc-7ae8c382eb.json");
            FirebaseOptions SuperX = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(ServiceAccount)).build();
            FirebaseApp.initializeApp(SuperX);
            System.out.println("✅ Firebase initialized");

            Firestore db = FirestoreClient.getFirestore();

            bussdao.BussinessOwnerdb = db;
            delivarydao.DeliveryPartnerdb = db;
            shopdao.Shopkeeperdb = db;
            boRegistration.Registerdb = db;
            ProductDao.prodDb = db;
            // admindaofirestoreimpl.admindb = db;

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}