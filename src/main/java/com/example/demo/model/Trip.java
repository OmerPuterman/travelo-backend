package com.example.demo.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Trip {
    private String tripId;
    private String guideId;
    private String destination;
    private String startDate;
    private double budget;
    private int numberOfTravelers;
    // We will add 'constraints' later
}