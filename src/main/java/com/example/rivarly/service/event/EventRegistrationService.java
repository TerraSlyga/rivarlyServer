package com.example.rivarly.service.event;

import com.example.rivarly.dto.eventRegistration.EventParticipantDTO;
import com.example.rivarly.mapper.eventRegistration.EventParticipantMapper;
import com.example.rivarly.model.event.Event;
import com.example.rivarly.model.match.EventParticipant;
import com.example.rivarly.model.match.ParticipantType;
import com.example.rivarly.repository.event.EventRepository;
import com.example.rivarly.repository.event.TeamRepository;
import com.example.rivarly.repository.match.EventParticipantRepository;
import com.example.rivarly.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class EventRegistrationService {

    private final EventParticipantRepository eventParticipantRepository;
    private final EventParticipantMapper eventParticipantMapper;

    private final EventRepository eventRepository;

    private final TeamRepository teamRepository;
    private final UsersRepository usersRepository;

    public EventParticipant register(EventParticipantDTO participant) {

        EventParticipant eventParticipant = eventParticipantMapper.toModel(participant);

        Optional<Event> checkedEvent = eventRepository.findById(eventParticipant.getEventId());

        if(checkedEvent.isEmpty()){
            throw new IllegalArgumentException("Event, that participant is trying to register, does not exist!");
        }

        ParticipantType participantType = checkedEvent.get().getSettings().getType();

        if(participantType != eventParticipant.getType()){
            throw new IllegalArgumentException("Participant type does not match event type!");
        }

        var repository = switch (participantType) {
            case TEAM -> teamRepository;
            case PLAYER -> usersRepository;
            default -> throw new IllegalStateException("Unexpected participant type: " + participantType);
        };
        if (!repository.existsById(eventParticipant.getEntityId())) {
            throw new IllegalArgumentException(participantType + " with this id does not exist!");
        }

        if(!eventRepository.hasStateStarted(eventParticipant.getEventId(), "REGISTRATION_OPEN")){
            throw new IllegalArgumentException("Event registration is not open!");
        }

        return eventParticipantRepository.save(eventParticipant);
    }

    public boolean unregister(EventParticipantDTO participant) {
        try {
            eventParticipantRepository.delete(eventParticipantMapper.toModel(participant));
            return true;
        }
        catch (Exception e){
            throw new RuntimeException("Error while unregistering participant", e);
        }
    }
}
