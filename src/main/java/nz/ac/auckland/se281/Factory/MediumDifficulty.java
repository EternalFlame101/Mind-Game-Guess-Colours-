package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.AvoidLastStrategy;
import nz.ac.auckland.se281.Strategy.RandomStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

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