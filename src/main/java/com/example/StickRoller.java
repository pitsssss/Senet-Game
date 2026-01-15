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
     * TODO(Owner: Ghalia)
     */
    public static int roll() {
        int blackCount = 0;
        for (int i = 0; i < 4; i++) {
            int stick = random.nextInt(2);
            if (stick == 1) {
                blackCount++;
            }
        }
        if(blackCount == 0)
            blackCount=5 ;
        return blackCount;
    }

    /**
     * Returns probability of a given outcome (1..5).
     * TODO(Owner: Ghalia)
     */
    public static double getProbability(int outcome) {
        int blackFacesCount,numberOfSticks = 4,result = 1;
        double blackFaceProbability = 0.5;
        if (outcome == 5)
            blackFacesCount = 0;
        else if (outcome >= 1 && outcome <= 4)
            blackFacesCount = outcome;
        else
            return 0.0;
        // حساب معامل التوافيق C(n, k)
        for (int i = 1; i <= blackFacesCount; i++) {
            result=result*(numberOfSticks-i + 1) / i;
        }
        return result * Math.pow(blackFaceProbability, numberOfSticks);// تطبيق قانون التوزيع ثنائي الحدين
    }

    /**
     * Returns a probability table for all outcomes (1..5).
     * TODO(Owner: Ghalia)
     */
    public static List<Double> getAllProbabilities() {
        List<Double> allProbabilities=new ArrayList<>();
        for (int outcome = 1; outcome <= 5; outcome++) {
            double probability =getProbability(outcome);
            allProbabilities.add(probability);
        }
        return allProbabilities;
    }
}

