package com.smartpark.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ParkingController {
    @GetMapping("/api/parking")
    public String getParkingMessage(){
        return "Welcome to SmartPark! Parking Management System is running.";
    }
}
