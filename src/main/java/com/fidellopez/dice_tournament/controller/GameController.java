package com.fidellopez.dice_tournament.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fidellopez.dice_tournament.model.GameResult;
import com.fidellopez.dice_tournament.service.GameService;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/quick-match")
    public GameResult quickMatch() {
        return gameService.playQuickMatch();
    }
}