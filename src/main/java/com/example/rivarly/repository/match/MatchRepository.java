package com.example.rivarly.repository.match;

import com.example.rivarly.model.match.Match;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MatchRepository extends JpaRepository<Match, UUID> {
    boolean existsByEventId(UUID eventId);
}
