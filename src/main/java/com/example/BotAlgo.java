package com.example;

import java.util.List;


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
        currentRoll = roll;
        List<Integer> movablePieces = SenetRules.getMovablePieces(state, bot, roll);

        if (movablePieces == null || movablePieces.isEmpty()) {
            return -1; 
        }

        int bestPieceIndex = movablePieces.get(0);
        double bestValue = Double.NEGATIVE_INFINITY;

        
        for (int pieceIndex : movablePieces) {

            GameState nextState = SenetRules.applyMove(state, bot, pieceIndex, roll);
            if (nextState == null) continue;

            
            GameState.switchTurn(nextState);

           
            double value = expectiminimax(nextState, depth - 1, "CHANCE", bot, enableDebugging);

            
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

       
        if (depth == 0 || GameState.isTerminal(state)) {
            return evaluate(state, bot); 
        }

        // ----------------------------------
        // CHANCE NODE: random stick roll
        // ----------------------------------
        if (nodeType.equals("CHANCE")) {

            double expectedValue = 0.0;
            List<Double> probs = StickRoller.getAllProbabilities();

            
            for (int outcome = 0; outcome < 5; outcome++) {

                double probability = probs.get(outcome);   
                currentRoll = outcome+1;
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

        return evaluate(state, bot);
    }

    /**
     * Heuristic evaluation function.
     * Higher = better for Bot player.
     * TODO(Owner: Peter)
     */
    public static double evaluate(GameState state, int bot) {
        int opponent = (bot == GameState.WHITE) ? GameState.BLACK : GameState.WHITE;
        return evaluateScoreForPlayer(state, bot) - evaluateScoreForPlayer(state, opponent);
    }

    private static double evaluateScoreForPlayer(GameState state, int player) {
        double score = 0;
        int[] myPos = (player == GameState.WHITE) ? state.whitePos : state.blackPos;
        int[] oppPos = (player == GameState.WHITE) ? state.blackPos : state.whitePos;
        int pieceOut = GameState.countPiecesOut(state,player);
        double aggressiveMultiplier = 1.0;
        if(pieceOut >= 5){
            aggressiveMultiplier = 2.5;
        }
        for (int i = 0; i < myPos.length; i++) {
            int pos = myPos[i];

            if (pos == GameState.OUT) {
                score += 5000;
                continue;
            }

            score += pos * 20;
            if (pos > 15) score += (pos - 15) * 30 * aggressiveMultiplier;

            if (pos == 25) score += 800;
            if (pos == 26) score -= 2500;
            if (pos == 27) score += 1200;
            if (pos == 28) score += 1800;
            if (pos == 29) score += 3000 * aggressiveMultiplier;

            for (int oPos : oppPos) {
                if (oPos != GameState.OUT && oPos > pos && (oPos - pos) <= 5) {
                    double prob = StickRoller.getProbability(oPos - pos);
                    score += (prob * 600 * aggressiveMultiplier);
                }
            }


            score -= calculateRisk(pos, oppPos);
        }
        return score;
    }


    /**
     * Calculates risk score for a piece against opponent pieces.
     * TODO(Owner: Peter)
     */
    private static double calculateRisk(int pos, int[] opponentPos) {
        double riskScore = 0;
        for (int oPos : opponentPos) {
            if (oPos != GameState.OUT && oPos < pos) {
                int dist = pos - oPos;
                if (dist >= 1 && dist <= 5) {
                    double probability = StickRoller.getProbability(dist);
                    riskScore += (probability * 150);
                }
            }
        }
        return riskScore;
    }


    /**
    * Resets search statistics.
     * TODO(Owner: George)
     */
    public static void resetStats() {
        nodesVisited = 0;
        lastBestValue = 0;
    }
}
