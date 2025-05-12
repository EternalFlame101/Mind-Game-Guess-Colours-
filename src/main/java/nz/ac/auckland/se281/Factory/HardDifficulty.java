package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Strategy.AiRoundScore;
import nz.ac.auckland.se281.Strategy.AiStrategy;
import nz.ac.auckland.se281.Strategy.AvoidLastStrategy;
import nz.ac.auckland.se281.Strategy.LeastUsedStrategy;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;
import nz.ac.auckland.se281.Strategy.RandomStrategy;

public class HardDifficulty extends AiDifficulty {
  public HardDifficulty(PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    super(playerMoveHistory, aiRoundScoreList);
  }

  @Override
  public void initializeStrategy(int currentRound) {
    if (currentRound <= 2) {
      setAiStrategy(new RandomStrategy()); // Use RandomStrategy for the first 2 rounds
    } else if (currentRound == 3) {
      setAiStrategy(new LeastUsedStrategy(playerMoveHistory)); // Switch to LeastUsedStrategy
    } else {
      if (aiRoundScoreList.getLastAiRoundScore() == 0) {
        if (aiStrategy instanceof AvoidLastStrategy) {
          setAiStrategy(new LeastUsedStrategy(playerMoveHistory)); // Switch to LeastUsedStrategy
        } else if (aiStrategy instanceof LeastUsedStrategy) {
          setAiStrategy(new AvoidLastStrategy(playerMoveHistory)); // Switch to AvoidLastStrategy
        }
      }
    }
  }
}
