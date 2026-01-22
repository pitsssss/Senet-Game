package com.example;

import java.util.List;
import java.util.Scanner;

public class GameController {

    /**
     * Starts the game and loops until terminal state.
     * TODO(Owner: Amer)
     */
    public static void startGame(int depth, boolean debug) {

        Scanner in = new Scanner(System.in);

        System.out.println("What Color You Want?\n White:1\nBlack:2");
        int human = in.nextInt() == 1 ? GameState.WHITE : GameState.BLACK;
        int bot = human == GameState.WHITE ? GameState.BLACK : GameState.WHITE;
        String humanColorText = (human == GameState.WHITE ? "WHITE" : "BLACK");
        String botColorText = (human == GameState.WHITE ? "BLACK" : "WHITE");
        System.out.println("Do You Want To Start?\nYes : true\nNo: false");
        boolean isHumanStart = in.nextBoolean();

        GameState state = GameState.initialState(isHumanStart ? human : bot);

        System.out.println("=== Senet Game Started ===");
        System.out.println("Human = " + humanColorText + ", Bot = " + botColorText);
        System.out.println();

        while (!GameState.isTerminal(state)) {

            printBoard(state);

            System.out.println("Human Pieces Out Count : "
                    + GameState.countPiecesOut(state, human));

            System.out.println("BOT Pieces Out Count : "
                    + GameState.countPiecesOut(state, bot));

            int roll = StickRoller.roll();
            System.out.println("Player " +
                    (state.currentPlayer == human ? "Human" : "BOT") +
                    " rolled: " + roll);

            if (state.currentPlayer == human) {
                playerTurn(state, roll);
            } else {
                botTurn(state, roll, depth, debug);
            }

            System.out.println("----------------------------------");
        }

        printBoard(state);

        int winner = GameState.getWinner(state);

        if (winner == human) {
            System.out.println("Human wins!");
        } else if (winner == bot) {
            System.out.println("Bot wins!");
        } else {
            System.out.println("No winner!");
        }
    }

    /**
     * Handles one user turn: roll, show possible moves, select piece, apply move.
     * TODO(Owner: Amer)
     */
    public static void playerTurn(GameState state, int roll) {

        Scanner sc = new Scanner(System.in);
        int player = state.currentPlayer;

        List<Integer> movablePieces = SenetRules.getMovablePieces(state, player, roll);

        if (movablePieces == null || movablePieces.isEmpty()) {
            System.out.println("No possible moves. Turn skipped");
            GameState.switchTurn(state);
            return;
        }

        printMovablePieces(state, player, roll, movablePieces);

        int chosenPiece = -1;

        while (true) {
            System.out.print("Choose piece index to move: ");
            chosenPiece = sc.nextInt();

            if (movablePieces.contains(chosenPiece)) {
                break;
            }

            System.out.println("Invalid choice. Please select a valid piece.");
        }

        GameState nextState = SenetRules.applyMove(state, player, chosenPiece, roll);

        if (nextState != null) {
            state.board = nextState.board;
            state.whitePos = nextState.whitePos;
            state.blackPos = nextState.blackPos;
        }

        GameState.switchTurn(state);

    }

    /**
     * Handles one Bot turn: roll, choose best piece, apply move, print Bot stats.
     * TODO(Owner: Amer)
     */
    public static void botTurn(GameState state, int roll, int depth, boolean debug) {

        int botPlayer = state.currentPlayer;

        System.out.println("Bot is thinking...");

        int bestPiece = BotAlgo.chooseBestPiece(state, botPlayer, roll, depth, debug);

        if (bestPiece == -1) {
            System.out.println("Bot has no possible moves. Turn skipped");
            GameState.switchTurn(state);
            return;
        }

        GameState nextState = SenetRules.applyMove(state, botPlayer, bestPiece, roll);

        if (nextState != null) {
            state.board = nextState.board;
            state.whitePos = nextState.whitePos;
            state.blackPos = nextState.blackPos;
        }

        System.out.println("Bot moved piece: " + bestPiece);

        printBotDebugInfo(debug);

        GameState.switchTurn(state);
    }

    /**
     * Prints the board in 3x10 format and shows special squares.
     * TODO(Owner: Amer)
     */
    public static void printBoard(GameState state) {
        System.out.println("\nCurrent Board:");

        // Row 1: 0 -> 9 (LTR)
        for (int i = 0; i < 10; i++) {
            System.out.print(formatCell(state, i));
        }
        System.out.println();

        // Row 2: 19 -> 10 (RTL)
        for (int i = 19; i >= 10; i--) {
            System.out.print(formatCell(state, i));
        }
        System.out.println();

        // Row 3: 20 -> 29 (LTR)
        for (int i = 20; i < 30; i++) {
            System.out.print(formatCell(state, i));
        }
        System.out.println("\n");
    }

    /**
     * Formats a single cell for printing.
     * TODO(Owner: Amer)
     */
    public static String formatCell(GameState state, int cellId) {

        char cellType = '.';

        if (cellId == SenetRules.REBIRTH)
            cellType = 'R';
        else if (cellId == SenetRules.HAPPINESS)
            cellType = 'H';
        else if (cellId == SenetRules.WATER)
            cellType = 'W';
        else if (cellId == SenetRules.THREE_TRUTHS)
            cellType = 'T';
        else if (cellId == SenetRules.RE_ATOUM)
            cellType = 'A';
        else if (cellId == SenetRules.HORUS)
            cellType = 'O';

        char content = '.';

        if (state.board[cellId] == GameState.WHITE)
            content = 'W';
        else if (state.board[cellId] == GameState.BLACK)
            content = 'B';

        return "[" + cellType + content + "]";
    }

    /**
     * Prints all movable piece options for the player.
     * TODO(Owner: Amer)
     */
    public static void printMovablePieces(GameState state, int player, int roll, List<Integer> movablePieces) {

        System.out.println("Movable pieces (roll = " + roll + "):");

        for (int pieceIndex : movablePieces) {

            int fromCell;
            int toCell = SenetRules.getTargetCell(state, player, pieceIndex, roll);

            if (player == GameState.WHITE) {
                fromCell = state.whitePos[pieceIndex];
            } else {
                fromCell = state.blackPos[pieceIndex];
            }

            System.out.println(
                    " - Piece " + pieceIndex +
                            " : " + fromCell +
                            " TO " + (toCell == GameState.OUT ? "OUT" : toCell));
        }
    }

    /**
     * Prints required Bot information: nodes visited and best heuristic value.
     * TODO(Owner: Amer)
     */
    public static void printBotDebugInfo(boolean debug) {

        if (!debug)
            return;

        System.out.println("Bot Debug Info:");
        System.out.println(" - Nodes visited: " + BotAlgo.nodesVisited);
        System.out.println(" - Best heuristic value: " + BotAlgo.lastBestValue);
    }
}
