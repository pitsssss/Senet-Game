package com.example;

import java.util.Arrays;

/**
 * Holds the full game state: board, piece positions, and current player.
 */
public class GameState {

    public static final int EMPTY = 0;
    public static final int WHITE = 1;
    public static final int BLACK = 2;
    public static final int OUT = 0;

    public int[] board;      // size 31, use indices 1..30
    public int[] whitePos;   // size 7, value is cellId or OUT
    public int[] blackPos;   // size 7, value is cellId or OUT
    public int currentPlayer;

    /**
     * Builds and returns the initial state (start configuration).
     * TODO(Owner: George)
     */
    public static GameState initialState(int player) {
        GameState initialState = new GameState();
        initialState.board = new int[30];
        initialState.whitePos = new int[7];
        initialState.blackPos = new int[7];
        if (player==1) {
            initialState.currentPlayer = WHITE;
        } else {
            initialState.currentPlayer = BLACK;
        }
        return initialState;
    }

    /**
     * Returns a deep copy of the given state (needed for AI tree expansion).
     * TODO(Owner: George)
     */
    public static GameState copyState(GameState state) {
        GameState copy = new GameState();
        copy.board = Arrays.copyOf(state.board, state.board.length);
        copy.whitePos = Arrays.copyOf(state.whitePos, state.whitePos.length);
        copy.blackPos = Arrays.copyOf(state.blackPos, state.blackPos.length);
        copy.currentPlayer = state.currentPlayer;
        return copy;
    }

    /**
     * Switches current player turn.
     * TODO(Owner: George)
     */
    public static void switchTurn(GameState state) {
        state.currentPlayer = (state.currentPlayer == WHITE) ? BLACK : WHITE;
    }

    /**
     * Returns true if a player has all pieces OUT.
     * TODO(Owner: George)
     */
    public static boolean isTerminal(GameState state) {
        // implement this
        return false;
    }

    /**
     * Returns winner (WHITE/BLACK) if terminal, otherwise 0.
     * TODO(Owner: George)
     */
    public static int getWinner(GameState state) {
         // implement this
        return 0;
    }

    /**
     * Counts how many pieces are OUT for given player.
     * TODO(Owner: George)
     */
    public static int countPiecesOut(GameState state, int player) {
         // implement this
        return 0;
    }
}
