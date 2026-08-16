package com.prabhat.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.prabhat.model.Product;

public class ProductDao {

    public static Firestore prodDb;
    private static final String COLLECTION = "Product";

    /**
     * Fetches all products using manual mapping to ensure compatibility 
     * with both 'image' and 'mediaList' fields.
     */
    public List<Product> getDataList(String doctrack_collection) throws ExecutionException, InterruptedException {
        try {
            if (prodDb == null) {
                System.err.println("❌ ERROR: ProductDao.prodDb is null!");
                return new ArrayList<>();
            }

            QuerySnapshot querySnapshot = prodDb.collection(doctrack_collection).get().get();
            List<Product> productList = new ArrayList<>();

            for (QueryDocumentSnapshot doc : querySnapshot) {
                productList.add(mapDocToProduct(doc));
            }
            
            System.out.println("✅ Successfully fetched " + productList.size() + " products.");
            return productList;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Product> getProductsByOwner(String email) {
        List<Product> products = new ArrayList<>();
        try {
            if (prodDb == null) return products;

            QuerySnapshot querySnapshot = prodDb.collection(COLLECTION).get().get();
            
            for (QueryDocumentSnapshot doc : querySnapshot) {
                products.add(mapDocToProduct(doc));
            }
            
            System.out.println("✅ Fetched " + products.size() + " products.");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    /**
     * BRIDGE METHOD: Manually maps Firestore document to Product model.
     * Includes debug prints to verify data loading for each product.
     */
    private Product mapDocToProduct(QueryDocumentSnapshot doc) {
        Product p = new Product();
        p.setProductName(doc.getString("productName"));
        p.setProductDescription(doc.getString("productDescription"));
        p.setProductPrice(doc.getString("productPrice"));
        p.setProductCategory(doc.getString("productCategory"));
        p.setUploadedBy(doc.getString("uploadedBy"));
        
        Long qty = doc.getLong("productQuantity");
        p.setProductQuantity(qty != null ? qty.intValue() : 0);

        // ADDED DEBUG LINE
        System.out.println("DEBUG DAO: Mapping " + doc.getString("productName") + 
                           " | Category: " + doc.getString("productCategory") + 
                           " | Media: " + (doc.contains("mediaList") ? "Yes" : "No"));

        // Logic to handle both database structures:
        if (doc.contains("mediaList")) {
            p.setMediaList((List<String>) doc.get("mediaList"));
        } else if (doc.contains("image")) {
            p.setImage(doc.getString("image"));
        }
        
        return p;
    }

    public void saveProduct(Product product) throws ExecutionException, InterruptedException {
        if (prodDb == null) return;
        prodDb.collection(COLLECTION).document(product.getProductName()).set(product).get();
        System.out.println("✅ Product saved: " + product.getProductName());
    }
}