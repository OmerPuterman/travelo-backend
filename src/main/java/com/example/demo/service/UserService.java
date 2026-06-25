package com.example.demo.service;

import com.example.demo.model.User;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class UserService {

    public String createUser(User user) {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("users");
        
        // If no ID provided, generate one (Simulating a new registration)
        if (user.getUserId() == null || user.getUserId().isEmpty()) {
            user.setUserId(db.push().getKey());
        }

        db.child(user.getUserId()).setValueAsync(user);
        return user.getUserId();
    }

    public User getUser(String userId) throws InterruptedException, ExecutionException {
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("users");
        CompletableFuture<User> future = new CompletableFuture<>();

        db.child(userId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    future.complete(snapshot.getValue(User.class));
                } else {
                    future.complete(null);
                }
            }

            @Override
            public void onCancelled(DatabaseError error) {
                future.completeExceptionally(error.toException());
            }
        });
        return future.get();
    }
}