package com.smartpark.model;

public class ParkingSlot {
    private String slotId;
    private boolean occupied;
    private String vehicleNumber;

    public ParkingSlot(String slotId){
        this.slotId = slotId;
        this.occupied = false;
        this.vehicleNumber = null;
    }

    public String getSlotId(){
        return slotId;
    }

    public boolean isOccupied(){
        return occupied;
    }

    public void setOccupied(boolean occupied){
        this.occupied = occupied;
    }

    public void setVehicleNumber(String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber(){
        return vehicleNumber;
    }
}
