package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.RandomStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

public class EasyDifficulty extends AiDifficulty {

  public EasyDifficulty(PlayerMoveHistory playerMoveHistory) {
    super(playerMoveHistory);
  }

  @Override
  public void initializeStrategy(int currentRound) {
    setAiStrategy(new RandomStrategy()); // Always use RandomStrategy for Easy
  }
}
