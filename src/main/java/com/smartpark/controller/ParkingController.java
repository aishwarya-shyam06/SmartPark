package com.smartpark.controller;

import com.smartpark.model.ParkingHistory;
import com.smartpark.model.ParkingSlot;
import com.smartpark.service.ParkingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService){
        this.parkingService = parkingService;
    }

    @GetMapping("/api/parking")
    public String getParkingMessage(){
        return "Welcome to SmartPark! Parking Management System is running.";
    }

    @GetMapping("/api/parking/slots")
    public List<ParkingSlot> getAllSlots(){
        return parkingService.getAllSlots();
    }

    @GetMapping("/api/parking/summary")
    public Map<String, Long> getParkingSummary(){
        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("totalSlots", parkingService.getTotalSlots());
        summary.put("availableSlots", parkingService.getAvailableSlots());
        summary.put("occupiedSlots", parkingService.getOccupiedSlots());

        return summary;
    }

    @PostMapping("/api/parking/park")
    public String parkVehicle(@RequestParam String vehicleNumber){
        return parkingService.parkVehicle(vehicleNumber);
    }

    @PostMapping("/api/parking/release")
    public String releaseVehicle(@RequestParam String vehicleNumber){
        return parkingService.releaseVehicle(vehicleNumber);
    }

    @GetMapping("/api/parking/history")
    public List<ParkingHistory> getAllHistory(){
        return parkingService.getAllHistory();
    }

    @GetMapping("/api/parking/history/{vehicleNumber}")
    public List<ParkingHistory> getHistoryByVehicleNumber(@PathVariable String vehicleNumber){
        return parkingService.getHistoryByVehicleNumber(vehicleNumber);
    }
}
