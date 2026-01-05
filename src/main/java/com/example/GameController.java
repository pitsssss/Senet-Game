package com.example;

import java.util.List;
import java.util.Scanner;

/**
 * Controls the game loop: user input, Bot turn, and board printing.
 */
public class GameController {

    /**
     * Starts the game and loops until terminal state.
     * TODO(Owner: Amer)
     */
    public static void startGame(int depth, boolean debug) {
        // implement this
    }

    /**
     * Handles one user turn: roll, show possible moves, select piece, apply move.
     * TODO(Owner: Amer)
     */
    public static void playerTurn(GameState state, int roll) {
        // implement this
    }

    /**
     * Handles one Bot turn: roll, choose best piece, apply move, print Bot stats.
     * TODO(Owner:  Amer)
     */
    public static void botTurn(GameState state, int roll, int depth, boolean debug) {
        // implement this
    }

    /**
     * Prints the board in 3x10 format and shows special squares.
     * TODO(Owner: Amer)
     */
    public static void printBoard(GameState state) {
        // implement this
    }

    /**
     * Formats a single cell for printing (e.g., ".R", "W ", "BH").
     * TODO(Owner: Amer)
     */
    public static String formatCell(GameState state, int cellId) {
        // implement this
        return "";
    }

    /**
     * Prints all movable piece options for the player.
     * TODO(Owner: Amer)
     */
    public static void printMovablePieces(GameState state, int player, int roll, List<Integer> movablePieces) {
        // implement this
    }

    /**
     * Prints required Bot information: nodes visited and best heuristic value.
     * TODO(Owner: Amer)
     */
    public static void printBotDebugInfo(boolean debug) {
        // implement this
    }
}

