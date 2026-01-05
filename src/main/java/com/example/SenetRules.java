package com.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Contains Senet rules: checking possible moves and applying a move.
 */
public class SenetRules {

    // Special square IDs
    public static final int REBIRTH = 15;
    public static final int HAPPINESS = 26;
    public static final int WATER = 27;
    public static final int THREE_TRUTHS = 28;
    public static final int RE_ATOUM = 29;
    public static final int HORUS = 30;

    /**
     * Returns true if the given piece can move with the given roll.
     * TODO(Owner: Aya + Ghalia)
     */
    public static boolean canMove(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return false;
    }

    /**
     * Returns the target cell if this piece moves (may apply pre-check calculations only).
     * Returns -1 if move is invalid.
     * TODO(Owner: Aya + Ghalia)
     */
    public static int getTargetCell(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return -1;
    }

    /**
     * Applies the move (selected by pieceIndex) and returns a NEW resulting state.
     * TODO(Owner: Aya + Ghalia)
     */
    public static GameState applyMove(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return GameState.copyState(state);
    }

    /**
     * Returns a list of all piece indexes that can move (for UI and Bot).
     * TODO(Owner: Aya + Ghalia)
     */
    public static List<Integer> getMovablePieces(GameState state, int player, int roll) {
        // implement this
        return new ArrayList<>();
    }

   

    /**
     * Main wrapper rules function.
     * This should apply normalRules first, then specialRules.
     * TODO(Owner: Aya + Ghalia)
     */
    public static GameState rules(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return GameState.copyState(state);
    }

    /**
     * Applies only normal movement rules:
     * - basic movement (from + roll)
     * - collisions / swap
     * - exit cases
     * TODO(Owner: Aya + Ghalia)
     */
    public static GameState normalRules(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return GameState.copyState(state);
    }

    /**
     * Applies only special squares rules after movement:
     * - rebirth, water, happiness, etc.
     * TODO(Owner: Aya + Ghalia)
     */
    public static GameState specialRules(GameState state, int player, int pieceIndex, int roll) {
        // implement this
        return GameState.copyState(state);
    }

 
}

