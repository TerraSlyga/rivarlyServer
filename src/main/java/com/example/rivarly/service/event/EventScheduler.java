package com.example.rivarly.service.event;

import com.example.rivarly.model.event.Event;
import com.example.rivarly.model.event.EventStateList;
import com.example.rivarly.repository.event.EventRepository;
import com.example.rivarly.service.match.BracketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class EventScheduler {

    private final EventRepository eventRepository;
    private final BracketService bracketService;
    
    @Scheduled(cron = "0 */10 * * * *")
    public void checkAndGenerateBrackets() {
        
        List<Event> pendingEvents = eventRepository.findEventsForAutomaticBracketGeneration(
                EventStateList.REGISTRATION_CLOSED.name(),
                Instant.now()
        );

        for (Event event : pendingEvents) {
            try {
                bracketService.generateSingleEliminationBracketAsync(event.getId());
            } catch (Exception e) {
                log.error("Error in automatic generation for tournament {}: {}", event.getId(), e.getMessage());
            }
        }
    }
}
