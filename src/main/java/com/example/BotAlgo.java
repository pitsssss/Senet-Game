package com.example;

import java.util.List;
import java.util.Map;

/**
 * AI logic: Expectiminimax algorithm + heuristic evaluation.
 */
public class BotAlgo {

    // Search statistics
    public static long nodesVisited = 0;
    public static double lastBestValue = 0;

    /**
     * Chooses the best pieceIndex for the AI using Expectiminimax.
     * Returns -1 if no piece can move.
     * TODO(Owner: George + Peter)
     */
    public static int chooseBestPiece(GameState state, int aiPlayer, int roll, int depth, boolean debug) {
        // implement this
        return -1;
    }

    /**
     * Expectiminimax recursion.
     * nodeType should be: "MAX", "MIN", "CHANCE".
     * TODO(Owner: George + Peter)
     */
    public static double expectiminimax(GameState state, int depth, String nodeType, int aiPlayer, boolean debug) {
        // implement this
        return 0.0;
    }

    /**
     * Heuristic evaluation function (most tuning happens here).
     * Higher = better for AI player.
     * TODO(Owner: George + Peter)
     */
    public static double evaluate(GameState state, int aiPlayer) {
        // implement this
        return 0.0;
    }

    /**
     * Resets statistics before each AI decision.
     * TODO(Owner: George + Peter)
     */
    public static void resetStats() {
        nodesVisited = 0;
        lastBestValue = 0;
    }
}
