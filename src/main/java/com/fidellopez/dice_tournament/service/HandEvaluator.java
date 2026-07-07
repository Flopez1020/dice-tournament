package com.fidellopez.dice_tournament.service;

import com.fidellopez.dice_tournament.model.HandResult;
import com.fidellopez.dice_tournament.model.HandType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class HandEvaluator {

    public HandResult evaluateHand(List<Integer> diceRoll) {

        // Create a sorted copy of the roll so we don't modify the original
        List<Integer> sortedRoll = new ArrayList<>(diceRoll);
        Collections.sort(sortedRoll);

        if (isSnakeEyes(sortedRoll)) {
            // If the value is (1,1,1) then return the appropriate HandResult
            return new HandResult(5, HandType.SNAKE_EYES, 0);
        }

        if (isTriple(sortedRoll)) {
            // If all three dice are the same, then return the appropriate HandResult,
            // strength is the value of the die
            int strength = getTripleStrength(sortedRoll);
            return new HandResult(4, HandType.TRIPLE, strength);
        }

        if (isHighStraight(sortedRoll)) {
            // If the sorted roll is (4,5,6) then return the appropriate HandResult
            return new HandResult(3, HandType.HIGH_STRAIGHT, 0);
        }

        if (isRegularPoint(sortedRoll)) {
            // If the sorted roll has two values the same and one different, then return the
            // appropriate HandResult
            int strength = getPointStrength(sortedRoll);
            return new HandResult(2, HandType.REGULAR_POINT, strength);
        }

        if (isLowStraight(sortedRoll)) {
            // If the sorted roll is (1,2,3) then return the appropriate HandResult
            return new HandResult(1, HandType.LOW_STRAIGHT, 0);
        }

        return new HandResult(0, HandType.INVALID, 0);
    }

    private boolean isSnakeEyes(List<Integer> diceRoll) {
        // If the value is (1,1,1) then return the appropriate HandResult
        int die1 = diceRoll.get(0);
        int die2 = diceRoll.get(1);
        int die3 = diceRoll.get(2);

        return die1 == 1 && die2 == 1 && die3 == 1;
    }

    private boolean isTriple(List<Integer> diceRoll) {
        // If all three dice are the same, then return the appropriate HandResult
        int die1 = diceRoll.get(0);
        int die2 = diceRoll.get(1);
        int die3 = diceRoll.get(2);

        return die1 == die2 && die2 == die3;
    }

    private boolean isHighStraight(List<Integer> diceRoll) {
        // If the sorted roll is (4,5,6) then return the appropriate HandResult

        return diceRoll.equals(List.of(4, 5, 6));
    }

    private boolean isRegularPoint(List<Integer> diceRoll) {
        // If the sorted roll has two values the same and one different, then return the
        // appropriate HandResult
        int die1 = diceRoll.get(0);
        int die2 = diceRoll.get(1);
        int die3 = diceRoll.get(2);

        return (die1 == die2 && die2 != die3) || (die1 != die2 && die2 == die3);
    }

    private boolean isLowStraight(List<Integer> diceRoll) {
        // If the sorted roll is (1,2,3) then return the appropriate HandResult
        return diceRoll.equals(List.of(1, 2, 3));
    }

    private int getPointStrength(List<Integer> diceRoll) {
        // When isRegularPoint is true, return the value of the die that is different
        // from the other two
        int die1 = diceRoll.get(0);
        int die2 = diceRoll.get(1);
        int die3 = diceRoll.get(2);
        if (die1 == die2 && die2 != die3) {
            return die3;
        }
        if (die1 != die2 && die2 == die3) {
            return die1;
        }
        return 0;
    }

    private int getTripleStrength(List<Integer> diceRoll) {
        // When isTriple is true, we already know all three dice are the same, so we can
        // return the value of any die
        return diceRoll.get(0);
    }
}