package com.prabhat.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.prabhat.model.BusinessOwnerDataAd;
import com.prabhat.model.Product;

public class ProductDao {
 
    public static Firestore prodDb;

    public List<Product> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            CollectionReference doctrack_colRef = prodDb.collection(doctrack_collection);

            ApiFuture<QuerySnapshot> doctrack_future =  doctrack_colRef.get();
            
            QuerySnapshot doctrack_querySnapshot = doctrack_future.get();

            List<QueryDocumentSnapshot> doctrack_documents = doctrack_querySnapshot.getDocuments();//All Doc Get

            List<Product> mainOfficeList_dataList = new ArrayList<>();
            for (QueryDocumentSnapshot doctrack_document : doctrack_documents){//Hite ek Document kadhla
                System.out.println("Product Model Document : " + doctrack_document);
                Product model = doctrack_document.toObject(Product.class);//Document kadla tyacha Model hit bharla
                mainOfficeList_dataList.add(model);
            }
            return mainOfficeList_dataList;
         } catch (Exception e) {
            e.printStackTrace();
         }
         return null;
    }



}
