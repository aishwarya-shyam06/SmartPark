
package com.smartpark.service;

import com.smartpark.model.ParkingSlot;
import com.smartpark.repository.ParkingSlotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParkingService implements CommandLineRunner {

    private final ParkingSlotRepository repository;

    public ParkingService(ParkingSlotRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        if (repository.count() == 0) {
            repository.saveAll(List.of(
                    new ParkingSlot("P1"),
                    new ParkingSlot("P2"),
                    new ParkingSlot("P3"),
                    new ParkingSlot("P4"),
                    new ParkingSlot("P5")
            ));
        }
    }

    public List<ParkingSlot> getAllSlots() {
        return repository.findAll();
    }

    public String parkVehicle(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            return "Vehicle number cannot be empty.";
        }

        if (!vehicleNumber.matches("^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$")) {
            return "Invalid vehicle number format.";
        }

        List<ParkingSlot> parkingSlots = repository.findAll();

        for (ParkingSlot slot : parkingSlots) {
            if (slot.isOccupied() &&
                    vehicleNumber.equalsIgnoreCase(slot.getVehicleNumber())) {
                return "This vehicle is already parked.";
            }
        }

        for (ParkingSlot slot : parkingSlots) {
            if (!slot.isOccupied()) {

                slot.setOccupied(true);
                slot.setVehicleNumber(vehicleNumber);

                repository.save(slot);

                return "Vehicle " + vehicleNumber +
                        " parked successfully in slot " + slot.getSlotId();
            }
        }

        return "Sorry, no parking slot available.";
    }

    public String releaseVehicle(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            return "Vehicle number cannot be empty.";
        }

        if (!vehicleNumber.matches("^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$")) {
            return "Invalid vehicle number format.";
        }

        List<ParkingSlot> parkingSlots = repository.findAll();

        for (ParkingSlot slot : parkingSlots) {

            if (slot.isOccupied() &&
                    vehicleNumber.equalsIgnoreCase(slot.getVehicleNumber())) {

                slot.setOccupied(false);
                slot.setVehicleNumber(null);

                repository.save(slot);

                return "Vehicle " + vehicleNumber +
                        " released successfully from slot " + slot.getSlotId();
            }
        }

        return "Vehicle not found in parking.";
    }
}
