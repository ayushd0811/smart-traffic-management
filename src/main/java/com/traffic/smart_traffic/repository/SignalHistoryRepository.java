package com.traffic.smart_traffic.repository;

import com.traffic.smart_traffic.entity.SignalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SignalHistoryRepository extends JpaRepository<SignalHistory, Long> {

    List<SignalHistory> findByLaneId(String laneId);
    List<SignalHistory> findByPriority(String priority);
    List<SignalHistory> findTop10ByOrderByActivatedAtDesc();
    List<SignalHistory> findByActivatedAtBetween(
            LocalDateTime start,
            LocalDateTime end);
    @Query("SELECT AVG(s.greenTime) FROM SignalHistory s " +
            "WHERE s.laneId = :laneId")
    Double findAverageGreenTimeByLane(String laneId);

    @Query("SELECT COUNT(s) FROM SignalHistory s " +
            "WHERE s.priority = 'EMERGENCY' " +
            "AND s.activatedAt >= :today")
    Long countEmergenciesToday(LocalDateTime today);

}
