package edu.brandeis.cosi103a.ip1;

import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        int player1Score = 0;
        int player2Score = 0;

        // 10 turns total
        for (int turn = 1; turn <= 10; turn++) {
            System.out.println("----- Turn " + turn + " -----");

            // Player 1 turn
            player1Score += takeTurn(scan, rand, 1);
            System.out.println("Player 1 total score: " + player1Score);
            System.out.println();

            // Player 2 turn
            player2Score += takeTurn(scan, rand, 2);
            System.out.println("Player 2 total score: " + player2Score);
            System.out.println();
        }

        // End of game
        System.out.println("===== GAME OVER =====");
        System.out.println("Player 1 final score: " + player1Score);
        System.out.println("Player 2 final score: " + player2Score);

        if (player1Score > player2Score) {
            System.out.println("Player 1 wins!");
        } else if (player2Score > player1Score) {
            System.out.println("Player 2 wins!");
        } else {
            System.out.println("It's a tie!");
        }

        scan.close();
    }

    // Handles a single player's turn
    public static int takeTurn(Scanner scan, Random rand, int playerNumber) {
        int rolls = 0;
        int roll = 0;
        String choice;

        System.out.println("Player " + playerNumber + "'s turn.");

        while (rolls < 3) {
            roll = rand.nextInt(6) + 1;
            rolls++;

            System.out.println("Roll " + rolls + ": You rolled a " + roll);

            if (rolls < 3) {
                System.out.print("Do you want to re-roll? (y/n): ");
                choice = scan.next();

                if (!choice.equalsIgnoreCase("y")) {
                    break;
                }
            }
        }

        System.out.println("Turn ends with value: " + roll);
        return roll;
    }
}

