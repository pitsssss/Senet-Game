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
     * TODO(Owner: Aya )
     */
    public static boolean canMove(GameState state, int player, int pieceIndex, int roll) {
        int from ;
        if(player == GameState.WHITE)
            from= state.whitePos[pieceIndex] ;
        else
            from=state.blackPos[pieceIndex];
        if (from == GameState.OUT)
            return false;
        int target = getTargetCell(state, player, pieceIndex, roll);
        if (target == -1)
            return false;
        int targetPiece = state.board[target];
        if (targetPiece == player)
            return false;
        return true;
    }

    /**
     * Returns the target cell if this piece moves (may apply pre-check calculations only).
     * Returns -1 if move is invalid.
     * TODO(Owner: Aya )
     */
    public static int getTargetCell(GameState state, int player, int pieceIndex, int roll) {
        int from;
        if(player == GameState.WHITE)
            from=state.whitePos[pieceIndex];
        else
            from=state.blackPos[pieceIndex];
        if (from == GameState.OUT)
            return -1;
        int target = from + roll;
        if (target > HAPPINESS && from < HAPPINESS)
            return -1;
        if(target>30)
        {
            if (target==31||from==HORUS)
                target = GameState.OUT;
            else
                return -1;
        }
        return target;
    }



    /**
     * Returns a list of all piece indexes that can move (for UI and Bot).
     * TODO(Owner: Aya )
     */
    public static List<Integer> getMovablePieces(GameState state, int player, int roll) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            if (canMove(state, player, i, roll))
                list.add(i);
        }
        return list;
    }


    /**
     * Applies the move (selected by pieceIndex) and returns a NEW resulting state.
     * TODO(Owner: Aya )
     */
    public static GameState applyMove(GameState state, int player, int pieceIndex, int roll) {
        GameState next = GameState.copyState(state);
        return rules(next, player, pieceIndex, roll);
    }


    /**
     * Main wrapper rules function.
     * This should apply normalRules first, then specialRules.
     * TODO(Owner: Aya)
     */
    public static GameState rules(GameState state, int player, int pieceIndex, int roll) {
        state = normalRules(state, player, pieceIndex, roll);
        return state;
    }

    /**
     * Applies only normal movement rules:
     * - basic movement (from + roll)
     * - collisions / swap
     * - exit cases
     * TODO(Owner: Aya )
     */
    public static GameState normalRules(GameState state, int player, int pieceIndex, int roll) {
        int[] positions ;
        if (player == GameState.WHITE)
            positions=state.whitePos;
        else
            positions=state.blackPos;
        int from = positions[pieceIndex];
        int target = from + roll;
        if (from < HAPPINESS && target > HAPPINESS)
            return state;
        if(target==WATER){
            positions[pieceIndex] = findFirstEmptyBefore(state, REBIRTH);
            state.board[from] = GameState.EMPTY;
            state.board[positions[pieceIndex]] = player;
            return state;
        }
        int targetPiece = state.board[target];
        if (targetPiece == player)
            return state;
        if (target >30) {
            if (target>31&&from!=HORUS)
                return state;
            positions[pieceIndex] = GameState.OUT;
            state.board[from] = GameState.EMPTY;
            return state;
        }
        int enemy ;
        if(player == GameState.WHITE)
            enemy= GameState.BLACK;
        else
            enemy=GameState.WHITE;
        if (state.board[target] == enemy) {
            int[] enemyPos;
            if(enemy == GameState.WHITE)
                enemyPos=state.whitePos;
            else
                enemyPos=state.blackPos;
            for (int i = 0; i < 7; i++) {
                if (enemyPos[i] == target) {
                    enemyPos[i] = from;
                    break;
                }
            }
        }
        state.board[from] = GameState.EMPTY;
        state.board[target] = player;
        positions[pieceIndex] = target;

        if(target<=HAPPINESS){
            state=specialRules(state,player,pieceIndex,roll);
        }
        return state;
    }

    /**
     * Applies only special squares rules after movement:
     * - rebirth, water, happiness, etc.
     * TODO(Owner: Aya )
     */
    public static GameState specialRules(GameState state, int player, int pieceIndex, int roll) {
        int[] positions ;
        if(player == GameState.WHITE)
            positions=state.whitePos;
        else
            positions=state.blackPos;
        int pos = positions[pieceIndex];
        for(int i=27;i<=30;i++) {
            if (state.board[i]==player){
                positions[pieceIndex] = findFirstEmptyBefore(state, REBIRTH);
                state.board[pos] = GameState.EMPTY;
                state.board[positions[pieceIndex]] = player;
            }
        }
        return state;
    }
    /**
     * Find first empty cell before REBIRTH
     * TODO(Owner: Aya )
     */
    private static int findFirstEmptyBefore(GameState state, int limit) {
        for (int i = limit - 1; i >= 0; i--) {
            if (state.board[i] == GameState.EMPTY)
                return i;
        }
        return 0;
    }

}
