package com.example.rivarly.mapper.eventRegistration;

import com.example.rivarly.dto.eventRegistration.EventParticipantDTO;
import com.example.rivarly.model.match.EventParticipant;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventParticipantMapper {

    EventParticipantDTO toDto(EventParticipant eventParticipant);

    EventParticipant toModel(EventParticipantDTO dto);


}
