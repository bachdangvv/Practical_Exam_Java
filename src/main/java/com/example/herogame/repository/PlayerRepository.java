package com.example.herogame.repository;

import com.example.herogame.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Integer> {
    List<Player> findByPlayerNameContaining(String name);
    List<Player> findTop10ByOrderByHighScoreDesc();
}
