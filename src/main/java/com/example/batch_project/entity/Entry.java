package com.example.batch_project.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "entries")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Entry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spectator_id", nullable = false)
    private Spectator spectator;

    @Column(name = "match_id", nullable = false, length = 50)
    private String matchId;

    @Column(name = "entry_time", nullable = false)
    private LocalDateTime entryTime;

    @Column(name = "gate", nullable = false, length = 50)
    private String gate;

    @Column(name = "ticket_number", unique = true, nullable = false, length = 100)
    private String ticketNumber;

    @Column(name = "ticket_type", nullable = false, length = 50)
    private String ticketType;

    @Column(name = "tribune", length = 50)
    private String tribune;

    @Column(name = "bloc", length = 10)
    private String bloc;

    @Column(name = "rang")
    private Integer rang;

    @Column(name = "siege")
    private Integer siege;

}