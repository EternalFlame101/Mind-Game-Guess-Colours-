package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.AiStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

public abstract class AiDifficulty {
  protected AiStrategy aiStrategy;
  protected PlayerMoveHistory playerMoveHistory;

  public AiDifficulty(PlayerMoveHistory playerMoveHistory) {
    this.playerMoveHistory = playerMoveHistory;
  }

  public abstract void initializeStrategy(int currentRound);

  public void setAiStrategy(AiStrategy aiStrategy) {
    this.aiStrategy = aiStrategy;
  }

  public AiStrategy getAiStrategy() {
    return aiStrategy;
  }
}
