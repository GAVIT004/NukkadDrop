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
import com.prabhat.model.BusinessOwnerDataAd;
import com.prabhat.model.Product;
import com.prabhat.view.WelcomePage_DP;
import com.prabhat.view.welcomePage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

public class bussdao {

    public static Firestore BussinessOwnerdb;

    public void addData(String collectionName, String documentId, BusinessOwnerDataAd BusinessOwnerDataAd)
            throws ExecutionException, InterruptedException {
            // collectionName="BusinessOwner";
            // documentId = "BusinessOwner1";
        // Add card object to Firestore using documentId
        DocumentReference docRef = BussinessOwnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(BusinessOwnerDataAd);
        result.get(); // if you remove this, it becomes fully async
    }

    public void updateData(String collectionName, String documentId, List<DocumentReference> prodList)
            throws ExecutionException, InterruptedException {
            // collectionName="BusinessOwner";
            // documentId = "BusinessOwner1";
        // Add card object to Firestore using docum
        DocumentReference docRef = BussinessOwnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result1 = docRef.update("productInfo",prodList);
        result1.get();
        ApiFuture<WriteResult> result2 = docRef.update("pendingOrder",prodList);
        result2.get(); // if you remove this, it becomes fully async
    }

    public void addBussinessProdData(String collectionName, String documentId, Map<String, Object> prodData)
            throws ExecutionException, InterruptedException {
            // collectionName="BusinessOwner";
            // documentId = "BusinessOwner1";
        // Add card object to Firestore using documentId
        DocumentReference docRef = BussinessOwnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(prodData);

        List<DocumentReference> prodList = new ArrayList<>();
        prodList.add(docRef);

        updateData("BussinessOwner", welcomePage.userEmail + "_BussinessOwner", prodList);

        result.get(); // if you remove this, it becomes fully async
    }

    public void updateData(String collectionName, String documentId, Map<String, Object> prodData)
            throws ExecutionException, InterruptedException {
            // collectionName="BusinessOwner";
            // documentId = "BusinessOwner1";
        // Add card object to Firestore using documentId
        DocumentReference docRef = BussinessOwnerdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.update(prodData);
        result.get(); // if you remove this, it becomes fully async
    }

    public List<BusinessOwnerDataAd> getBussinessData(String collectionName)
            throws ExecutionException, InterruptedException {

                List<BusinessOwnerDataAd> bussinessDataList = new ArrayList<>();
        // Add card object to Firestore using documentId
        List<QueryDocumentSnapshot> documents = BussinessOwnerdb.collection(collectionName).get().get().getDocuments();

        for(QueryDocumentSnapshot document : documents) {
            BusinessOwnerDataAd model = document.toObject(BusinessOwnerDataAd.class);
            bussinessDataList.add(model);
        }

        return bussinessDataList;

    }

    public List<BusinessOwnerDataAd> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            CollectionReference doctrack_colRef = BussinessOwnerdb.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<BusinessOwnerDataAd> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                BusinessOwnerDataAd model = doctrack_document.toObject(BusinessOwnerDataAd.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
            throw e;
         }
    }
}