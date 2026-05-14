package com.example.rivarly.repository.event;

import com.example.rivarly.model.event.EventState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface EventStateRepository extends JpaRepository<EventState, Long> {
    @Query("SELECT s FROM EventState s JOIN FETCH s.event WHERE s.startTime <= :time and s.notificationSent = false")
    List<EventState> findUpcomingStates(@Param("time") LocalDateTime time);
}