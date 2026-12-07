
package com.smartpark.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ParkingSlot {

    @Id
    private String slotId;

    private boolean occupied;

    private String vehicleNumber;

    public ParkingSlot() {
    }

    public ParkingSlot(String slotId) {
        this.slotId = slotId;
        this.occupied = false;
        this.vehicleNumber = null;
    }

    public String getSlotId() {
        return slotId;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }
}
