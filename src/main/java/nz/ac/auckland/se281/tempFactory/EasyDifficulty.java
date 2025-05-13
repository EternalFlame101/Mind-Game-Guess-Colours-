package nz.ac.auckland.se281.tempFactory;

import nz.ac.auckland.se281.tempFactory.RandomStrategy;

public class EasyDifficulty extends AiDifficulty {
  public EasyDifficulty() {
    super(null, null); // No need for PlayerMoveHistory or AiRoundScore in Easy difficulty
  }

  @Override
  public void initializeStrategy(int currentRound) {
    setAiStrategy(new RandomStrategy()); // Always use RandomStrategy for Easy
  }
}
