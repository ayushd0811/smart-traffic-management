package com.traffic.smart_traffic.entity;

import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Entity
@Table(name = "signal_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SignalHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String laneId;

    @Column(nullable = false)
    private Double greenTime;

    @Column(nullable = false)
    private String priority;

    @Column(nullable = false)
    private LocalDateTime activatedAt = LocalDateTime.now();
}
}
