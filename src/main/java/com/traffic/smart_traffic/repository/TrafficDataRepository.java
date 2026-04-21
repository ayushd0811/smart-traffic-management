package com.traffic.smart_traffic.repository;

import com.traffic.smart_traffic.entity.TrafficData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface TrafficDataRepository extends JpaRepository<TrafficData, Long> {

    List<TrafficData> findByLaneId(String laneId);

    List<TrafficData> findByEmergencyFlagTrue();

    List<TrafficData> findTop4ByOrderByRecordedAtDesc();

    @Query("SELECT t FROM TrafficData t WHERE t.vehicleCount > :count")
    List<TrafficData> findHighDensityLanes(int count);
}
