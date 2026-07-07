package com.fidellopez.dice_tournament.model;

public class GameResult {

    private final HandResult playerOneResult;
    private final HandResult playerTwoResult;
    private final Winner winner;

    public GameResult(HandResult playerOneResult, HandResult playerTwoResult, Winner winner) {
        this.playerOneResult = playerOneResult;
        this.playerTwoResult = playerTwoResult;
        this.winner = winner;
    }

    public HandResult getPlayerOneResult() {
        return playerOneResult;
    }

    public HandResult getPlayerTwoResult() {
        return playerTwoResult;
    }

    public Winner getWinner() {
        return winner;
    }
}