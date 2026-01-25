package com.example.demo.controller;

import com.example.demo.model.Route;
import com.example.demo.service.RouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteService routeService;

    // Android calls this: "POST /api/routes/generate?tripId=123"
    @PostMapping("/generate")
    public Route generateRoute(@RequestParam String tripId) throws Exception {
        return routeService.generateRoute(tripId);
    }
}