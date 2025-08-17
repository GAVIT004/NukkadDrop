package com.prabhat.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.CollectionReference;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.prabhat.dao.ProductDao;
import com.prabhat.model.Product;

public class ProductController {

    private ProductDao prodDao = new ProductDao();

    public List<Product> getProdDataList(String doctrack_collection) {
        try {
            return prodDao.getDataList(doctrack_collection);
         } catch (Exception e) {
            e.printStackTrace();
         }
         return null;
    }
    
}
