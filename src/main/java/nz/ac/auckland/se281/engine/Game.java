package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.Strategy.AiRoundScore;
import nz.ac.auckland.se281.Strategy.AiStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;
import nz.ac.auckland.se281.Strategy.StrategyManager;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  // Constants, fields and variables defined here
  public static final String AI_NAME = "HAL-9000";
  private Difficulty difficulty;
  private int totalRounds;
  private int currentRound;
  private String namePlayer;
  private Colour playerChosenColour;
  private Colour playerGuessColour;
  private AiStrategy aiStrategy; // AI strategy
  private int playerTotalScore;
  private int aiTotalScore;
  private PlayerMoveHistory playerMoveHistory; // AI move history
  private StrategyManager strategyManager;
  private AiRoundScore aiRoundScoreList; // AI round score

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
    this.playerMoveHistory = new PlayerMoveHistory();
    this.aiRoundScoreList = new AiRoundScore();
    this.strategyManager = new StrategyManager();

    // Use the factory to create the AI difficulty
    strategyManager.setStrategy(difficulty, currentRound, playerMoveHistory, aiRoundScoreList);
    aiStrategy = strategyManager.getCurrentStrategy();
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

        // Set the strategy dynamically based on difficulty and round
        strategyManager.setStrategy(difficulty, currentRound, playerMoveHistory, aiRoundScoreList);
        aiStrategy = strategyManager.getCurrentStrategy();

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

      playerRoundScore = 0;
      aiRoundScore = 0;

      currentRound++;
    }
  }

  public void showStats() {}

  public void setAiStrategy(AiStrategy aiStrategy) {
    this.aiStrategy = aiStrategy;
  }

  public AiStrategy getAiStrategy() {
    return aiStrategy;
  }
}
