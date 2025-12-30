package com.example.batch_project.repository;

import com.example.batch_project.entity.Spectator;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpectatorRepository extends JpaRepository<Spectator, Long> {
    Optional<Spectator> findBySpectatorId(String spectatorId);
}
