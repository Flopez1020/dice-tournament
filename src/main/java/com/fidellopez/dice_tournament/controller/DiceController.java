package com.fidellopez.dice_tournament.controller;

import com.fidellopez.dice_tournament.service.DiceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DiceController {

    private final DiceService diceService;

    // testing notes
    // Constructor injection (recommended in Spring)
    public DiceController(DiceService diceService) {
        this.diceService = diceService;
    }

    @GetMapping("/roll")
    public List<Integer> roll() {
        return diceService.rollDice();
    }
}