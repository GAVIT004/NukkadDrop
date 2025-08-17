package com.prabhat.dao;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.cloud.firestore.WriteResult;
import com.prabhat.configuration.FirebaseInitialization;
// import com.sainiksewaa.FirebaseJavaFXApp;
import com.prabhat.model.Deliverypart;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class delivarydao {

    public static Firestore DeliveryPartnerdb;

    public void addData(String collectionName, String documentId, Map<String, Object> deliverypart)
            throws ExecutionException, InterruptedException {
        // Add card object to Firestore using documentId
        DocumentReference docRef = DeliveryPartnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(deliverypart);

        // Wait until Firestore write completes (optional)
        result.get(); // if you remove this, it becomes fully async
    }

    public List<Deliverypart> getUnVerifiedDataList(String doctrack_collection) {
        try {
            ApiFuture<QuerySnapshot> doctrack_colRef = DeliveryPartnerdb.collection(doctrack_collection)
                                            .whereEqualTo("isVerified", false)
                                            .get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_colRef.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<Deliverypart> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                Deliverypart model = doctrack_document.toObject(Deliverypart.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            System.out.println("Unverified List : " + mainOfficeList_dataList);
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
         }
         return null;
    }

    public List<Deliverypart> getVerifiedDataList(String doctrack_collection) {
        try {
            ApiFuture<QuerySnapshot> doctrack_colRef = DeliveryPartnerdb.collection(doctrack_collection)
                                            .whereEqualTo("isVerified", true)
                                            .get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_colRef.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<Deliverypart> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                Deliverypart model = doctrack_document.toObject(Deliverypart.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
         }
         return null;
    }

    public void updateDeliveryData(String collectionName, String documentId, Map<String, Object> prodData)
            throws ExecutionException, InterruptedException {
            // collectionName="BusinessOwner";
            // documentId = "BusinessOwner1";
        // Add card object to Firestore using documentId
        DocumentReference docRef = DeliveryPartnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.update(prodData);
        result.get(); // if you remove this, it becomes fully async
    }

    public void updateDeliveryDataByEmail(String email, String updateKey, Map<String, Object> updates) throws Exception {

        // Query the document where email equals the given value
        ApiFuture<QuerySnapshot> future = DeliveryPartnerdb.collection("Delivery Partner")
                                            .whereEqualTo("email", email)
                                            .get();

        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            if (!documents.isEmpty()) {
                for (QueryDocumentSnapshot doc : documents) {
                    doc.getReference().update(updateKey,updates).get();  // apply update
                }
            } else {
                System.out.println("No delivery partner found with email: " + email);
            }
    }

    public void updateDeliveryPartnerStatus(String email, String updateKey, boolean value) {

        try {
        // Query the document where email equals the given value
        ApiFuture<QuerySnapshot> future = DeliveryPartnerdb.collection("Delivery Partner")
                                            .whereEqualTo("email", email)
                                            .get();

        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            if (!documents.isEmpty()) {
                for (QueryDocumentSnapshot doc : documents) {
                    doc.getReference().update(updateKey,value).get();  // apply update
                }
            } else {
                System.out.println("No delivery partner found with email: " + email);
            }
        }catch(Exception exp) {
            exp.printStackTrace();
        }
    }

    public void deleteDeliveryPartner(String Collection, String DocID) {

        DeliveryPartnerdb.collection(Collection).document(DocID).delete();
    }

    

}