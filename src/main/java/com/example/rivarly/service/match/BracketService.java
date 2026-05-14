package com.example.rivarly.service.match;

import com.example.rivarly.model.match.EventParticipant;
import com.example.rivarly.model.match.Match;
import com.example.rivarly.repository.event.EventRepository;
import com.example.rivarly.repository.match.EventParticipantRepository;
import com.example.rivarly.repository.match.MatchRepository;
import com.example.rivarly.model.event.EventStateList;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BracketService {

    private final MatchRepository matchRepository;
    private final EventParticipantRepository participantRepository;
    private final EventRepository eventRepository;

    @Lazy
    private BracketService self;

    @Transactional
    public void generateSingleEliminationBracket(UUID eventId) {

        if (matchRepository.existsByEventId(eventId)) {
            throw new IllegalStateException("Tournament bracket already exists for this event.");
        }

        if (eventRepository.hasStateStarted(eventId, EventStateList.REGISTRATION_CLOSED.name())) {
            throw new IllegalStateException("Event registration is still open. Bracket generation is not allowed.");
        }

        List<EventParticipant> participants = participantRepository.findByEventId(eventId);
        if (participants.size() < 2) {
            throw new IllegalArgumentException("Minimum number of participants for single elimination bracket is 2.");
        }


        Collections.shuffle(participants);

        int bracketSize = Integer.highestOneBit(participants.size() - 1) << 1;
        int totalRounds = (int) (Math.log(bracketSize) / Math.log(2));

        List<Match> nextRoundMatches = new ArrayList<>();

        for (int round = totalRounds; round >= 1; round--) {
            int matchesInCurrentRound = bracketSize / (int) Math.pow(2, round);
            List<Match> currentRoundMatches = new ArrayList<>();

            for (int i = 0; i < matchesInCurrentRound; i++) {
                Match match = new Match();
                match.setEventId(eventId);
                match.setRoundNumber(round);

                if (round < totalRounds) {
                    Match nextMatch = nextRoundMatches.get(i / 2);
                    match.setNextMatchId(nextMatch.getId());
                }

                match = matchRepository.save(match);
                currentRoundMatches.add(match);
            }
            nextRoundMatches = currentRoundMatches;
        }

        List<Match> firstRoundMatches = nextRoundMatches;
        int pIndex = 0;

        for (Match match : firstRoundMatches) {
            if (pIndex < participants.size()) {
                match.setParticipant1(participants.get(pIndex++));
            }
            if (pIndex < participants.size()) {
                match.setParticipant2(participants.get(pIndex++));
            }

            if (match.getParticipant2() == null && match.getParticipant1() != null) {
                match.setWinner(match.getParticipant1());
                advanceWinnerToNextMatch(match);
            }

            matchRepository.save(match);
        }
    }

    private void advanceWinnerToNextMatch(Match currentMatch) {
        if (currentMatch.getNextMatchId() == null || currentMatch.getWinner() == null) {
            return;
        }

        Match nextMatch = matchRepository.findById(currentMatch.getNextMatchId())
                .orElseThrow(() -> new IllegalStateException("Next match not found for match: " + currentMatch.getId() + ""));

        if (nextMatch.getParticipant1() == null) {
            nextMatch.setParticipant1(currentMatch.getWinner());
        } else {
            nextMatch.setParticipant2(currentMatch.getWinner());
        }

        matchRepository.save(nextMatch);
    }

    @Async("tournamentTaskExecutor")
    public void generateSingleEliminationBracketAsync(UUID eventId) {
        self.generateSingleEliminationBracket(eventId);
    }
}