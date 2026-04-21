package com.traffic.smart_traffic.controller;

import com.traffic.smart_traffic.dto.TrafficRequestDTO;
import com.traffic.smart_traffic.dto.TrafficResponseDTO;
import com.traffic.smart_traffic.entity.SignalHistory;
import com.traffic.smart_traffic.service.TrafficService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/traffic")
@RequiredArgsConstructor
public class TrafficController {
    private final TrafficService trafficService;

    // ───  ADD TRAFFIC DATA ---

    // POST http://localhost:8080/api/v1/traffic
    @PostMapping
    public ResponseEntity<TrafficResponseDTO> addTraffic(
            @Valid @RequestBody TrafficRequestDTO dto) {

        TrafficResponseDTO response =
                trafficService.addTrafficData(dto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // GET ALL TRAFFIC DATA
    // GET http://localhost:8080/api/v1/traffic
    @GetMapping
    public ResponseEntity<List<TrafficResponseDTO>> getAll() {
        return ResponseEntity.ok(
                trafficService.getAllTrafficData());
    }

    // -- GET BY ID
    // GET http://localhost:8080/api/v1/traffic/1
    @GetMapping("/{id}")
    public ResponseEntity<TrafficResponseDTO> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                trafficService.getById(id));
    }

    // -- GET BY LANE -
    // GET http://localhost:8080/api/v1/traffic/lane/LANE_A
    @GetMapping("/lane/{laneId}")
    public ResponseEntity<List<TrafficResponseDTO>> getByLane(
            @PathVariable String laneId) {
        return ResponseEntity.ok(
                trafficService.getByLane(laneId));
    }

    // - GET SIGNAL HISTORY ───
    // GET http://localhost:8080/api/v1/traffic/history
    @GetMapping("/history")
    public ResponseEntity<List<SignalHistory>> getHistory() {
        return ResponseEntity.ok(
                trafficService.getSignalHistory());
    }

    // - GET ANALYTICS ──
    // GET http://localhost:8080/api/v1/traffic/analytics
    @GetMapping("/analytics")
    public ResponseEntity<Map<String, Object>> getAnalytics() {
        return ResponseEntity.ok(
                trafficService.getAnalytics());
    }
}
