package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;

public class Game {
  public static String AI_NAME = "HAL-9000";
  public Difficulty difficulty;
  public int totalRounds;
  public int currentRound;

  public Game() {
    
  }

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);
    this.difficulty = difficulty;
    this.totalRounds = numRounds;
    this.currentRound = 1;
  }

  public void play() {
    if (currentRound <= totalRounds) {
      MessageCli.START_ROUND.printMessage(currentRound, totalRounds);
      MessageCli.ASK_HUMAN_INPUT.printMessage();
      String[] playerInput = new String[2];
      currentRound++;
    }
  }

  public void showStats() {}
}
