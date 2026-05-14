package com.example.rivarly.repository.event;

import com.example.rivarly.model.event.Event;
import com.example.rivarly.model.event.EventTags;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {

    Optional<Event> findByTitle(String title);

    boolean existsByTitle(String title);

    Optional<Event> findByTags(EventTags tags);

    List<Event> findByOrganizer(Long organizerId);

    @Query("SELECT ev FROM Event ev " +
            "JOIN ev.states st WHERE st.title = 'REGISTRATION_OPEN'" +
            "GROUP BY ev.id " +
            "ORDER BY MIN(st.startTime) DESC")
    List<Event> findAllPlannedSortedByStartTime();

    @Query(value = "SELECT ev FROM Event ev " +
            "JOIN ev.states st " +
            "WHERE st.title = 'REGISTRATION_OPEN' " +
            "GROUP BY ev.id " +
            "ORDER BY MIN(st.startTime) DESC",
            countQuery = "SELECT COUNT(DISTINCT ev) FROM Event ev " +
                    "JOIN ev.states st " +
                    "WHERE st.title = 'REGISTRATION_OPEN'")
    Page<Event> findAllPlannedSortedByStartTime(Pageable pageable);

    @Query("SELECT COUNT(e) > 0 FROM Event e JOIN e.states s " +
            "WHERE e.id = :eventId " +
            "AND s.title = :stateName " +
            "AND s.startTime <= CURRENT_TIMESTAMP")
    boolean hasStateStarted(@Param("eventId") UUID eventId, @Param("stateName") String stateName);

    @Query("SELECT e FROM Event e JOIN e.states s " +
            "WHERE s.title = :stateName " +
            "AND s.startTime <= :now " +
            "AND e.settings.bracketGenerationMode = 'AUTOMATIC' " +
            "AND NOT EXISTS (SELECT 1 FROM Match m WHERE m.eventId = e.id)")
    List<Event> findEventsForAutomaticBracketGeneration(
            @Param("stateName") String stateName,
            @Param("now") Instant now
    );

}
