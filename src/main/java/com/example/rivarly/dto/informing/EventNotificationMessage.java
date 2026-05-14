package com.example.rivarly.dto.informing;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class EventNotificationMessage {
    private final UUID eventId;
    private final String title;
    private final String detail;
    private final NotificationType type;
}