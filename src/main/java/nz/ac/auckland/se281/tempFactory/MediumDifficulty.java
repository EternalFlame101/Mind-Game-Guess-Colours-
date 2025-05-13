package nz.ac.auckland.se281.tempFactory;

import nz.ac.auckland.se281.tempFactory.AvoidLastStrategy;
import nz.ac.auckland.se281.tempFactory.PlayerMoveHistory;
import nz.ac.auckland.se281.tempFactory.RandomStrategy;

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
