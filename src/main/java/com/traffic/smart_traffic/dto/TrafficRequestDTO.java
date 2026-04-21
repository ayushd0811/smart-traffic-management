package com.traffic.smart_traffic.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Data
public class TrafficRequestDTO {
    @NotBlank(message = "Lane ID cannot be blank")
    private String laneId;

    @NotNull(message = "Vehicle count cannot be null")
    @Min(value = 0, message = "Vehicle count cannot be negative")
    private Integer vehicleCount;

    private Boolean emergencyFlag = false;
}
