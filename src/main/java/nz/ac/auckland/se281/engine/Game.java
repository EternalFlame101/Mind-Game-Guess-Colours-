package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  // Constants, fields and variables defined here
  public static String AI_NAME = "HAL-9000";
  public Difficulty difficulty;
  public int totalRounds;
  public int currentRound;
  public String namePlayer;
  public Colour playerColor;
  public Colour guessColor;

  public Game() {}

  // Constructor for the Game class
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
        System.out.println(input);

        if (playerInput.length != 2) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        // Use the Colour enum to validate and convert input
        playerColor = Colour.fromInput(playerInput[0]);
        guessColor = Colour.fromInput(playerInput[1]);

        if (playerColor == null || guessColor == null) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        if (currentRound % 3 == 0) {
          // Generate a random power colour for the round
          Colour powerColour = Colour.getRandomColourForPowerColour();
          MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour.name());
        }

        // Print the move information using the Colour enum
        MessageCli.PRINT_INFO_MOVE.printMessage(namePlayer, playerColor.name(), guessColor.name());
        validInput = true;
      }
      currentRound++;
    }
  }

  public void showStats() {}
}
