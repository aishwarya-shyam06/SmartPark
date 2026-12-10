
package com.smartpark.service;

import com.smartpark.model.ParkingSlot;
import com.smartpark.model.ParkingHistory;
import com.smartpark.repository.ParkingSlotRepository;
import com.smartpark.repository.ParkingHistoryRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.Duration;
import java.util.List;
import java.util.Locale;

@Service
public class ParkingService implements CommandLineRunner {

    private final ParkingSlotRepository repository;
    private final ParkingHistoryRepository historyRepository;

    public ParkingService(
            ParkingSlotRepository repository,
            ParkingHistoryRepository historyRepository) {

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

    // Get all parking slots
    public List<ParkingSlot> getAllSlots() {
        return repository.findAll();
    }

    // Get available slots
    public long getAvailableSlots() {
        return repository.findAll()
                .stream()
                .filter(slot -> !slot.isOccupied())
                .count();
    }

    // Get occupied slots
    public long getOccupiedSlots() {
        return repository.findAll()
                .stream()
                .filter(ParkingSlot::isOccupied)
                .count();
    }

    // Get total slots
    public long getTotalSlots() {
        return repository.count();
    }

    // Validate and normalize vehicle number
    private String normalizeVehicleNumber(String vehicleNumber) {

        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            return null;
        }

        return vehicleNumber.trim().toUpperCase(Locale.ROOT);
    }

    private boolean isValidVehicleNumber(String vehicleNumber) {
        return vehicleNumber != null &&
                vehicleNumber.matches(
                        "^[A-Z]{2}[0-9]{2}[A-Z]{1,2}[0-9]{4}$"
                );
    }

    // Park a vehicle
    @Transactional
    public String parkVehicle(String vehicleNumber) {

        vehicleNumber = normalizeVehicleNumber(vehicleNumber);

        if (vehicleNumber == null) {
            return "Vehicle number cannot be empty.";
        }

        if (!isValidVehicleNumber(vehicleNumber)) {
            return "Invalid vehicle number format.";
        }

        List<ParkingSlot> parkingSlots = repository.findAll();

        // Check duplicate vehicle
        for (ParkingSlot slot : parkingSlots) {

            if (slot.isOccupied() &&
                    vehicleNumber.equalsIgnoreCase(slot.getVehicleNumber())) {

                return "This vehicle is already parked.";
            }
        }

        // Find available slot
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

    // Release a vehicle
    @Transactional
    public String releaseVehicle(String vehicleNumber) {

        vehicleNumber = normalizeVehicleNumber(vehicleNumber);

        if (vehicleNumber == null) {
            return "Vehicle number cannot be empty.";
        }

        if (!isValidVehicleNumber(vehicleNumber)) {
            return "Invalid vehicle number format.";
        }

        List<ParkingSlot> parkingSlots = repository.findAll();

        for (ParkingSlot slot : parkingSlots) {

            if (slot.isOccupied() &&
                    vehicleNumber.equalsIgnoreCase(slot.getVehicleNumber())) {

                List<ParkingHistory> histories =
                        historyRepository.findByVehicleNumber(vehicleNumber);

                ParkingHistory activeHistory = null;

                for (ParkingHistory history : histories) {
                    if (history.getExitTime() == null) {
                        activeHistory = history;
                        break;
                    }
                }

                if (activeHistory == null) {
                    return "Parking history not found for this vehicle.";
                }

                LocalDateTime exitTime = LocalDateTime.now();

                activeHistory.setExitTime(exitTime);

                Duration duration = Duration.between(
                        activeHistory.getEntryTime(),
                        exitTime
                );

                long totalSeconds = duration.getSeconds();

                long hours = totalSeconds / 3600;
                long minutes = (totalSeconds % 3600) / 60;
                long seconds = totalSeconds % 60;

                StringBuilder parkingDuration = new StringBuilder();

                if (hours > 0) {
                    parkingDuration.append(hours).append(" hour(s) ");
                }

                if (minutes > 0) {
                    parkingDuration.append(minutes).append(" minute(s) ");
                }

                if (seconds > 0 || totalSeconds == 0) {
                    parkingDuration.append(seconds).append(" second(s)");
                }

                // Charge ₹20 per hour.
                // Any partial hour is rounded up.
                long hoursParked = Math.max(
                        1,
                        (totalSeconds + 3599) / 3600
                );

                double parkingFee = hoursParked * 20.0;

                activeHistory.setParkingFee(parkingFee);

                historyRepository.save(activeHistory);

                slot.setOccupied(false);
                slot.setVehicleNumber(null);

                repository.save(slot);

                return "Vehicle " + vehicleNumber +
                        " released successfully from slot " + slot.getSlotId() +
                        ". Parking duration: " + parkingDuration.toString().trim() +
                        ". Parking fee: Rs. " + parkingFee;
            }
        }

        return "Vehicle not found in parking.";
    }

    // Get all parking history
    public List<ParkingHistory> getAllHistory() {
        return historyRepository.findAll();
    }

    // Get history by vehicle number
    public List<ParkingHistory> getHistoryByVehicleNumber(String vehicleNumber) {

        vehicleNumber = normalizeVehicleNumber(vehicleNumber);

        if (!isValidVehicleNumber(vehicleNumber)) {
            return List.of();
        }

        return historyRepository.findByVehicleNumber(vehicleNumber);
    }
}
