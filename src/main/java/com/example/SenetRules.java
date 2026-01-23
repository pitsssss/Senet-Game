package com.example;

import java.util.ArrayList;
import java.util.List;


public class SenetRules {

    // Special square IDs
    public static final int REBIRTH = 14;
    public static final int HAPPINESS = 25;
    public static final int WATER = 26;
    public static final int THREE_TRUTHS = 27;
    public static final int RE_ATOUM = 28;
    public static final int HORUS = 29;

    /**
     * Returns true if the given piece can move with the given roll.
     * TODO(Owner: Aya )
     */
    public static boolean canMove(GameState state, int player, int pieceIndex, int roll) {
        int from;
        if(player == GameState.WHITE)
            from=state.whitePos[pieceIndex];
        else
            from=state.blackPos[pieceIndex];
        if (from == GameState.OUT)
            return false;
        int target = from + roll;
        if ((target > HAPPINESS && from < HAPPINESS)||(from==WATER)||(from>WATER&&target<30))
            return false;
        if(target>=30)
        {
            if (target==30||from==HORUS)
                return true;
            else
                return false;
        }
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
        if (from == HORUS||from == THREE_TRUTHS || from == RE_ATOUM) {
           return GameState.OUT;
        }
        int target = from + roll;
        if(target == 30)
            return GameState.OUT;
        if (target == WATER)
            return findFirstEmptyBeforeREBIRTH(state, REBIRTH);
        return target;
    }

    /**
     * Returns a list of all piece indexes that can move.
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
     * Applies basic movement rules.
     * TODO(Owner: Aya )
     */
    public static GameState rules(GameState state, int player, int pieceIndex, int roll) {

        int[] positions ;
        if (player == GameState.WHITE)
            positions=state.whitePos;
        else
            positions=state.blackPos;
        int from = positions[pieceIndex];
        state.board[from] = GameState.EMPTY;
        int target = from + roll;
        if(target==WATER){
            positions[pieceIndex] = findFirstEmptyBeforeREBIRTH(state, REBIRTH);
            state.board[from] = GameState.EMPTY;
            state.board[positions[pieceIndex]] = player;
            return state;
        }
        if (target >= 30) {
            positions[pieceIndex] = GameState.OUT;
            state.board[from] = GameState.EMPTY;
            return state;
        }
        int enemy,targetPiece = state.board[target];
        if(player == GameState.WHITE)
            enemy= GameState.BLACK;
        else
            enemy=GameState.WHITE;
        if (targetPiece == enemy) {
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
            state.board[from] = enemy;
        }
        state.board[target] = player;
        positions[pieceIndex] = target;
        if(target<=HAPPINESS){
            state=specialRules(state,player);
        }
        return state;
    }

    /**
     * Applies only special squares rules after movement.
     * TODO(Owner: Aya )
     */
    public static GameState specialRules(GameState state, int player) {
        int[] positions ;
        if(player == GameState.WHITE)
            positions=state.whitePos;
        else
            positions=state.blackPos;
        for (int i = 0; i < 7; i++) {
            if (positions[i]>HAPPINESS && positions[i] < 30) {
                int pos = positions[i];
                int rebirthPos = findFirstEmptyBeforeREBIRTH(state, REBIRTH);
                state.board[pos] = GameState.EMPTY;
                positions[i] = rebirthPos;
                state.board[rebirthPos] = player;
            }
        }
        return state;
    }


    /**
     * Find first empty cell before REBIRTH
     * TODO(Owner: Aya )
     */
    private static int findFirstEmptyBeforeREBIRTH(GameState state, int limit) {
        for (int i = limit; i >0; i--) {
            if (state.board[i] == GameState.EMPTY)
                return i;
        }
        return 0;
    }

}
