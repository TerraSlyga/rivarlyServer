package com.example.rivarly.controller;

import com.example.rivarly.model.team.Team;
import com.example.rivarly.service.event.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    public ResponseEntity<Team> create(@RequestParam String title, @RequestParam UUID captainId) {
        return ResponseEntity.ok(teamService.createTeam(title, captainId));
    }

    @PostMapping("/{teamId}/members")
    public ResponseEntity<Void> addMembers(@PathVariable UUID teamId, @RequestBody List<UUID> userIds) {
        teamService.addMember(teamId, userIds);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{teamId}/captain")
    public ResponseEntity<Void> changeCaptain(@PathVariable UUID teamId, @RequestParam UUID newCaptainId) {
        teamService.changeCaptain(teamId, newCaptainId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{teamId}/members/{userId}")
    public ResponseEntity<Void> removeMember(@PathVariable UUID teamId, @PathVariable UUID userId) {
        teamService.removeMember(teamId, userId);
        return ResponseEntity.ok().build();

    }

    @GetMapping("/{teamId}")
    public ResponseEntity<Team> getTeamById(@PathVariable UUID teamId) {
        Team team = teamService.getTeamById(teamId);
        if(team == null){
            return ResponseEntity.notFound().build();
        }
        else{
        return ResponseEntity.ok(team);
        }
    }

    @PatchMapping("/{teamId}/icon")
    public ResponseEntity<Void> changeTeamIcon(@PathVariable UUID teamId, @RequestParam String iconPath) {
        teamService.changeTeamIcon(teamId, iconPath);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/team/{userID}")
    public ResponseEntity<Page<Team>> getAllTeamsByUserId(@PathVariable UUID userID, @RequestParam(defaultValue = "0") Integer pageNumber) {
        return ResponseEntity.ok(teamService.getTeamsPageByUserID(userID, pageNumber));
    }


}