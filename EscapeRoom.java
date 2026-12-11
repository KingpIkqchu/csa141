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
public class EscapeRoom
{

      // describe the game with brief welcome message
      // determine the size (length and width) a player must move to stay within the grid markings
      // Allow game commands:
      //    right, left, up, down: if you try to go off grid or bump into wall, score decreases
      //    jump over 1 space: you cannot jump over walls
      //    if you land on a trap, spring a trap to increase score: you must first check if there is a trap, if none exists, penalty
      //    pick up prize: score increases, if there is no prize, penalty
      //    help: display all possible commands
      //    end: reach the far right wall, score increase, game ends, if game ended without reaching far right wall, penalty
      //    replay: shows number of player steps and resets the board, you or another player can play the same board
      // Note that you must adjust the score with any method that returns a score
      // Optional: create a custom image for your player use the file player.png on disk
    
      /**** provided code:
      // set up the game
      boolean play = true;
      while (play)
      {
        // get user input and call game methods to play 
        play = false;
      }
      */

  public static void main(String[] args) 
  {      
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
    
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down", "r", "l", "u", "d",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {
      /* TODO: get all the commands working */
	  /* Your code here */
          /* TODO: get all the commands working */
      /* Your code here */
      System.out.print("Enter command (type 'help' or '?' for options): ");
      String rawInput = in.nextLine().trim().toLowerCase();

      if (rawInput.equals("help") || rawInput.equals("?")) {
        System.out.println("Commands:");
        System.out.println("  Move: right (r), left (l), up (u), down (d)");
        System.out.println("  Jump 1 space: jump / jr (right), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("  Actions: pickup (p), replay, quit (q), help (?)");
      } else if (rawInput.equals("right") || rawInput.equals("r")) {
        px += m;
        score += game.movePlayer(m, 0);
      } else if (rawInput.equals("left") || rawInput.equals("l")) {
        px -= m;
        score += game.movePlayer(-m, 0);
      } else if (rawInput.equals("up") || rawInput.equals("u")) {
        py -= m;
        score += game.movePlayer(0, -m);
      } else if (rawInput.equals("down") || rawInput.equals("d")) {
        py += m;
        score += game.movePlayer(0, m);
      } else if (rawInput.equals("jump") || rawInput.equals("jr")) {
        px += 2 * m;
        score += game.movePlayer(2 * m, 0);
      } else if (rawInput.equals("jumpleft") || rawInput.equals("jl")) {
        px -= 2 * m;
        score += game.movePlayer(-2 * m, 0);
      } else if (rawInput.equals("jumpup") || rawInput.equals("ju")) {
        py -= 2 * m;
        score += game.movePlayer(0, -2 * m);
      } else if (rawInput.equals("jumpdown") || rawInput.equals("jd")) {
        py += 2 * m;
        score += game.movePlayer(0, 2 * m);
      } else if (rawInput.equals("pickup") || rawInput.equals("p")) {
        score += game.pickupPrize();
      } else if (rawInput.equals("replay")) {
        System.out.println("Steps taken: " + game.getSteps());
        score += game.replay();
        px = 0;
        py = 0;
      } else if (rawInput.equals("quit") || rawInput.equals("q")) {
        play = false;
      }
        else{
          System.out.println("Use ? or 'help' for help");
        }

      // Spring a trap automatically when landing on one, or apply penalty if none exists
      if (play && (rawInput.equals("right") || rawInput.equals("r") ||
                   rawInput.equals("left") || rawInput.equals("l") ||
                   rawInput.equals("up") || rawInput.equals("u") ||
                   rawInput.equals("down") || rawInput.equals("d") ||
                   rawInput.equals("jump") || rawInput.equals("jr") ||
                   rawInput.equals("jumpleft") || rawInput.equals("jl") ||
                   rawInput.equals("jumpup") || rawInput.equals("ju") ||
                   rawInput.equals("jumpdown") || rawInput.equals("jd"))) {
        if (game.isTrap(px, py)) {
          score += game.springTrap(px, py);
        }
      }
      
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        