package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Handles stick rolling and provides outcome probabilities.
 */
public class StickRoller {

    private static final Random random = new Random();

    /**
     * Simulates rolling 4 sticks and returns a value in 1..5 (0 maps to 5).
     * (Owner: Ghalia)
     */
 
    public static int roll() {
        int blackCount = 0;
        for (int i = 0; i < 4; i++) {
            if (random.nextInt(2) == 1)
                blackCount++;
        }
        return (blackCount == 0) ? 5 : blackCount;
    }

    /**
     * Returns probability of a given outcome (1..5).
     * (Owner: Ghalia)
     */

    public static double getProbability(int outcome) {
        int k; // number of black faces

        if (outcome == 5)
            k = 0; // special case: 0 → 5
        else if (outcome >= 1 && outcome <= 4)
            k = outcome;
        else
            return 0;

        double p = 0.5;

        return binomialCoefficient(4, k) * Math.pow(p, k) * Math.pow(1 - p, 4 - k);
    }

    private static int binomialCoefficient(int n, int k) {
        int result = 1;
        for (int i = 1; i <= k; i++) {
            result = result * (n - i + 1) / i;
        }
        return result;
    }

    /**
     * Returns a probability table for all outcomes (1..5).
     * (Owner: Ghalia)
     */
      public static List<Double> getAllProbabilities() {
        List<Double> list = new ArrayList<>();
        for (int outcome = 1; outcome <= 5; outcome++) {
            list.add(getProbability(outcome));
        }
        return list;
    }
}

