package com.example.demo.service;

import com.example.demo.model.Proposal;
import com.example.demo.model.Route;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Service
public class RouteService {

    @Autowired
    private ProposalService proposalService;

    // The Logic: "Here is a trip ID, calculate the best route for me"
    public Route generateRoute(String tripId) throws ExecutionException, InterruptedException {
        // 1. Get all the proposals for this trip
        List<Proposal> proposals = proposalService.getProposalsForTrip(tripId);

        if (proposals.isEmpty()) {
            throw new RuntimeException("No proposals found for this trip!");
        }

        // 2. RUN ALGORITHM (Dijkstra/Greedy)
        // For MVP Step 1: We just take them all and list them 1-by-1
        // TODO: Replace this with real Math later
        Route route = new Route();
        route.setRouteId(UUID.randomUUID().toString());
        route.setTripId(tripId);
        
        List<Route.Stop> stops = new ArrayList<>();
        int order = 1;
        double totalCost = 0;

        for (Proposal p : proposals) {
            Route.Stop stop = new Route.Stop();
            stop.setOrder(order++);
            stop.setProposalId(p.getProposalId());
            stop.setDescription(p.getDescription());
            stop.setArrivalTime("10:00"); // Dummy time
            
            stops.add(stop);
            totalCost += p.getPrice();
        }

        route.setStops(stops);
        route.setTotalCost(totalCost);

        // 3. Save the calculated route to Firebase
        DatabaseReference db = FirebaseDatabase.getInstance().getReference("routes");
        db.child(route.getRouteId()).setValueAsync(route);

        return route;
    }
}