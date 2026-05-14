package com.example.rivarly.controller;

import com.example.rivarly.dto.informing.EventNotificationMessage;
import com.example.rivarly.dto.informing.ManualNotificationRequest;
import com.example.rivarly.dto.informing.NotificationType;
import com.example.rivarly.model.event.Event;
import com.example.rivarly.repository.event.EventRepository;
import com.example.rivarly.repository.user.ProfileRepository;
import com.example.rivarly.service.informing.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
public class NotificationController {

    private final EventRepository eventRepository;
    private final ApplicationEventPublisher publisher;

    @PostMapping("/event/{eventId}")
    public ResponseEntity<String> notifyAllParticipants(
            @PathVariable UUID eventId,
            @RequestBody ManualNotificationRequest request) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Tournament not found!"));

        // Публікуємо подію, яку ваш Handler вже вміє обробляти
        publisher.publishEvent(new EventNotificationMessage(
                event.getId(),
                request.getSubject(),
                request.getMessage(),
                NotificationType.MANUAL_ANNOUNCEMENT
        ));

        return ResponseEntity.ok("Sending emails for tournament: " + event.getTitle());
    }

}
