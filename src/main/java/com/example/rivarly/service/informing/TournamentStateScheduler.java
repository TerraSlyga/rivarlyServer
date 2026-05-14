package com.example.rivarly.service.informing;

import com.example.rivarly.dto.informing.EventNotificationMessage;
import com.example.rivarly.dto.informing.NotificationType;
import com.example.rivarly.model.event.Event;
import com.example.rivarly.model.event.EventState;
import com.example.rivarly.repository.event.EventStateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Component
@RequiredArgsConstructor
public class TournamentStateScheduler {

    private final EventStateRepository stateRepository;
    private final ApplicationEventPublisher publisher;

    @Scheduled(fixedRate = 600000)
    @Transactional
    public void checkUpcomingStates() {
        LocalDateTime threshold = LocalDateTime.now().plusMinutes(15);
        List<EventState> upcomingStates = stateRepository.findUpcomingStates(threshold);

        for (EventState state : upcomingStates) {
            Event event = state.getEvent();


            publisher.publishEvent(new EventNotificationMessage(
                    event.getId(),
                    "State '" + state.getTitle() + "' will start soon!",
                    "Tournament '" + event.getTitle() + "' changes its state in 15 minutes.",
                    NotificationType.STATE_CHANGED
            ));

            state.setNotificationSent(true);
            stateRepository.save(state);
        }
    }
}