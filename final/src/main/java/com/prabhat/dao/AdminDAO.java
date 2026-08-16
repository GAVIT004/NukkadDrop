package com.prabhat.dao;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;

public class AdminDAO {
    
    public boolean isAdmin(String email) {
        try {
            Firestore db = FirestoreClient.getFirestore();
            // Querying the 'Admin' collection where emailField matches and role is 'admin'
            QuerySnapshot query = db.collection("Admin")
                .whereEqualTo("emailField", email)
                .whereEqualTo("role", "admin")
                .get().get();
            
            return !query.isEmpty();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}