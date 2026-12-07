package com.smartpark.service;

import com.smartpark.model.ParkingSlot;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParkingService {
    private final List<ParkingSlot> parkingSlots = new ArrayList<>();

    public ParkingService(){
        parkingSlots.add(new ParkingSlot("P1"));
        parkingSlots.add(new ParkingSlot("P2"));
        parkingSlots.add(new ParkingSlot("P3"));
        parkingSlots.add(new ParkingSlot("P4"));
        parkingSlots.add(new ParkingSlot("P5"));
    }

    public List<ParkingSlot> getAllSlots(){
        return parkingSlots;
    }

    public String parkVehicle(String vehicleNumber){

        if (vehicleNumber == null || vehicleNumber.isBlank()){
            return "Vehicle number cannot be empty.";
        }

        if (!vehicleNumber.matches("^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$")){
            return "Invalid vehicle number format.";
        }

        for (ParkingSlot slot : parkingSlots){
            if (slot.isOccupied() && vehicleNumber.equalsIgnoreCase(slot.getVehicleNumber())){
                return "This vehicle is already parked.";
            }
        }

        for (ParkingSlot slot : parkingSlots){
            if (!slot.isOccupied()){
                slot.setOccupied(true);
                slot.setVehicleNumber(vehicleNumber);

                return "Vehicle" + vehicleNumber + "parked successfully in slot" + slot.getSlotId();
            }
        }
        return "Sorry, no parking slot available.";
    }
    public String releaseVehicle(String vehicleNumber){

        if (vehicleNumber == null || vehicleNumber.isBlank()){
            return "Vehicle number cannot be empty.";
        }

        if (!vehicleNumber.matches("^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$")){
            return "Invalid vehicle number format.";
        }

        for (ParkingSlot slot : parkingSlots){

            if (slot.isOccupied()&&vehicleNumber.equals(slot.getVehicleNumber())){

                slot.setOccupied(false);
                slot.setVehicleNumber(null);

                return "Vehicle" + vehicleNumber + "released successfully from slot" + slot.getSlotId();
            }
        }
        return "Vehicle not found in parking.";
    }
}
