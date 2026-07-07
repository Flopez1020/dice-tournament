package com.fidellopez.dice_tournament.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.fidellopez.dice_tournament.model.GameResult;
import com.fidellopez.dice_tournament.model.HandResult;
import com.fidellopez.dice_tournament.model.HandType;
import com.fidellopez.dice_tournament.model.Winner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class GameService {

    private final DiceService diceService;
    private final Logger log = LoggerFactory.getLogger(GameService.class);
    private final HandEvaluator handEvaluator;

    public GameService(DiceService diceService, HandEvaluator handEvaluator) {
        this.diceService = diceService;
        this.handEvaluator = handEvaluator;
    }

    /**
     * Plays a single Quick Match between two players.
     *
     * @return GameResult containing both players' results and the winner.
     */
    public GameResult playQuickMatch() {
        // Player 1 turn
        List<Integer> playerOneRoll = getValidRoll();
        HandResult playerOneResult = handEvaluator.evaluateHand(playerOneRoll);

        // Player 2 turn
        List<Integer> playerTwoRoll = getValidRoll();
        HandResult playerTwoResult = handEvaluator.evaluateHand(playerTwoRoll);

        // Compare them
        Winner winner = determineWinner(playerOneResult, playerTwoResult);
        // Create a log of the Game Result for easy testing and debugging
        log.info("Game Result - Player 1: " + playerOneResult + ", Player 2: " + playerTwoResult + ", Winner: "
                + winner);

        return new GameResult(playerOneResult, playerTwoResult, winner);
    }

    private List<Integer> getValidRoll() {

        List<Integer> currentRoll = null;

        for (int attempt = 1; attempt <= 3; attempt++) {

            currentRoll = diceService.rollDice();

            HandResult result = handEvaluator.evaluateHand(currentRoll);

            if (result.getHandType() != HandType.INVALID) {
                return currentRoll;
            }
        }

        return currentRoll;
    }

    private Winner determineWinner(HandResult playerOne, HandResult playerTwo) {

        if (playerOne.getRank() > playerTwo.getRank()) {
            return Winner.PLAYER_ONE;
        }

        if (playerTwo.getRank() > playerOne.getRank()) {
            return Winner.PLAYER_TWO;
        }

        // Same hand type, compare strength

        if (playerOne.getStrength() > playerTwo.getStrength()) {
            return Winner.PLAYER_ONE;
        }

        if (playerTwo.getStrength() > playerOne.getStrength()) {
            return Winner.PLAYER_TWO;
        }

        return Winner.DRAW;
    }

}