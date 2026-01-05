package com.example;

import java.util.Arrays;

/**
 * Holds the full game state: board, piece positions, and current player.
 */
public class GameState {

    public static final int EMPTY = 0;
    public static final int WHITE = 1;
    public static final int BLACK = 2;
    public static final int OUT = -1;

    public int[] board;      // size 30, use indices 0..29
    public int[] whitePos;   // size 7, value is cellId or OUT
    public int[] blackPos;   // size 7, value is cellId or OUT
    public int currentPlayer;

    /**
     * Builds and returns the initial state (start configuration).
     * TODO(Owner: George)
     */
    public static GameState initialState(int player) {
        GameState initialState = new GameState();

    // board[0..29] => need size 30
    initialState.board = new int[30];

    // Each player has 7 pieces
    initialState.whitePos = new int[7];
    initialState.blackPos = new int[7];


    // Fill positions with OUT to avoid accidental default values
    Arrays.fill(initialState.whitePos, OUT);
    Arrays.fill(initialState.blackPos, OUT);

    // Set the starting player
    if (player == WHITE) {
        initialState.currentPlayer = WHITE;
    } else {
        initialState.currentPlayer = BLACK;
    }

    // Place pieces alternately on squares 0..13
    int whiteIndex = 0;
    int blackIndex = 0;

    for (int cell = 0; cell < 14; cell++) {

        if (cell % 2 == 0) {
            // Even cells -> WHITE piece
            initialState.board[cell] = WHITE;
            initialState.whitePos[whiteIndex] = cell;
            whiteIndex++;
        } else {
            // Odd cells -> BLACK piece
            initialState.board[cell] = BLACK;
            initialState.blackPos[blackIndex] = cell;
            blackIndex++;
        }
    }


    return initialState;
    }

    /**
     * Returns a deep copy of the given state (needed for Bot tree expansion).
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
         // If either player has all 7 pieces OUT, the game is finished
    return countPiecesOut(state, WHITE) == 7 || countPiecesOut(state, BLACK) == 7;
    }

    /**
     * Returns winner (WHITE/BLACK) if terminal, otherwise 0.
     * TODO(Owner: George)
     */
    public static int getWinner(GameState state) {
          if (countPiecesOut(state, WHITE) == 7) {
        return WHITE;
    }

    if (countPiecesOut(state, BLACK) == 7) {
        return BLACK;
    }

    return 0;
    }

    /**
     * Counts how many pieces are OUT for given player.
     * TODO(Owner: George)
     */
    public static int countPiecesOut(GameState state, int player) {
           int[] positions;

    // Select which positions array to check
    if (player == WHITE) {
        positions = state.whitePos;
    } else {
        positions = state.blackPos;
    }

    int count = 0;

    // Count pieces that are OUT
    for (int i = 0; i < positions.length; i++) {
        if (positions[i] == OUT) {
            count++;
        }
    }

    return count;
    }
}
