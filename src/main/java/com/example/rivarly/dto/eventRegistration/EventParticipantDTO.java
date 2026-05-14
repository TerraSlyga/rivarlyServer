package com.example.rivarly.dto.eventRegistration;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventParticipantDTO {

    private String entityId;
    private String eventId;
    private String type;
}
