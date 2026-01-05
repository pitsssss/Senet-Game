package com.example;

import java.util.List;
import java.util.Map;

/**
 * Bot logic: Expectiminimax algorithm + heuristic evaluation.
 */
public class BotAlgo {

    // Search statistics
    public static long nodesVisited = 0;
    public static double lastBestValue = 0;
    public static int currentRoll = 0;

    /**
     * Chooses the best pieceIndex for the Bot using Expectiminimax.
     * Returns -1 if no piece can move.
     * TODO(Owner: George)
     */
    public static int chooseBestPiece(GameState state, int bot, int roll, int depth, boolean enableDebugging) {
        resetStats();

        // Store the roll value for this decision
        currentRoll = roll;

        // Get all possible pieces that can move for AI with this roll
        List<Integer> movablePieces = SenetRules.getMovablePieces(state, bot, roll);

        if (movablePieces == null || movablePieces.isEmpty()) {
            return -1; // no move possible
        }

        int bestPieceIndex = movablePieces.get(0);
        double bestValue = Double.NEGATIVE_INFINITY;

        // Try each possible move
        for (int pieceIndex : movablePieces) {

            GameState nextState = SenetRules.applyMove(state, bot, pieceIndex, roll);
            if (nextState == null) continue;

            // Switch turn after applying a move
            GameState.switchTurn(nextState);

            // After the move, the next node is CHANCE (next roll is random)
            double value = expectiminimax(nextState, depth - 1, "CHANCE", bot, enableDebugging);

            // Keep the best move for MAX player (AI)
            if (value > bestValue) {
                bestValue = value;
                bestPieceIndex = pieceIndex;
            }
        }

        lastBestValue = bestValue;

        if (enableDebugging) {
            System.out.println("Bot chooseBestPiece => piece=" + bestPieceIndex + ", value=" + bestValue);
        }

        return bestPieceIndex;
    }

    /**
     * Expectiminimax recursion.
     * nodeType should be: "MAX", "MIN", "CHANCE".
     * TODO(Owner: George + Peter)
     */
    public static double expectiminimax(GameState state, int depth, String nodeType, int bot, boolean enableDebugging) {
       nodesVisited++;

        // Stop if reached depth limit or game ended
        if (depth == 0 || GameState.isTerminal(state)) {
            return evaluate(state, bot); // heuristic value
        }

        // ----------------------------------
        // CHANCE NODE: random stick roll
        // ----------------------------------
        if (nodeType.equals("CHANCE")) {

            double expectedValue = 0.0;

            // Get probability table (1..5)
            List<Double> probs = StickRoller.getAllProbabilities();

            // For each possible roll outcome
            for (int outcome = 0; outcome < 5; outcome++) {

                double probability = probs.get(outcome);

                // Set current roll for next decision node
                currentRoll = outcome+1;

                // Decide next node type based on whose turn it is
                String nextType = (state.currentPlayer == bot) ? "MAX" : "MIN";

                double val = expectiminimax(state, depth, nextType, bot, enableDebugging);
                expectedValue += probability * val;
            }

            if (enableDebugging) {
                System.out.println("[CHANCE] expected=" + expectedValue);
            }

            return expectedValue;
        }

        // ----------------------------------
        // MAX NODE: Bot chooses best move
        // ----------------------------------
        if (nodeType.equals("MAX")) {

            double bestValue = Double.NEGATIVE_INFINITY;

            List<Integer> moves = SenetRules.getMovablePieces(state, state.currentPlayer, currentRoll);

            // If no moves, pass turn
            if (moves == null || moves.isEmpty()) {
                GameState passState = GameState.copyState(state);
                GameState.switchTurn(passState);
                return expectiminimax(passState, depth - 1, "CHANCE", bot, enableDebugging);
            }

            for (int pieceIndex : moves) {

                GameState nextState = SenetRules.applyMove(state, state.currentPlayer, pieceIndex, currentRoll);
                if (nextState == null) continue;

                GameState.switchTurn(nextState);

                double val = expectiminimax(nextState, depth - 1, "CHANCE", bot, enableDebugging);
                bestValue = Math.max(bestValue, val);
            }

            return bestValue;
        }

        // ----------------------------------
        // MIN NODE: Opponent chooses worst for Bot
        // ----------------------------------
        if (nodeType.equals("MIN")) {

            double bestValue = Double.POSITIVE_INFINITY;

            List<Integer> moves = SenetRules.getMovablePieces(state, state.currentPlayer, currentRoll);

            // If no moves, pass turn
            if (moves == null || moves.isEmpty()) {
                GameState passState = GameState.copyState(state);
                GameState.switchTurn(passState);
                return expectiminimax(passState, depth - 1, "CHANCE", bot, enableDebugging);
            }

            for (int pieceIndex : moves) {

                GameState nextState = SenetRules.applyMove(state, state.currentPlayer, pieceIndex, currentRoll);
                if (nextState == null) continue;

                GameState.switchTurn(nextState);

                double val = expectiminimax(nextState, depth - 1, "CHANCE", bot, enableDebugging);
                bestValue = Math.min(bestValue, val);
            }

            return bestValue;
        }

        // Safety fallback
        return evaluate(state, bot);
    }

    /**
     * Heuristic evaluation function (most tuning happens here).
     * Higher = better for Bot player.
     * TODO(Owner: Peter)
     */
    public static double evaluate(GameState state, int aiPlayer) {
        // implement this
        return 0.0;
    }

    /**
     * Resets statistics before each Bot decision.
     * TODO(Owner: George)
     */
    public static void resetStats() {
        nodesVisited = 0;
        lastBestValue = 0;
    }
}
