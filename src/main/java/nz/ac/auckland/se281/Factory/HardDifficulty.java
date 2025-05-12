package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.LeastUsedStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

public class HardDifficulty extends AiDifficulty {

  public HardDifficulty(PlayerMoveHistory playerMoveHistory) {
    super(playerMoveHistory);
  }

  @Override
  public void initializeStrategy(int currentRound) {
    setAiStrategy(new LeastUsedStrategy()); // Always use LeastUsedStrategy for Hard
  }
}