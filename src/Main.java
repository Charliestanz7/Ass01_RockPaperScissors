import java.util.Scanner;

public class Main  {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String play1 = "";
        String play2 = "";
        String character = "";
        boolean choose1 = false;
        boolean choose2 = false;
        boolean gameOn = false;

        do {
            do {
                System.out.println("Player 1, enter your move [RPS]: ");
                play1 = input.nextLine().toUpperCase();

                if (play1.equals("R") || play1.equals("P") || play1.equals("S")) {
                    choose1 = true;
                } else {
                    System.out.println("Invalid move [RPS]: " + play1);
                    System.out.println("Try again");
                }
            } while (!choose1);
            System.out.println("Player 1's move is: " + play1);
            do {
                System.out.println("Player 2, enter your move [RPS]: ");
                play2 = input.nextLine().toUpperCase();

                if (play2.equals("R") || play2.equals("P") || play2.equals("S")) {
                    choose2 = true;
                } else {
                    System.out.println("Invalid move [RPS]: " + play2);
                    System.out.println("Try again");
                }
            } while (!choose2);
            System.out.println("Player 2's move is: " + play2);
            if (play1.equals("R")) {
                if (play2.equals("R")) {
                    System.out.println("Rock vs Rock it's a tie");
                } else if (play2.equals("P")) {
                    System.out.println("Paper covers Rock, Player 2 WINS!");
                } else {
                    System.out.println("Rock smashes Scissors, Player 1 WINS!");
                }
            } else if (play1.equals("P")) {
                if (play2.equals("R")) {
                    System.out.println("Paper covers Rock, Player 1 WINS!");
                } else if (play2.equals("P")) {
                    System.out.println("Paper vs Paper it's a TIE!");
                } else {
                    System.out.println("Scissors cuts Paper, Player 2 WINS!");
                }
            } else {
                if (play2.equals("R")) {
                    System.out.println("Rock smashes Scissors, Player 2 WINS!");
                } else if (play2.equals("P")) {
                    System.out.println("Scissors cuts Paper, Player 1 WINS!");
                } else {
                    System.out.println("Scissors vs Scissors it's a TIE!");
                }
            }
            System.out.println("\nDo you want to play again Y/N: ");
            character = input.nextLine().toUpperCase();
            if  (character.equals("Y")) {
                gameOn = false;
                choose1 = false;
                choose2 = false;
            }
            else {
                gameOn = true;
            }
        } while (!gameOn);
    }
}