package nz.ac.auckland.se281.Factory;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.Strategy.AiRoundScore;
import nz.ac.auckland.se281.Strategy.PlayerMoveHistory;

public abstract class StrategyFactory {
  public static AiDifficulty createAiDifficulty(
      Difficulty difficulty, PlayerMoveHistory playerMoveHistory, AiRoundScore aiRoundScoreList) {
    switch (difficulty) {
      case EASY:
        return new EasyDifficulty();
      case MEDIUM:
        return new MediumDifficulty(playerMoveHistory);
      case HARD:
        return new HardDifficulty(playerMoveHistory, aiRoundScoreList);
      default:
        return null;
    }
  }
}
