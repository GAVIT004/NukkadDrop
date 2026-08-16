package com.prabhat.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteBatch;
import com.google.cloud.firestore.WriteResult;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.BusinessOwnerDataAd;

public class bussdao {

    private static final String COLLECTION = "BussinessOwner";

    // Centralized Firestore access
    private Firestore getDb() {
        return FirestoreClient.getFirestore();
    }

    /**
     * Adds a Business Owner using their email as the Document ID.
     */
    public void addData(BusinessOwnerDataAd businessOwnerData)
            throws ExecutionException, InterruptedException {
        String documentId = businessOwnerData.getEmail();
        DocumentReference docRef = getDb().collection(COLLECTION).document(documentId);
        
        ApiFuture<WriteResult> result = docRef.set(businessOwnerData);
        result.get(); 
        System.out.println("✅ Business Owner data saved for: " + documentId);
    }

    /**
     * Checks if a user is registered as a Business Owner.
     */
    public boolean isBusinessOwner(String email) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = getDb().collection(COLLECTION).document(email).get().get();
        return doc.exists();
    }

    /**
     * Updates specific fields for a Business Owner.
     */
    public void updateBusinessData(String email, Map<String, Object> updates) 
            throws ExecutionException, InterruptedException {
        DocumentReference docRef = getDb().collection(COLLECTION).document(email);
        ApiFuture<WriteResult> result = docRef.update(updates);
        result.get();
    }

    /**
     * Specifically updates the product and pending order lists.
     */
    public void updateProductReferences(String email, List<DocumentReference> prodList)
            throws ExecutionException, InterruptedException {
        DocumentReference docRef = getDb().collection(COLLECTION).document(email);
        
        // Using WriteBatch is safer for multiple updates
        WriteBatch batch = getDb().batch();
        batch.update(docRef, "productInfo", prodList);
        batch.update(docRef, "pendingOrder", prodList);
        
        batch.commit().get();
    }

    /**
     * Fetches all Business Owners for admin view.
     */
    public List<BusinessOwnerDataAd> getAllBusinessOwners() throws ExecutionException, InterruptedException {
        List<BusinessOwnerDataAd> list = new ArrayList<>();
        ApiFuture<QuerySnapshot> future = getDb().collection(COLLECTION).get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

        for (QueryDocumentSnapshot doc : documents) {
            list.add(doc.toObject(BusinessOwnerDataAd.class));
        }
        return list;
    }

    /**
     * Fetches the count of Business Owners for the dashboard.
     */
    public int getBusinessOwnerCount() {
        try {
            return (int) getDb().collection(COLLECTION).count().get().get().getCount();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}