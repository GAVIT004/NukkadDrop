package com.prabhat.dao;

import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import com.prabhat.model.ReviewData;

public class ReviewDAO {

    /**
     * Pushes a completed product rating document to the global "Reviews" collection.
     */
    public void saveReview(ReviewData review) throws Exception {
        Firestore db = FirestoreClient.getFirestore();
        db.collection("Reviews")
          .document(review.getReviewId())
          .set(review)
          .get(); // Forces synchronization block
    }
}