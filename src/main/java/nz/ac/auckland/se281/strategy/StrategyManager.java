package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.factory.AiDifficulty;
import nz.ac.auckland.se281.factory.DifficultlyFactory;
import nz.ac.auckland.se281.storage.AiRoundScore;
import nz.ac.auckland.se281.storage.PlayerMoveHistory;

public class StrategyManager {
  private AiDifficulty currentDifficulty;

  public void createDifficulty(
      Difficulty difficulty, PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    currentDifficulty =
        DifficultlyFactory.createAiDifficulty(difficulty, playerMoveHistory, aiRoundScoreList);
  }

  public void updateStrategy(int currentRound) {
    currentDifficulty.initializeStrategy(currentRound);
  }

  public AiStrategy getCurrentStrategy() {
    return currentDifficulty.getAiStrategy();
  }
}
