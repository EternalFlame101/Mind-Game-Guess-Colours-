package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  // Constants, fields and variables defined here
  public final static String AI_NAME = "HAL-9000";
  private Difficulty difficulty;
  private int totalRounds;
  private int currentRound;
  private String namePlayer;
  private Colour playerChosenColour;
  private Colour playerGuessColour;
  private Strategy strategy;
  private int playerTotalScore;
  private int aiTotalScore;
  private AiMoveHistory aiMoveHistory = new AiMoveHistory(); // AI move history

  public Game() {}

  // Constructor for the Game class
  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    this.difficulty = difficulty;
    this.totalRounds = numRounds;
    this.currentRound = 1;
    this.playerTotalScore = 0;
    this.aiTotalScore = 0;

    // Set the AI strategy based on the difficulty level
    if (difficulty == Difficulty.EASY) {
      strategy = new RandomStrategy();
    } else if (difficulty == Difficulty.MEDIUM) {
      strategy = new AvoidLastColourStrategy(aiMoveHistory);
    } else if (difficulty == Difficulty.HARD) {
      strategy = new LeastUsedColourStrategy();
    } else {
      MessageCli.INVALID_DIFFICULTY.printMessage();
    }
  }

  public void play() {
    if (currentRound <= totalRounds) {
      MessageCli.START_ROUND.printMessage(currentRound, totalRounds);
      String input;
      String[] playerInput;
      boolean validInput = false;
      Colour aiChosenColour = null;
      Colour aiGuessColour = null;
      int playerRoundScore = 0;
      int aiRoundScore = 0;
      Colour powerColour = null; // Initialize powerColour to null

      while (!validInput) {
        MessageCli.ASK_HUMAN_INPUT.printMessage();
        input = Utils.scanner.nextLine();
        playerInput = input.split(" ");

        if (playerInput.length != 2) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        // Use the Colour enum to validate and convert input
        playerChosenColour = Colour.fromInput(playerInput[0].trim());
        playerGuessColour = Colour.fromInput(playerInput[1].trim());

        if (playerChosenColour == null || playerGuessColour == null) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        if (currentRound % 3 == 0) {
          // Generate a random power colour for the round
          powerColour = Colour.getRandomColourForPowerColour();
          MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour.name());
        }
        validInput = true;
      }

      if (difficulty == Difficulty.EASY) {
        // AI chooses a colour and makes a guess
        aiChosenColour = Colour.getRandomColourForAi();
        aiGuessColour = Colour.getRandomColourForAi();
      } else if (difficulty == Difficulty.MEDIUM) {
        // AI chooses a colour and makes a guess
        if (currentRound < 2) {
          aiChosenColour = Colour.getRandomColourForAi();
          aiGuessColour = Colour.getRandomColourForAi();
        } else {
          aiChosenColour = Colour.getRandomColourForAi();
          aiGuessColour = strategy.guessColour();
        }
        aiMoveHistory.addAiMove(aiChosenColour.name() + " " + aiGuessColour.name());
      } else if (difficulty == Difficulty.HARD) {
        // AI chooses a colour and makes a guess
        aiChosenColour = Colour.getRandomColourForAi();
        aiGuessColour = Colour.getRandomColourForAi();
      }

      // Print the move information using the Colour enum
      MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiChosenColour.name(), aiGuessColour.name());
      MessageCli.PRINT_INFO_MOVE.printMessage(
          namePlayer, playerChosenColour.name(), playerGuessColour.name());

      aiMoveHistory.addAiMove(aiChosenColour.name() + " " + aiGuessColour.name());

      if (playerGuessColour == aiChosenColour) {
        playerTotalScore++;
        playerRoundScore = 1;
        if (currentRound % 3 == 0 && playerGuessColour == powerColour) {
          playerRoundScore += 2; // Bonus points for guessing the power colour
        }
      }

      if (aiGuessColour == playerChosenColour) {
        aiTotalScore++;
        aiRoundScore = 1;
        if (currentRound % 3 == 0 && aiGuessColour == powerColour) {
          aiRoundScore += 2; // Bonus points for guessing the power colour
        }
      }

      // Print the outcome of the round
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, playerRoundScore);
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, aiRoundScore);

      playerRoundScore = 0;
      aiRoundScore = 0;

      currentRound++;
    }
  }

  public void showStats() {}
}
