package com.example.demo.service;

import com.example.demo.model.Trip;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import org.springframework.stereotype.Service;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.ValueEventListener;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.List;
import java.util.ArrayList;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class TripService {

    public String createTrip(Trip trip) {
        // 1. Get a reference to the "trips" section in your database
        DatabaseReference database = FirebaseDatabase.getInstance().getReference("trips");

        // 2. Generate a unique ID for the trip if it doesn't have one
        if (trip.getTripId() == null) {
            String uniqueID = UUID.randomUUID().toString();
            trip.setTripId(uniqueID);
        }

        // 3. Save the data to Firebase (Non-blocking)
        database.child(trip.getTripId()).setValueAsync(trip);

        return trip.getTripId();
    }
    
    public Trip getTrip(String tripId) throws InterruptedException, ExecutionException {
        DatabaseReference database = FirebaseDatabase.getInstance().getReference("trips");
        
        // Create a "Future" (a box that will hold the data once it arrives)
        CompletableFuture<Trip> future = new CompletableFuture<>();

        // Attach a listener to read the data ONE time
        database.child(tripId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // Success: Convert JSON to Trip object and put it in the box
                    Trip trip = dataSnapshot.getValue(Trip.class);
                    future.complete(trip);
                } else {
                    // Trip not found
                    future.complete(null);
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                // Error handling
                future.completeExceptionally(databaseError.toException());
            }
        });

        // Block here and wait until the box is filled (Command Pattern)
        return future.get();
    }
    
    public List<Trip> getAllTrips() throws InterruptedException, ExecutionException {
        DatabaseReference database = FirebaseDatabase.getInstance().getReference("trips");
        CompletableFuture<List<Trip>> future = new CompletableFuture<>();

        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                List<Trip> tripList = new ArrayList<>();
                for (DataSnapshot child : snapshot.getChildren()) {
                    Trip trip = child.getValue(Trip.class);
                    if (trip != null) {
                        tripList.add(trip);
                    }
                }
                future.complete(tripList);
            }

            @Override
            public void onCancelled(DatabaseError error) {
                future.completeExceptionally(error.toException());
            }
        });

        return future.get();
    }
}