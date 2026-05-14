package com.example.rivarly.repository.event;

import com.example.rivarly.model.team.Team;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface TeamRepository extends JpaRepository<Team, UUID> {

    Optional<Team> findByTitle(String title);

    Page<Team> findAllByMembers_Id(UUID userId, Pageable pageable);
}
