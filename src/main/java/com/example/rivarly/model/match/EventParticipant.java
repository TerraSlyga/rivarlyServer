package com.example.rivarly.model.match;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"eventId", "entityId"}))
@Getter
@Setter
public class EventParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID eventId;

    private UUID entityId;

    @Enumerated(EnumType.STRING)
    private ParticipantType type;
}