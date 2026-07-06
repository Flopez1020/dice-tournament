package com.fidellopez.dice_tournament.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class DiceService {

    private final Random random = new Random();

    public List<Integer> rollDice() {
        // TODO: implement dice rolling logic
        List<Integer> rolls = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            rolls.add(random.nextInt(6) + 1);
        }
        return rolls;
    }
}