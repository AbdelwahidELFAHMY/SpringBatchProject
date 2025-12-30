package com.example.batch_project.items;

import com.example.batch_project.entity.Entry;
import com.example.batch_project.entity.Spectator;
import com.example.batch_project.entity.Statistic;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProcessedSpectatorData {
    private Spectator spectator;
    private Entry entry;
    private Statistic statistic;

}
