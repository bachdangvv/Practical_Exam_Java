package com.example.herogame.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PlayerId")
    private Integer playerId;
    @Column(name = "PlayerName")
    private String playerName;
    @Column(name = "HighScore")
    private Integer highScore;
    @Column(name = "Level")
    private Integer level;

    @ManyToOne
    @JoinColumn(name = "NationalId")
    private National national;
}
