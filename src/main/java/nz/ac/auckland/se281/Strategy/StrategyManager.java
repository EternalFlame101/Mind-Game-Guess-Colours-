package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.Factory.AiDifficulty;
import nz.ac.auckland.se281.Factory.StrategyFactory;
import nz.ac.auckland.se281.Main.Difficulty;

public class StrategyManager {
  private AiDifficulty currentDifficulty;

  public void createDifficulty(
      Difficulty difficulty, PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    currentDifficulty =
        StrategyFactory.createAiDifficulty(difficulty, playerMoveHistory, aiRoundScoreList);
  }

  public void updateStrategy(int currentRound) {
    currentDifficulty.initializeStrategy(currentRound);
  }

  public AiStrategy getCurrentStrategy() {
    return currentDifficulty.getAiStrategy();
  }
}
