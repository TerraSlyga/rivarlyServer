package com.example.rivarly.repository.user;

import com.example.rivarly.model.user.Profile;
import com.example.rivarly.model.user.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {
    Optional<Profile> findByUser(Users user);

    boolean existsByUserNickname(String nickname);

    @Query("SELECT p.email FROM Profile p WHERE p.id IN (SELECT ep.entityId FROM EventParticipant ep WHERE ep.eventId = :eventId)")
    List<String> findParticipantEmailsByEventId(UUID eventId);

}
