package nz.ac.auckland.se281.tempFactory;

import nz.ac.auckland.se281.tempFactory.AiRoundScore;
import nz.ac.auckland.se281.tempFactory.AiStrategy;
import nz.ac.auckland.se281.tempFactory.PlayerMoveHistory;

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
