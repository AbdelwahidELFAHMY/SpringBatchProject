package com.example.batch_project.items;

import com.example.batch_project.dto.JsonSpectatorDTO;
import com.example.batch_project.entity.Entry;
import com.example.batch_project.entity.Spectator;
import com.example.batch_project.entity.Statistic;
import com.example.batch_project.enums.SpectatorCategory;
import com.example.batch_project.repository.SpectatorRepository;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@Component
@RequiredArgsConstructor
public class SpectatorProcessor implements ItemProcessor<JsonSpectatorDTO, ProcessedSpectatorData> {

    private final SpectatorRepository spectatorRepository;
    private final SpectatorValidator validator;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    @Override
    public ProcessedSpectatorData process(@NonNull JsonSpectatorDTO item) {

        //  Validation (exception = skip possible)
        validator.validate(item);

        // Spectator
        Spectator spectator = spectatorRepository
                .findBySpectatorId(item.getSpectatorId())
                .orElseGet(() -> createSpectator(item));

        //  Entry
        Entry entry = createEntry(item, spectator);

        // Statistic
        Statistic statistic = updateStatistics(spectator, item);

        //  Résultat
        return new ProcessedSpectatorData(spectator, entry, statistic);
    }


    private Spectator createSpectator(JsonSpectatorDTO item) {
        // Chercher si le spectateur existe déjà
        Spectator newSpectator = new Spectator();
        newSpectator.setSpectatorId(item.getSpectatorId());
        newSpectator.setNationality(item.getNationality());
        newSpectator.setAge(item.getAge());

        return newSpectator;
    }

    private Entry createEntry(JsonSpectatorDTO item, Spectator spectator) {
        Entry entry = new Entry();

        // Informations de base
        entry.setSpectator(spectator);
        entry.setMatchId(item.getMatchId());
        entry.setGate(item.getGate());
        entry.setTicketNumber(item.getTicketNumber());
        entry.setTicketType(item.getTicketType());

        // Convertir la date String → LocalDateTime
        entry.setEntryTime(LocalDateTime.parse(item.getEntryTime(), FORMATTER));

        // Localisation du siège
        if (item.getSeatLocation() != null) {
            entry.setTribune(item.getSeatLocation().getTribune());
            entry.setBloc(item.getSeatLocation().getBloc());
            entry.setRang(item.getSeatLocation().getRang());
            entry.setSiege(item.getSeatLocation().getSiege());
        }

        return entry;
    }

    private Statistic updateStatistics(Spectator spectator, JsonSpectatorDTO item) {

        LocalDateTime entryTime =
                LocalDateTime.parse(item.getEntryTime(), FORMATTER);

        Statistic statistic = spectator.getStatistic();

        if (statistic == null) {
            statistic = new Statistic();
            statistic.setSpectator(spectator);
            statistic.setTotalMatches(1);
            statistic.setFirstMatchDate(entryTime);
            statistic.setLastMatchDate(entryTime);
            statistic.setFavoriteTribune(item.getSeatLocation().getTribune());
        } else {
            int totalMatch = statistic.getTotalMatches()+1;

            spectator.setSpectatorCategory(getSpectatorCategory(totalMatch));
            statistic.setTotalMatches(totalMatch);

            statistic.setLastMatchDate(entryTime);
        }

        statistic.calculateBehavioralCategory();
        return statistic;
    }


    private SpectatorCategory getSpectatorCategory(int totalMatches) {
         if (totalMatches <= 3) {
            return SpectatorCategory.SPECTATOR_OCCASIONNEL;
        } else if (totalMatches <= 6) {
            return SpectatorCategory.SPECTATOR_REGULIER;
        } else{
            return SpectatorCategory.SUPER_FAN;
        }
    }
}

