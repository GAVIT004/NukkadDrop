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
import com.prabhat.model.shopmodel;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class shopdao {

     public static Firestore Shopkeeperdb;


    public void addData(String collectionName, String documentId, shopmodel shopModel)
            throws ExecutionException, InterruptedException {
            collectionName="Shopkeeper";
            documentId = "Shopkeeper1";
        // Add card object to Firestore using documentId
        DocumentReference docRef = Shopkeeperdb.collection(collectionName).document(documentId);
        ApiFuture<WriteResult> result = docRef.set(shopModel);

        // Wait until Firestore write completes (optional)
        result.get(); // if you remove this, it becomes fully async
    }

    public List<shopmodel> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            CollectionReference doctrack_colRef = Shopkeeperdb.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<shopmodel> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                shopmodel model = doctrack_document.toObject(shopmodel.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
            throw e;
         }
    }
}