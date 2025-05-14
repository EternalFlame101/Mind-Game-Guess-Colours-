package nz.ac.auckland.se281.storage;

import java.util.ArrayList;
import java.util.List;

public class AiRoundScore {
  private List<Integer> roundScores;

  public AiRoundScore() {
    this.roundScores = new ArrayList<>();
  }

  public void addAiRoundScore(int score) {
    this.roundScores.add(score);
  }

  public int getLastAiRoundScore() {
    return roundScores.get(roundScores.size() - 1);
  }
}
