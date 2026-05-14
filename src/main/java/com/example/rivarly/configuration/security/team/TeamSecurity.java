package com.example.rivarly.configuration.security.team;

import com.example.rivarly.repository.event.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("teamSecurity")
@RequiredArgsConstructor
public class TeamSecurity {
    private final TeamRepository teamRepository;

    public boolean isCaptain(UUID teamId, UUID userId) {
        return teamRepository.findById(teamId)
                .map(team -> team.getCaptain().getId().equals(userId))
                .orElse(false);
    }
}
