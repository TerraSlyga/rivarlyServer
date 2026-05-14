package com.example.rivarly.controller;

import com.example.rivarly.dto.eventRegistration.EventParticipantDTO;
import com.example.rivarly.mapper.eventRegistration.EventParticipantMapper;
import com.example.rivarly.service.event.EventRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/event")
@RequiredArgsConstructor
public class EventRegistrationController {

    private final EventRegistrationService eventRegistrationService;
    private final EventParticipantMapper eventParticipantMapper;

    @PostMapping("/register")
    public ResponseEntity<EventParticipantDTO> registerParticipant(@RequestBody EventParticipantDTO participant) {
        return ResponseEntity.ok(
                eventParticipantMapper.toDto(
                        eventRegistrationService.register(participant)));
    }
}
