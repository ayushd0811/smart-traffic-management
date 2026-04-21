package com.traffic.smart_traffic.service;

import com.traffic.smart_traffic.dto.TrafficRequestDTO;
import com.traffic.smart_traffic.dto.TrafficResponseDTO;
import com.traffic.smart_traffic.entity.SignalHistory;
import com.traffic.smart_traffic.entity.TrafficData;
import com.traffic.smart_traffic.exception.ResourceNotFoundException;
import com.traffic.smart_traffic.repository.SignalHistoryRepository;
import com.traffic.smart_traffic.repository.TrafficDataRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TrafficService {
    private final TrafficDataRepository trafficRepo;
    private final SignalHistoryRepository signalRepo;

    // Signal timing constants
    private static final double BASE_TIME = 10.0;
    private static final double PER_VEHICLE = 0.5;
    private static final double MAX_TIME = 60.0;
    private static final double EMERGENCY_TIME = 90.0;

    // --- ADD TRAFFIC DATA ---
    public TrafficResponseDTO addTrafficData(TrafficRequestDTO dto) {

        // Step 1: Calculate green time
        double greenTime = calculateGreenTime(
                dto.getVehicleCount(),
                dto.getEmergencyFlag()
        );

        // Step 2: Build and save TrafficData entity
        TrafficData data = new TrafficData();
        data.setLaneId(dto.getLaneId());
        data.setVehicleCount(dto.getVehicleCount());
        data.setEmergencyFlag(dto.getEmergencyFlag());
        data.setCalculatedGreenTime(greenTime);
        data.setRecordedAt(LocalDateTime.now());
        TrafficData saved = trafficRepo.save(data);

        // Step 3: Save to signal history
        SignalHistory history = new SignalHistory();
        history.setLaneId(dto.getLaneId());
        history.setGreenTime(greenTime);
        history.setPriority(dto.getEmergencyFlag()
                ? "EMERGENCY" : "NORMAL");
        history.setActivatedAt(LocalDateTime.now());
        signalRepo.save(history);

        // Step 4: Log the decision
        log.info("Lane: {} | Vehicles: {} | Emergency: {} | GreenTime: {}s",
                dto.getLaneId(),
                dto.getVehicleCount(),
                dto.getEmergencyFlag(),
                greenTime);

        // Step 5: Return response
        return mapToResponse(saved);
    }

    // --- SIGNAL TIMING ALGORITHM --
    private double calculateGreenTime(int vehicleCount,
                                      boolean emergency) {
        if (emergency) {
            log.warn("EMERGENCY OVERRIDE! Green time set to {}s",
                    EMERGENCY_TIME);
            return EMERGENCY_TIME;
        }
        double time = BASE_TIME + (vehicleCount * PER_VEHICLE);
        return Math.min(time, MAX_TIME);
    }

    // --- GET ALL TRAFFIC DATA ---
    public List<TrafficResponseDTO> getAllTrafficData() {
        return trafficRepo.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // --- GET BY ID ---
    public TrafficResponseDTO getById(Long id) {
        TrafficData data = trafficRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Traffic data not found with id: " + id));
        return mapToResponse(data);
    }

    // --- GET BY LANE ---
    public List<TrafficResponseDTO> getByLane(String laneId) {
        List<TrafficData> laneData =
                trafficRepo.findByLaneId(laneId);
        if (laneData.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No data found for lane: " + laneId);
        }
        return laneData.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // -- GET SIGNAL HISTORY --
    public List<SignalHistory> getSignalHistory() {
        return signalRepo.findTop10ByOrderByActivatedAtDesc();
    }

    // -- ANALYTICS ---
    public Map<String, Object> getAnalytics() {
        List<TrafficData> all = trafficRepo.findAll();

        double avgVehicles = all.stream()
                .mapToInt(TrafficData::getVehicleCount)
                .average()
                .orElse(0);

        long emergencyCount = all.stream()
                .filter(TrafficData::getEmergencyFlag)
                .count();

        long totalRecords = trafficRepo.count();

        List<TrafficData> highDensity =
                trafficRepo.findHighDensityLanes(50);

        return Map.of(
                "totalRecords", totalRecords,
                "averageVehicleCount", Math.round(avgVehicles),
                "emergencyCount", emergencyCount,
                "highDensityLaneCount", highDensity.size()
        );
    }

    // -- MAPPER ---
    private TrafficResponseDTO mapToResponse(TrafficData data) {
        TrafficResponseDTO response = new TrafficResponseDTO();
        response.setId(data.getId());
        response.setLaneId(data.getLaneId());
        response.setVehicleCount(data.getVehicleCount());
        response.setEmergencyFlag(data.getEmergencyFlag());
        response.setGreenTime(data.getCalculatedGreenTime());
        response.setRecordedAt(data.getRecordedAt());
        return response;
    }
}
