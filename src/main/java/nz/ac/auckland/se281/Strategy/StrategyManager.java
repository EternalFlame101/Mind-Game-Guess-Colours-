package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.Factory.AiDifficulty;
import nz.ac.auckland.se281.Factory.StrategyFactory;
import nz.ac.auckland.se281.Main.Difficulty;

public class StrategyManager {
  private AiDifficulty currentDifficulty;

  public void setStrategy(
      Difficulty difficulty, int currentRound, PlayerMoveHistory playerMoveHistory) {
    currentDifficulty = StrategyFactory.createAiDifficulty(difficulty, playerMoveHistory);
    currentDifficulty.initializeStrategy(currentRound);
  }

  public AiStrategy getCurrentStrategy() {
    return currentDifficulty.getAiStrategy();
  }
}
