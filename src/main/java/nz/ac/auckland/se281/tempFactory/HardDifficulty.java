package nz.ac.auckland.se281.tempFactory;

import nz.ac.auckland.se281.tempFactory.AiRoundScore;
import nz.ac.auckland.se281.tempFactory.AvoidLastStrategy;
import nz.ac.auckland.se281.tempFactory.LeastUsedStrategy;
import nz.ac.auckland.se281.tempFactory.PlayerMoveHistory;
import nz.ac.auckland.se281.tempFactory.RandomStrategy;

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
