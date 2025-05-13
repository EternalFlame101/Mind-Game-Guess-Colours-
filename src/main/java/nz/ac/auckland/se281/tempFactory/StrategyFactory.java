package nz.ac.auckland.se281.tempFactory;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.tempFactory.AiRoundScore;
import nz.ac.auckland.se281.tempFactory.PlayerMoveHistory;

public class StrategyFactory {
  public static AiDifficulty createAiDifficulty(
      Difficulty difficulty, PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    switch (difficulty) {
      case EASY:
        return new EasyDifficulty(); // Easy difficulty uses random strategy
      case MEDIUM:
        return new MediumDifficulty(
            playerMoveHistory); // Medium difficulty uses Random and AvoidLast strategies
      case HARD:
        return new HardDifficulty(
            playerMoveHistory, aiRoundScoreList); // Hard difficulty uses All 3 stategies
      default:
        return null;
    }
  }
}
