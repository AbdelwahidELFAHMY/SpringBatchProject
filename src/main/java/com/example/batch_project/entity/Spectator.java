package com.example.batch_project.entity;

import com.example.batch_project.enums.SpectatorCategory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "spectators")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Spectator {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "spectator_id", unique = true, nullable = false, length = 50)
    private String spectatorId;

    @Column(name = "nationality", nullable = false, length = 100)
    private String nationality;

    @Column(name = "age", nullable = false)
    private Integer age;

    @Enumerated(EnumType.STRING)
    private SpectatorCategory spectatorCategory=SpectatorCategory.PREMIER_VISITE;

    @OneToMany(mappedBy = "spectator", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Entry> entries = new ArrayList<>();

    @OneToOne(mappedBy = "spectator", cascade = CascadeType.ALL, orphanRemoval = true)
    private Statistic statistic;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public void addEntry(Entry entry) {
        entries.add(entry);
        entry.setSpectator(this);
    }

    public void setStatistic(Statistic statistic) {
        this.statistic = statistic;
        if (statistic != null) {
            statistic.setSpectator(this);
        }
    }

    public void removeEntry(Entry entry) {
        entries.remove(entry);
        entry.setSpectator(null);
    }

}
