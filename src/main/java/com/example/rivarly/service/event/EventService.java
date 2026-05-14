package com.example.rivarly.service.event;

import com.example.rivarly.dto.event.EventBasicInformation;
import com.example.rivarly.dto.event.EventStateDTO;

import com.example.rivarly.dto.event.EventTagsDTO;

import com.example.rivarly.dto.informing.EventNotificationMessage;
import com.example.rivarly.dto.informing.NotificationType;
import com.example.rivarly.model.event.Event;

import com.example.rivarly.mapper.EventMapper;
import com.example.rivarly.mapper.EventStateMapper;
import com.example.rivarly.mapper.EventTagMapper;

import com.example.rivarly.model.event.EventStateList;
import com.example.rivarly.model.event.EventTags;
import com.example.rivarly.model.user.Profile;
import com.example.rivarly.repository.event.EventRepository;
import com.example.rivarly.repository.event.EventStateRepository;
import com.example.rivarly.repository.event.EventTagsRepository;
import com.example.rivarly.repository.user.ProfileRepository;
import com.example.rivarly.repository.user.UsersRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    private final EventTagsRepository eventTagsRepository;
    private final EventTagMapper eventTagMapper;

    private final EventStateRepository eventStateRepository;
    private final EventStateMapper eventStateListMapper;

    private final UsersRepository usersRepository;

    private final ProfileRepository profileRepository;

    private final ApplicationEventPublisher publisher;

    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public Page<EventBasicInformation> getPageableBasicEventInfo(Integer pageNumber){
        Pageable paging = PageRequest.of(pageNumber, 10);

        Page<Event> eventsPage = eventRepository.findAllPlannedSortedByStartTime(paging);
        return eventsPage.map(eventMapper::toEventBasicInformation);
    }

    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public List<EventTagsDTO> getAllTags(){
        return eventTagsRepository.findAll().stream().map(eventTagMapper::toDto).toList();
    }

    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public List<EventStateList> getAllStates(){
        return List.of(EventStateList.values());
    }

    @PreAuthorize("hasAuthority('CREATE_TOURNAMENT')")
    @Transactional
    public EventBasicInformation addEvent(@Valid EventBasicInformation eventBasicInformation){

        if (eventRepository.existsByTitle(eventBasicInformation.getTitle())) {
            throw new IllegalArgumentException("Event with this title already exists!");
        }

        Event event = eventMapper.toEvent(eventBasicInformation);

        Profile organizer = profileRepository.findById(eventBasicInformation.getOrganizer().getId())
                .orElseThrow(() -> new EntityNotFoundException("Organizer not found"));
        event.setOrganizer(organizer);

        Set<EventTags> managedTags = eventBasicInformation.getTags().stream()
                .map(tag -> eventTagsRepository.findByTitle(tag.getTitle())
                        .orElseGet(() -> eventTagsRepository.save(tag)))
                .collect(Collectors.toSet());
        event.setTags(managedTags);

        if (event.getStates() != null) {
            event.getStates().forEach(s -> s.setEvent(event));
        }

        Event savedEvent = eventRepository.save(event);

        return eventMapper.toEventBasicInformation(savedEvent);
    }

    @Transactional
    public void updateEvent(UUID id, Event updatedData) {
        Event existingEvent = eventRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Event not found"));

        if (!existingEvent.getStates().equals(updatedData.getStates())) {
            publisher.publishEvent(new EventNotificationMessage(
                    id, existingEvent.getTitle(), "Статус турніру змінено", NotificationType.STATE_CHANGED
            ));
        }

        if (!existingEvent.getTitle().equals(updatedData.getTitle())) {
            publisher.publishEvent(new EventNotificationMessage(
                    id, updatedData.getTitle(), "Назву турніру змінено", NotificationType.GENERAL_UPDATE
            ));
        }

        existingEvent.setTitle(updatedData.getTitle());
        existingEvent.setDescription(updatedData.getDescription());

        eventRepository.save(existingEvent);
    }

    @PreAuthorize("hasAuthority('VIEW_TOURNAMENT')")
    public Event getEventById(UUID id){
        return eventRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Event not found"));
    }


}