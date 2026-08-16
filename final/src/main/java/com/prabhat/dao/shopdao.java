package com.prabhat.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.prabhat.model.shopmodel;

public class shopdao {

    public static Firestore Shopkeeperdb;

    /**
     * ✅ NEW METHOD: Specifically fetches all Shopkeepers.
     */
    public List<shopmodel> getAllShopkeepers() throws ExecutionException, InterruptedException {
        // We reuse your existing generic getDataList logic
        return getDataList("Shopkeeper");
    }

    /**
     * Retrieves a single shopkeeper's data as a Map.
     */
    public Map<String, Object> getShopData(String email) throws ExecutionException, InterruptedException {
        if (email == null || email.trim().isEmpty()) return null;
        String cleanEmail = email.trim().toLowerCase();

        DocumentReference docRef = Shopkeeperdb.collection("Shopkeeper").document(cleanEmail);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        DocumentSnapshot document = future.get();

        return document.exists() ? document.getData() : null;
    }

    /**
     * Adds a new Shopkeeper to Firestore.
     */
    public void addData(shopmodel shopModel) throws ExecutionException, InterruptedException {
        if (shopModel == null || shopModel.getEmail() == null || shopModel.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Shopkeeper email cannot be null for registration.");
        }
        String documentId = shopModel.getEmail().trim().toLowerCase(); 
        DocumentReference docRef = Shopkeeperdb.collection("Shopkeeper").document(documentId);
        ApiFuture<WriteResult> result = docRef.set(shopModel);
        result.get(); 
        System.out.println("✅ Shopkeeper data saved successfully for: " + documentId);
    }

    /**
     * Checks if a user exists in the Shopkeeper collection.
     */
    public boolean isShopkeeper(String email) throws ExecutionException, InterruptedException {
        if (email == null || email.trim().isEmpty()) return false;
        String cleanEmail = email.trim().toLowerCase();
        DocumentReference docRef = Shopkeeperdb.collection("Shopkeeper").document(cleanEmail);
        ApiFuture<DocumentSnapshot> future = docRef.get();
        return future.get().exists();
    }
    // Inside shopdao.java
public int getShopkeeperCount() {
    try {
        // Returns the count of documents in the "Shopkeeper" collection
        return Shopkeeperdb.collection("Shopkeeper").get().get().size();
    } catch (Exception e) {
        return 0;
    }
}

    /**
     * Retrieves all shopkeepers from a specific collection.
     */
    public List<shopmodel> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            CollectionReference doctrack_colRef = Shopkeeperdb.collection(doctrack_collection);
            ApiFuture<QuerySnapshot> doctrack_future = doctrack_colRef.get();
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();
            List<shopmodel> mainOfficeList_dataList = new ArrayList<>();

            for (QueryDocumentSnapshot doctrack_document : doctrack_documents) {
                shopmodel model = doctrack_document.toObject(shopmodel.class);
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
        } catch (Exception e) {
            System.err.println("❌ Error fetching data list: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}