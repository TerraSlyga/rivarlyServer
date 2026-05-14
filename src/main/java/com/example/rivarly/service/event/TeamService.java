package com.example.rivarly.service.event;

import com.example.rivarly.model.team.Team;
import com.example.rivarly.model.team.TeamProfile;
import com.example.rivarly.model.user.Users;
import com.example.rivarly.repository.event.TeamRepository;
import com.example.rivarly.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.InvalidParameterException;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final UsersRepository usersRepository;

    @Transactional
    public Team createTeam(String title, UUID captainId) {
        Users captain = usersRepository.findById(captainId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Team team = new Team();
        team.setTitle(title);
        team.setCaptain(captain);
        team.setMembers(new HashSet<>());
        team.getMembers().add(captain);

        return teamRepository.save(team);
    }

    @Transactional
    @PreAuthorize("@teamSecurity.isCaptain(#teamId, authentication.principal.id)")
    public void addMember(UUID teamId, List<UUID> userIds) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        List<Users> users = usersRepository.findAllById(userIds);
        if (users.size() != userIds.size()) {
            throw new InvalidParameterException("One or more users not found");
        }

        team.getMembers().addAll(users);
        teamRepository.save(team);
    }

    @Transactional
    @PreAuthorize("@teamSecurity.isCaptain(#teamId, authentication.principal.id)")
    public void changeCaptain(UUID teamId, UUID newCaptainId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        Users newCaptain = usersRepository.findById(newCaptainId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        team.setCaptain(newCaptain);

        team.getMembers().add(newCaptain);

        teamRepository.save(team);
    }

    @Transactional
    @PreAuthorize("@teamSecurity.isCaptain(#teamId, authentication.principal.id)")
    public void removeMember(UUID teamId, UUID userId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        team.getMembers().remove(user);
        teamRepository.save(team);
    }


    @Transactional
    @PreAuthorize("@teamSecurity.isCaptain(#teamId, authentication.principal.id)")
    public void changeTeamIcon(UUID teamId, String iconName) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        TeamProfile profile = team.getProfile();

        if (profile == null) {
            profile = new TeamProfile();
            team.setProfile(profile);
        }

        profile.setIconName(iconName);
    }

    public @Nullable Team getTeamById(UUID teamId) {
        return teamRepository.findById(teamId).orElse(null);
    }

    public Page<Team> getTeamsPageByUserID(UUID userId, Integer pageNumber){
        Pageable paging = PageRequest.of(pageNumber, 10);
        return teamRepository.findAllByMembers_Id(userId, paging);
    }
}
