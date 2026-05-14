package com.example.rivarly.model.match;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(indexes = {
        @Index(name = "idx_match_event_id", columnList = "eventId")
})
@Getter
@Setter
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID eventId;

    private Integer roundNumber;

    @ManyToOne
    private EventParticipant participant1;

    @ManyToOne
    private EventParticipant participant2;

    @ManyToOne
    private EventParticipant winner;

    private int score1;

    private int score2;

    private UUID nextMatchId;
}