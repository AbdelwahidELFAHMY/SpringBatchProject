package com.example.batch_project.items;

import com.example.batch_project.dto.JsonSpectatorDTO;
import com.example.batch_project.dto.XmlSpectatorDTO;
import com.example.batch_project.mappers.SpectatorMapper;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class XmlSpectatorProcessor
        implements ItemProcessor<XmlSpectatorDTO, ProcessedSpectatorData> {

    private final SpectatorProcessor spectatorProcessor;

    @Override
    public ProcessedSpectatorData process(@NonNull XmlSpectatorDTO item) {
        JsonSpectatorDTO dto = SpectatorMapper.jsonToXml(item);
        return spectatorProcessor.process(dto);
    }
}
