package com.example.batch_project.items;

import com.example.batch_project.entity.Spectator;
import com.example.batch_project.repository.SpectatorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SpectatorItemWriter implements ItemWriter<ProcessedSpectatorData> {

    private final SpectatorRepository spectatorRepository;


    @Override
    public void write(Chunk<? extends ProcessedSpectatorData> chunk) throws Exception {

        for (ProcessedSpectatorData data : chunk) {

            Spectator spectator = data.getSpectator();

            // Ajouter l’entrée
            spectator.getEntries().add(data.getEntry());

            // Lier la statistique
            spectator.setStatistic(data.getStatistic());

            //  Sauvegarde unique (cascade ALL)
            spectatorRepository.save(spectator);
        }
    }
}