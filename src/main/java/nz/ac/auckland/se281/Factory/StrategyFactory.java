package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;
import nz.ac.auckland.se281.cli.MessageCli;

public abstract class StrategyFactory {
  public static AiDifficulty createAiDifficulty(Difficulty difficulty, PlayerMoveHistory playerMoveHistory) {
    switch (difficulty) {
      case EASY:
        return new EasyDifficulty(playerMoveHistory);
      case MEDIUM:
        return new MediumDifficulty(playerMoveHistory);
      case HARD:
        return new HardDifficulty(playerMoveHistory);
      default:
        MessageCli.INVALID_DIFFICULTY.printMessage();
        return null;
    }
  }
}
