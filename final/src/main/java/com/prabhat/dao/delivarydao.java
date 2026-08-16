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
import com.google.cloud.firestore.WriteResult;
import com.prabhat.model.Deliverypart;

public class delivarydao {

    public static Firestore DeliveryPartnerdb;
    private static final String COLLECTION = "Delivery Partner";

    /**
     * Fetches ALL delivery partners from the Firestore collection.
     */
    public List<Deliverypart> getAllDeliveryPartners() {
        try {
            // Get all documents in the collection
            ApiFuture<QuerySnapshot> future = DeliveryPartnerdb.collection(COLLECTION).get();
            return processQueryResults(future.get());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    /**
     * Saves Delivery Partner data using the email as the Document ID.
     */
    public void addData(String email, Map<String, Object> deliverypart)
            throws ExecutionException, InterruptedException {
        DocumentReference docRef = DeliveryPartnerdb.collection(COLLECTION).document(email);
        ApiFuture<WriteResult> result = docRef.set(deliverypart);
        result.get(); 
        System.out.println("✅ Delivery Partner registered: " + email);
    }

    /**
     * Checks if a delivery partner exists by email.
     */
    public boolean isDeliveryPartner(String email) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = DeliveryPartnerdb.collection(COLLECTION).document(email).get().get();
        return doc.exists();
    }

    /**
     * Fetches a single delivery partner by email.
     */
    public Deliverypart getDeliveryPartner(String email) throws ExecutionException, InterruptedException {
        DocumentSnapshot doc = DeliveryPartnerdb.collection(COLLECTION).document(email).get().get();
        if (doc.exists()) {
            return doc.toObject(Deliverypart.class);
        }
        return null;
    }

    /**
     * Updates specific field for a partner.
     */
    public void updateDeliveryPartnerStatus(String email, String updateKey, boolean value) {
        try {
            DocumentReference docRef = DeliveryPartnerdb.collection(COLLECTION).document(email);
            docRef.update(updateKey, value).get();
            System.out.println("✅ Status updated for: " + email);
        } catch (Exception exp) {
            exp.printStackTrace();
        }
    }

    public void deleteDeliveryPartner(String docID) {
        DeliveryPartnerdb.collection(COLLECTION).document(docID).delete();
    }

    // Helper to avoid repeating loop code
    private List<Deliverypart> processQueryResults(QuerySnapshot snapshot) {
        List<Deliverypart> list = new ArrayList<>();
        for (QueryDocumentSnapshot doc : snapshot.getDocuments()) {
            list.add(doc.toObject(Deliverypart.class));
        }
        return list;
    }
}