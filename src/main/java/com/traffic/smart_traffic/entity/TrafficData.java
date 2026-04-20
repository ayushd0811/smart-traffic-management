package com.traffic.smart_traffic.entity;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name = "traffic_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrafficData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String laneId;
    @Column(nullable = false)
    private Integer vehicleCount;
    @Column(nullable = false)
    private Boolean emergencyFlag = false;
    @Column(nullable = false)
    private Double calculatedGreenTime;
    @Column(nullable = false)
    private LocalDateTime recordedAt = LocalDateTime.now();
}
