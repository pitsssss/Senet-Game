package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * Handles stick rolling and provides outcome probabilities.
 */
public class StickRoller {

    private static final Random random = new Random();

    /**
     * Simulates rolling 4 sticks and returns a value in 1..5 (0 maps to 5).
     * TODO(Owner: Aya + Ghalia)
     */
    public static int roll() {
        // implement this
        return 1;
    }

    /**
     * Returns probability of a given outcome (1..5).
     * TODO(Owner: Aya + Ghalia)
     */
    public static double getProbability(int outcome) {
        // implement this
        return 0.0;
    }

    /**
     * Returns a probability table for all outcomes (1..5).
     * TODO(Owner: Aya + Ghalia)
     */
    public static List<Double> getAllProbabilities() {
        // implement this
        return Arrays.asList(0.0, 0.0, 0.0, 0.0, 0.0);
    }
}

