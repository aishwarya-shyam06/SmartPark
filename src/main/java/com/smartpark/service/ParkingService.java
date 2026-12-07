
package com.smartpark.service;

import com.smartpark.model.ParkingSlot;
import com.smartpark.model.ParkingHistory;
import com.smartpark.repository.ParkingSlotRepository;
import com.smartpark.repository.ParkingHistoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingService implements CommandLineRunner {

    private final ParkingSlotRepository repository;
    private final ParkingHistoryRepository historyRepository;

    public ParkingService(ParkingSlotRepository repository, ParkingHistoryRepository historyRepository) {
        this.repository = repository;
        this.historyRepository = historyRepository;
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

                ParkingHistory history = new ParkingHistory(
                        vehicleNumber,
                        slot.getSlotId(),
                        LocalDateTime.now()
                );

                historyRepository.save(history);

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

                List<ParkingHistory> histories =
                        historyRepository.findByVehicleNumber(vehicleNumber);

                for (ParkingHistory history : histories) {
                    if (history.getExitTime() == null) {
                        history.setExitTime(LocalDateTime.now());
                        historyRepository.save(history);
                        break;
                    }
                }

                return "Vehicle " + vehicleNumber +
                        " released successfully from slot " + slot.getSlotId();
            }
        }

        return "Vehicle not found in parking.";
    }
    public List<ParkingHistory> getAllHistory(){
        return historyRepository.findAll();
    }
    public List<ParkingHistory> getHistoryByVehicleNumber(String vehicleNumber){
        return historyRepository.findByVehicleNumber(vehicleNumber);
    }
}
