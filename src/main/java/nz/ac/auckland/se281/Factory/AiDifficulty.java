package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.AiRoundScore;
import nz.ac.auckland.se281.Strategy.AiStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

public abstract class AiDifficulty {
  protected AiStrategy aiStrategy;
  protected PlayerMoveHistory playerMoveHistory;
  protected AiRoundScore aiRoundScoreList;

  public AiDifficulty(PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    this.playerMoveHistory = playerMoveHistory;
    this.aiRoundScoreList = aiRoundScoreList;
  }

  public abstract void initializeStrategy(int currentRound);

  public void setAiStrategy(AiStrategy aiStrategy) {
    this.aiStrategy = aiStrategy;
  }

  public AiStrategy getAiStrategy() {
    return aiStrategy;
  }
}
