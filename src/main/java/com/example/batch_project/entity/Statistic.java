package com.example.batch_project.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "statistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Statistic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "spectator_id", nullable = false)
    private Spectator spectator;

    @Column(name = "total_matches", nullable = false)
    private Integer totalMatches = 0;

    @Column(name = "behavioral_category", length = 50)
    private String behavioralCategory;

    @Column(name = "first_match_date")
    private LocalDateTime firstMatchDate;

    @Column(name = "last_match_date")
    private LocalDateTime lastMatchDate;

    @Column(name = "favorite_tribune", length = 50)
    private String favoriteTribune;

    @Column(name = "loyalty_rate", precision = 5, scale = 2)
    private BigDecimal loyaltyRate;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    /**
     * Détermine la catégorie comportementale basée sur le nombre de matchs
     */
    public void calculateBehavioralCategory() {
        if (totalMatches == 1) {
            this.behavioralCategory = "Première visite";
        } else if (totalMatches <= 3) {
            this.behavioralCategory = "Spectateur occasionnel";
        } else if (totalMatches <= 6) {
            this.behavioralCategory = "Spectateur régulier";
        } else {
            this.behavioralCategory = "Super fan";
        }
    }
}