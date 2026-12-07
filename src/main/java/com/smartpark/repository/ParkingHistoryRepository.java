package com.smartpark.repository;

import com.smartpark.model.ParkingHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParkingHistoryRepository extends JpaRepository<ParkingHistory,Long> {

    List<ParkingHistory> findByVehicleNumber(String vehicleNumber);
}
