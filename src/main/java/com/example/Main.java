package com.example;

import java.util.Scanner;

/**
 * Program entry point.
 */
public class Main {

    /**
     * Reads depth and debug settings then starts the game.
     * TODO(Owner: George)
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter search depth: ");
        int depth = sc.nextInt();

        System.out.print("Enable debug trace? (true/false): ");
        boolean debug = sc.nextBoolean();

        GameController.startGame(depth, debug);
    }
}
