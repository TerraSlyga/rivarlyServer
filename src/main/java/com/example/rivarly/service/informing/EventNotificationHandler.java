package com.example.rivarly.service.informing;

import com.example.rivarly.dto.informing.EventNotificationMessage;
import com.example.rivarly.repository.user.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
@RequiredArgsConstructor
public class EventNotificationHandler {

    private final EmailService emailService;
    private final ProfileRepository profileRepository;

    @EventListener
    public void handle(EventNotificationMessage message) {
        List<String> emails = profileRepository.findParticipantEmailsByEventId(message.getEventId());

        String subject = switch (message.getType()) {
            case EVENT_STARTED -> "Tournament has started: " + message.getTitle();
            case STATE_CHANGED -> "New state in " + message.getTitle();
            default -> "Update: " + message.getTitle();
        };

        emails.forEach(email -> {
            emailService.sendHtmlNotification(email, subject, message.getDetail());
        });
    }
}