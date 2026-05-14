package com.example.rivarly.model.event;

import com.example.rivarly.model.match.BracketGenerationMode;
import com.example.rivarly.model.match.ParticipantType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class EventSettings {

    @Enumerated(EnumType.STRING)
    private BracketGenerationMode bracketGenerationMode = BracketGenerationMode.MANUAL;

    @Enumerated(EnumType.STRING)
    private ParticipantType type = ParticipantType.PLAYER;
}
