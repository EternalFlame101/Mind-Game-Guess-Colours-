package nz.ac.auckland.se281.tempStrategy;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.factory.AiDifficulty;
import nz.ac.auckland.se281.factory.StrategyFactory;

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
