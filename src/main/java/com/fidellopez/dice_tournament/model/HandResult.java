package com.fidellopez.dice_tournament.model;

public class HandResult {

    private final int rank;
    private final HandType handType;
    private final int strength;

    public HandResult(int rank, HandType handType, int strength) {
        this.rank = rank;
        this.handType = handType;
        this.strength = strength;
    }

    public int getRank() {
        return rank;
    }

    public HandType getHandType() {
        return handType;
    }

    public int getStrength() {
        return strength;
    }
}