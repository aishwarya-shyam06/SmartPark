package com.smartpark.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class ParkingHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String vehicleNumber;
    private String slotId;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private Double parkingFee;

    public ParkingHistory(){
    }

    public ParkingHistory(String vehicleNumber, String slotId, LocalDateTime entryTime){
        this.vehicleNumber= vehicleNumber;
        this.slotId = slotId;
        this.entryTime = entryTime;
    }

    public Long getId(){
        return id;
    }
    public String getVehicleNumber(){
        return vehicleNumber;
    }
    public String getSlotId(){
        return slotId;
    }
    public LocalDateTime getEntryTime(){
        return entryTime;
    }
    public LocalDateTime getExitTime(){
        return exitTime;
    }
    public Double getParkingFee(){
        return parkingFee;
    }
    public void setExitTime(LocalDateTime exitTime){
        this.exitTime = exitTime;
    }
    public void setParkingFee(Double parkingFee){
        this.parkingFee = parkingFee;
    }
}
