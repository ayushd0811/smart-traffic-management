package com.traffic.smart_traffic.dto;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class TrafficResponseDTO {
    private Long id;
    private String laneId;
    private Integer vehicleCount;
    private Boolean emergencyFlag;
    private Double greenTime;
    private LocalDateTime recordedAt;
}
