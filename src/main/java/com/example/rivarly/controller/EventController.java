package com.example.rivarly.controller;

import com.example.rivarly.dto.event.EventBasicInformation;
import com.example.rivarly.dto.event.EventStateDTO;

import com.example.rivarly.dto.event.EventTagsDTO;
import com.example.rivarly.mapper.EventMapper;
import com.example.rivarly.model.event.EventStateList;
import com.example.rivarly.service.event.EventService;
import com.example.rivarly.service.match.BracketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/event")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;
    private final BracketService bracketService;

    private final EventMapper eventMapper;

    @GetMapping("/tags")
    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public ResponseEntity<List<EventTagsDTO>> getAllTags() {
        return ResponseEntity.ok(eventService.getAllTags());
    }

    @GetMapping("/states")
    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public ResponseEntity<List<EventStateList>> getAllStates() {
        return ResponseEntity.ok(eventService.getAllStates());
    }

    @GetMapping("/pageableBasicEventInfo")
    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public ResponseEntity<Page<EventBasicInformation>> getPageableBasicEventInfo(@RequestParam(defaultValue = "0") Integer pageNumber) {
        return ResponseEntity.ok(eventService.getPageableBasicEventInfo(pageNumber));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public ResponseEntity<EventBasicInformation> getEventById(@PathVariable UUID id) {
        return ResponseEntity.ok(eventMapper.toEventBasicInformation(eventService.getEventById(id)));
    }



    @PostMapping("/add")
    @PreAuthorize("hasAuthority('CREATE_TOURNAMENT')")
    public ResponseEntity<EventBasicInformation> addEvent(@RequestBody EventBasicInformation eventBasicInformation) {
        return ResponseEntity.ok(eventService.addEvent(eventBasicInformation));
    }

    @PostMapping("/bracket/generate")
    public ResponseEntity<String> generateBracket(@RequestBody UUID eventId) {
        try {
            bracketService.generateSingleEliminationBracket(eventId);
            return ResponseEntity.ok("Tournament bracket generated successfully.");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
