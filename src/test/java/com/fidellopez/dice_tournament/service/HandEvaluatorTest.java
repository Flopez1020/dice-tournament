package com.fidellopez.dice_tournament.service;

import java.util.List;
import org.junit.jupiter.api.Test;
import com.fidellopez.dice_tournament.model.HandResult;
import com.fidellopez.dice_tournament.model.HandType;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HandEvaluatorTest {

    @Test
    void shouldReturnSnakeEyesWhenRollingThreeOnes() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(1, 1, 1);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.SNAKE_EYES, result.getHandType());

    }

    @Test
    void shouldReturnTripleWithStrengthTwoWhenRollingThreeTwos() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(2, 2, 2);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.TRIPLE, result.getHandType());
        assertEquals(2, result.getStrength());

    }

    @Test
    void shouldReturnTripleWithStrengthSixWhenRollingThreeSixes() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(6, 6, 6);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.TRIPLE, result.getHandType());
        assertEquals(6, result.getStrength());

    }

    @Test
    void shouldReturnHighStraightWhenRollingFourFiveSix() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(4, 5, 6);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.HIGH_STRAIGHT, result.getHandType());

    }

    @Test
    void shouldReturnRegularPointWithStrengthFiveWhenRollingThreeThreeFive() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(3, 3, 5);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.REGULAR_POINT, result.getHandType());
        assertEquals(5, result.getStrength());

    }

    @Test
    void shouldReturnRegularPointWithStrengthOneWhenRollingOneSixSix() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(1, 6, 6);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.REGULAR_POINT, result.getHandType());
        assertEquals(1, result.getStrength());

    }

    @Test
    void shouldReturnLowStraightWhenRollingOneTwoThree() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(1, 2, 3);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.LOW_STRAIGHT, result.getHandType());

    }

    @Test
    void shouldReturnInvalidWhenNoCombinationMatches() {

        HandEvaluator evaluator = new HandEvaluator();

        List<Integer> diceRoll = List.of(2, 3, 5);

        HandResult result = evaluator.evaluateHand(diceRoll);

        assertEquals(HandType.INVALID, result.getHandType());

    }

}