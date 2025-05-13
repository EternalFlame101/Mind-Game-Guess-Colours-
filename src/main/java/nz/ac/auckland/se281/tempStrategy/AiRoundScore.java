package nz.ac.auckland.se281.tempStrategy;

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
    System.out.println("Last AI round score: " + roundScores.get(roundScores.size() - 1));
    return roundScores.get(roundScores.size() - 1);
  }
}
