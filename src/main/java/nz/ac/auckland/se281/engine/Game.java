package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;

public class Game {
  public static String AI_NAME = "HAL-9000";
  public Difficulty difficulty;
  public int totalRounds;
  public int currentRound;
  public String namePlayer;

  public Game() {
    
  }

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    this.difficulty = difficulty;
    this.totalRounds = numRounds;
    this.currentRound = 1;
  }

  public void play() {
    if (currentRound <= totalRounds) {
      MessageCli.START_ROUND.printMessage(currentRound, totalRounds);
      String input;
      String[] playerInput;
      boolean validInput = false;
      while (!validInput) {
        MessageCli.ASK_HUMAN_INPUT.printMessage();
        input = Utils.scanner.nextLine();
        playerInput = input.split(" ");

        if (playerInput.length != 2) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        String playerColor = playerInput[0].toUpperCase();
        String guessColor = playerInput[1].toUpperCase();
        String playerColorLetter = String.valueOf(playerColor.charAt(0)).toUpperCase();
        String guessColorLetter = String.valueOf(guessColor.charAt(0)).toUpperCase();
        System.out.println(input);

        if (!"RGBY".contains(playerColorLetter) || !"RGBY".contains(guessColorLetter)) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        String playerColourFullString = playerColorLetter.replace("R", "RED").replace("G", "GREEN")
            .replace("B", "BLUE").replace("Y", "YELLOW");
        String guessColorFullString = guessColorLetter.replace("R", "RED").replace("G", "GREEN")
        .replace("B", "BLUE").replace("Y", "YELLOW");
        MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, playerColourFullString, guessColorFullString);
        validInput = true;
      }
      currentRound++;
    }
  }

  public void showStats() {}
}
