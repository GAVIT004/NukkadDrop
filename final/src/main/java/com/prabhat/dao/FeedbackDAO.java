package com.prabhat.dao;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.FeedbackData;

public class FeedbackDAO {
    private final Firestore db = FirestoreClient.getFirestore();

    public void submitFeedback(FeedbackData feedback) {
        new Thread(() -> {
            try {
                // ✅ FIXED: Added .get() to await the asynchronous server handshake execution safely
                db.collection("feedbacks").add(feedback).get();
                System.out.println("✅ Feedback successfully saved to Firestore!");
            } catch (Exception e) {
                System.err.println("❌ Failed to save feedback to Firestore: " + e.getMessage());
                e.printStackTrace();
            }
        }).start();
    }
}