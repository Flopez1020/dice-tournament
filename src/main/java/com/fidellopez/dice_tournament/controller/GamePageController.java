package com.fidellopez.dice_tournament.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GamePageController {

    @GetMapping("/game")
    public String showGamePage() {
        return "game";
    }
}