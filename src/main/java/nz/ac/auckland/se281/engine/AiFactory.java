package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main;
import nz.ac.auckland.se281.cli.MessageCli;

public class AiFactory {
  public static AiStrategy createAiStrategy(Main.Difficulty difficulty, PlayerMoveHistory playerMoveHistory) {
    switch (difficulty) {
      case EASY:
        return new RandomStrategy();
      case MEDIUM:
        return new AvoidLastColourStrategy(playerMoveHistory);
      case HARD:
        return new LeastUsedColourStrategy();
      default:
        MessageCli.INVALID_DIFFICULTY.printMessage();
    }
    return null;
  }
}
