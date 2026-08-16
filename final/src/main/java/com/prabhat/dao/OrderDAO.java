package com.prabhat.dao;



import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.cloud.firestore.QuerySnapshot;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.OrderData;



public class OrderDAO {

    private final Firestore db = FirestoreClient.getFirestore();



    /**

     * Fetches all orders for a specific user email.

     */

    public List<OrderData> getOrdersByUserEmail(String userEmail) {

        List<OrderData> orderList = new ArrayList<>();

        try {

            // We now query by userEmail instead of sellerEmail

            ApiFuture<QuerySnapshot> future = db.collection("orders")

                                                .whereEqualTo("userEmail", userEmail)

                                                .get();

            List<QueryDocumentSnapshot> documents = future.get().getDocuments();

            for (QueryDocumentSnapshot doc : documents) {

                orderList.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) {

            System.err.println("❌ Error fetching orders for user: " + e.getMessage());

            e.printStackTrace();

        }

        return orderList;

    }



    // --- Existing Methods ---



    public void saveOrder(OrderData order) {

        try {

            if (order == null || order.getSellerEmail() == null) return;



            DocumentSnapshot ownerDoc = db.collection("BusinessOwner").document(order.getSellerEmail()).get().get();

            String ownerAddress = ownerDoc.getString("address");



            Map<String, Object> data = new HashMap<>();

            data.put("orderId", order.getOrderId());

            data.put("userEmail", order.getUserEmail());

            data.put("date", order.getDate());

            data.put("totalAmount", order.getTotalAmount());

            data.put("items", order.getItems());

            data.put("quantity", order.getQuantity());

            data.put("shopName", order.getShopName());

            data.put("location", order.getLocation());

            data.put("phone", order.getPhone());

            data.put("ownerName", order.getOwnerName());

            data.put("pickupLocation", ownerAddress != null ? ownerAddress : "N/A");

            data.put("sellerEmail", order.getSellerEmail());

            data.put("status", order.getStatus());



            String id = order.getOrderId();

            if (id != null) {

                db.collection("orders").document(id).set(data).get();

                System.out.println("✅ Order saved successfully: " + id);

            } else {

                System.err.println("❌ Cannot save order: Order ID is null.");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }



    public List<OrderData> getOrdersByStatus(String sellerEmail, String status) {

        List<OrderData> orders = new ArrayList<>();

        try {

            QuerySnapshot query = db.collection("orders")

                    .whereEqualTo("sellerEmail", sellerEmail)

                    .whereEqualTo("status", status)

                    .get().get();



            for (QueryDocumentSnapshot doc : query.getDocuments()) {

                orders.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orders;

    }



    public OrderData getOrderById(String orderId) {

        try {

            if (orderId != null) {

                DocumentSnapshot doc = db.collection("orders").document(orderId).get().get();

                if (doc.exists()) {

                    return doc.toObject(OrderData.class);

                }

            } else {

                System.err.println("❌ Cannot fetch order: Order ID is null.");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }



    public void updateOrderStatus(String orderId, String newStatus) {

        try {

            db.collection("orders").document(orderId).update("status", newStatus).get();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }



    public List<OrderData> getOrdersForOwner(String sellerEmail) {

        List<OrderData> orders = new ArrayList<>();

        try {

            QuerySnapshot query = db.collection("orders")

                    .whereEqualTo("sellerEmail", sellerEmail)

                    .whereEqualTo("status", "Pending")

                    .get().get();

            for (QueryDocumentSnapshot doc : query.getDocuments()) {

                orders.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) { e.printStackTrace(); }

        return orders;

    }



    public List<OrderData> getOrdersForAccepted(String sellerEmail) {

        List<OrderData> orders = new ArrayList<>();

        try {

            QuerySnapshot query = db.collection("orders")

                    .whereEqualTo("sellerEmail", sellerEmail)

                    .whereEqualTo("status", "Accepted")

                    .get().get();

            for (QueryDocumentSnapshot doc : query.getDocuments()) {

                orders.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) { e.printStackTrace(); }

        return orders;

    }



    public List<OrderData> getAcceptedOrdersForUser(String userEmail) {

        List<OrderData> acceptedOrders = new ArrayList<>();

        try {

            QuerySnapshot query = db.collection("orders")

                    .whereEqualTo("userEmail", userEmail)

                    .whereEqualTo("status", "Accepted")

                    .get().get();

            for (QueryDocumentSnapshot doc : query.getDocuments()) {

                acceptedOrders.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) { e.printStackTrace(); }

        return acceptedOrders;

    }



    public List<OrderData> getUserOrderHistory(String email) {

        List<OrderData> history = new ArrayList<>();

        try {

            QuerySnapshot query = db.collection("orders")

                    .whereEqualTo("userEmail", email)

                    .get().get();

            for (QueryDocumentSnapshot doc : query.getDocuments()) {

                history.add(doc.toObject(OrderData.class));

            }

        } catch (Exception e) { e.printStackTrace(); }

        return history;

    }

} 

