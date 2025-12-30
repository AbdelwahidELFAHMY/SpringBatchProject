package com.example.batch_project.items;

import com.example.batch_project.dto.JsonSpectatorDTO;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class SpectatorValidator {

    private static final Pattern SPECTATOR_ID_PATTERN = Pattern.compile("^SPX\\d+$");
    private static final Pattern MATCH_ID_PATTERN = Pattern.compile("^MCH\\d+$");
    private static final Pattern TICKET_NUMBER_PATTERN = Pattern.compile("^TK-\\d+-[A-Z]+$");

    private static final int MIN_AGE = 5;
    private static final int MAX_AGE = 120;

    public void validate(JsonSpectatorDTO item) {
        if (item == null)
            throw new IllegalArgumentException("Item is null");

        if (!SPECTATOR_ID_PATTERN.matcher(item.getSpectatorId()).matches())
            throw new IllegalArgumentException("Invalid spectatorId");

        if (!MATCH_ID_PATTERN.matcher(item.getMatchId()).matches())
            throw new IllegalArgumentException("Invalid matchId");

        if (item.getGate() == null || item.getGate().isBlank())
            throw new IllegalArgumentException("Gate is required");

        if (!TICKET_NUMBER_PATTERN.matcher(item.getTicketNumber()).matches())
            throw new IllegalArgumentException("Invalid ticket number");

        if (item.getAge() == null || item.getAge() < MIN_AGE || item.getAge() > MAX_AGE)
            throw new IllegalArgumentException("Invalid age");

        if (item.getSeatLocation() == null)
            throw new IllegalArgumentException("Seat location missing");
    }
}
