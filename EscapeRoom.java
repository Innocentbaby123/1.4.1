
/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom {

  // describe the game with brief welcome message
  // determine the size (length and width) a player must move to stay within the
  // grid markings
  // Allow game commands:
  // right, left, up, down: if you try to go off grid or bump into wall, score
  // decreases
  // jump over 1 space: you cannot jump over walls
  // if you land on a trap, spring a trap to increase score: you must first check
  // if there is a trap, if none exists, penalty
  // pick up prize: score increases, if there is no prize, penalty
  // help: display all possible commands
  // end: reach the far right wall, score increase, game ends, if game ended
  // without reaching far right wall, penalty
  // replay: shows number of player steps and resets the board, you or another
  // player can play the same board
  // Note that you must adjust the score with any method that returns a score
  // Optional: create a custom image for your player use the file player.png on
  // disk

  /****
   * provided code:
   * // set up the game
   * boolean play = true;
   * while (play)
   * {
   * // get user input and call game methods to play
   * play = false;
   * }
   */

  public static void main(String[] args) {
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");

    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60;
    // individual player moves
    int px = 0;
    int py = 0;

    int score = 1;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
        "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
        "pickup", "p", "quit", "q", "help", "?" };

    // set up game
    boolean play = true;
    while (play) {
      /* TODO: get all the commands working */
      /* Your code here */
      String choice = UserInput.getLine().trim().toLowerCase();
      System.out.println("Score: " + score);
      if (choice.equals("right") || choice.equals("r")) {
        if (game.isTrap(m, 0)) {
          score += game.springTrap(m, 0);
        }
        score += game.movePlayer(m, 0);
        score++;
      } else if (choice.equals("left") || choice.equals("l")) {
        if (game.isTrap(-m, 0)) {
          score += game.springTrap(-m, 0);
        }
        score += game.movePlayer(-m, 0);
        score++;
      } else if (choice.equals("down") || choice.equals("d")) {
        if (game.isTrap(0, m)) {
          score += game.springTrap(0, m);
        }
        score += game.movePlayer(0, m);
        score++;
      } else if (choice.equals("up") || choice.equals("u")) {
        if (game.isTrap(0, -m)) {
          score += game.springTrap(0, -m);
        }
        score += game.movePlayer(0, -m);
        score++;

      } else if (choice.equals("jump") || choice.equals("jr")) {
        if (game.isTrap(2 * m, 0)) {
          score += game.springTrap(2 * m, 0);
        }
        score += game.movePlayer(2 * m, 0);
        score++;
      } else if (choice.equals("jumpleft") || choice.equals("jl")) {
        if (game.isTrap(-2 * m, 0)) {
          score += game.springTrap(-2 * m, 0);
        }
        score += game.movePlayer(-2 * m, 0);
        score++;
      } else if (choice.equals("jumpup") || choice.equals("ju")) {
        if (game.isTrap(0, -2 * m)) {
          score += game.springTrap(0, -2 * m);
        }
        score += game.movePlayer(0, -2 * m);
        score++;
      } else if (choice.equals("jumpdown") || choice.equals("jd")) {
        if (game.isTrap(0, 2 * m)) {
          score += game.springTrap(0, 2 * m);
        }
        score += game.movePlayer(0, 2 * m);
        score++;
        // Rohan wrote pickup prize condiitonal
      } else if (choice.equals("pickup") || choice.equals("p")) {
        score += game.pickupPrize();
        System.out.println("Score: " + score);
        // Rohan wrote help conditional
      } else if (choice.equals("help") || choice.equals("?")) {
        System.out.println("Commands: right (r), left (l), up (u), down (d),");
        System.out.println("jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd),");
        System.out.println("pickup (p), help (?), quit (q)");
        System.out.println("Your current score: " + score);
        // Rohan wrote quit conditional
      } else if (choice.equals("quit") || choice.equals("q")) {
        play = false;
      }
      // Rohan wrote minus point on wrong line condiitonal
      else {
        System.out.println("Invalid command. Type help for a list of commands. (- 1 point)");
        score -= 2;
        System.out.println("Score: " + score);
      }

    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
