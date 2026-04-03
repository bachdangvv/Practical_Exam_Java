package com.example.herogame.service;

import com.example.herogame.entity.National;
import com.example.herogame.entity.Player;
import com.example.herogame.repository.NationalRepository;
import com.example.herogame.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HeroGameService {

    @Autowired
    private PlayerRepository playerRepo;

    @Autowired
    private NationalRepository nationalRepo;

    public void insertPlayer(Player p) {
        playerRepo.save(p);
    }

    public void deletePlayer(Integer id) {
        playerRepo.deleteById(id);
    }

    public void insertNational(National n) {
        nationalRepo.save(n);
    }

    public List<Player> displayAll() {
        return playerRepo.findAll();
    }

    public List<Player> displayAllByPlayerName(String name) {
        return playerRepo.findByPlayerNameContaining(name);
    }


    public List<Player> displayTop10() {
        return playerRepo.findTop10ByOrderByHighScoreDesc();
    }
}