package nz.ac.auckland.se281.factory;

import nz.ac.auckland.se281.strategy.AvoidLastStrategy;
import nz.ac.auckland.se281.strategy.PlayerMoveHistory;
import nz.ac.auckland.se281.strategy.RandomStrategy;

public class MediumDifficulty extends AiDifficulty {
  public MediumDifficulty(PlayerMoveHistory playerMoveHistory) {
    super(playerMoveHistory, null);
  }

  @Override
  public void initializeStrategy(int currentRound) {
    if (currentRound < 2) {
      setAiStrategy(new RandomStrategy()); // Use RandomStrategy for the first round
    } else {
      setAiStrategy(new AvoidLastStrategy(playerMoveHistory)); // Switch to AvoidLastStrategy
    }
  }
}
