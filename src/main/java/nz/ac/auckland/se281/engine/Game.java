package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.tempFactory.AiRoundScore;
import nz.ac.auckland.se281.tempFactory.AiStrategy;
import nz.ac.auckland.se281.tempFactory.PlayerMoveHistory;
import nz.ac.auckland.se281.tempFactory.StrategyManager;

public class Game {
  // Constants, fields and variables defined here
  public static final String AI_NAME = "HAL-9000";
  private int totalRounds;
  private int currentRound;
  private String namePlayer;
  private Colour playerChosenColour;
  private Colour playerGuessColour;
  private Colour aiChosenColour;
  private Colour aiGuessColour;
  private AiStrategy aiStrategy; // AI strategy
  private int playerTotalScore;
  private int aiTotalScore;
  private PlayerMoveHistory playerMoveHistory; // AI move history
  private StrategyManager strategyManager;
  private AiRoundScore aiRoundScoreList; // AI round score
  private boolean gameStarted = false; // Flag to check if the game has started

  // Constructor for the Game class
  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    this.totalRounds = numRounds;
    this.currentRound = 0;
    this.playerTotalScore = 0;
    this.aiTotalScore = 0;
    this.gameStarted = true;
    this.playerMoveHistory = new PlayerMoveHistory();
    this.aiRoundScoreList = new AiRoundScore();
    this.strategyManager = new StrategyManager();

    // Use the factory to create the AI difficulty
    strategyManager.createDifficulty(difficulty, playerMoveHistory, aiRoundScoreList);
    strategyManager.updateStrategy(currentRound);
    aiStrategy = strategyManager.getCurrentStrategy();
  }

  public void play() {
    // Check if the game has been started
    if (currentRound == 0 && !gameStarted) {
      MessageCli.GAME_NOT_STARTED.printMessage(); // Error message for unstarted game
      return;
    }

    currentRound++;

    if (currentRound <= totalRounds) {
      MessageCli.START_ROUND.printMessage(currentRound, totalRounds);
      String input;
      String[] playerInput;
      boolean validInput = false;
      int playerRoundScore = 0;
      int aiRoundScore = 0;
      Colour powerColour = null; // Initialize powerColour to null

      while (!validInput) {
        MessageCli.ASK_HUMAN_INPUT.printMessage();
        input = Utils.scanner.nextLine().trim();
        playerInput = input.split(" ");

        List<String> playerInputList = new ArrayList<>(Arrays.asList(playerInput));
        playerInputList.removeIf(String::isEmpty);
        playerInput = playerInputList.toArray(new String[0]);

        if (playerInput.length != 2) {
          MessageCli.INVALID_HUMAN_INPUT.printMessage();
          continue;
        }

        // Set the strategy dynamically based on difficulty and round
        strategyManager.updateStrategy(currentRound);
        aiStrategy = strategyManager.getCurrentStrategy();

        // Use the Colour enum to validate and convert input
        playerChosenColour = Colour.fromInput(playerInput[0]);
        playerGuessColour = Colour.fromInput(playerInput[1]);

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

      // AI chooses a colour and makes a guess
      aiChosenColour = aiStrategy.chooseColour();
      aiGuessColour = aiStrategy.guessColour();

      // Print the move information using the Colour enum
      MessageCli.PRINT_INFO_MOVE.printMessage(AI_NAME, aiChosenColour.name(), aiGuessColour.name());
      MessageCli.PRINT_INFO_MOVE.printMessage(
          namePlayer, playerChosenColour.name(), playerGuessColour.name());

      playerMoveHistory.addPlayerMove(playerChosenColour.name() + " " + playerGuessColour.name());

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

      aiRoundScoreList.addAiRoundScore(aiRoundScore);

      // Print the outcome of the round
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(namePlayer, playerRoundScore);
      MessageCli.PRINT_OUTCOME_ROUND.printMessage(AI_NAME, aiRoundScore);

      // Check if the game has already ended
      if (currentRound == totalRounds) {
        showStats(); // Display the stats
        return;
      }
    }
  }

  public void showStats() {
    // Check if the game has been started
    if (currentRound == 0 && !gameStarted) {
      MessageCli.GAME_NOT_STARTED.printMessage(); // Error message for unstarted game
      return;
    }

    // Showing the stats during the game
    if (currentRound < totalRounds && gameStarted) {
      MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, playerTotalScore);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiTotalScore);
      return;
    }

    // Game has ended, show final stats
    if (currentRound == totalRounds) {
      MessageCli.PRINT_PLAYER_POINTS.printMessage(namePlayer, playerTotalScore);
      MessageCli.PRINT_PLAYER_POINTS.printMessage(AI_NAME, aiTotalScore);
      MessageCli.PRINT_END_GAME.printMessage();

      if (playerTotalScore > aiTotalScore) {
        MessageCli.PRINT_WINNER_GAME.printMessage(namePlayer);
      } else if (aiTotalScore > playerTotalScore) {
        MessageCli.PRINT_WINNER_GAME.printMessage(AI_NAME);
      } else {
        MessageCli.PRINT_TIE_GAME.printMessage();
      }
    }
  }
}
