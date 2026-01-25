package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {
    private String routeId;
    private String tripId;
    private List<Stop> stops; // The ordered list of places to visit
    private double totalCost;
    private double totalTime; // In minutes
    
    // Inner class for a single stop on the route
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Stop {
        private int order;          // 1, 2, 3...
        private String proposalId;  // Link back to the offer
        private String description; // Name of the place
        private String arrivalTime; 
    }
}