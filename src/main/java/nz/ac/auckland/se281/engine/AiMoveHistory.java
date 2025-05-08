package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;
import java.util.ArrayList;
import java.util.List;

public class AiMoveHistory {
  private List<String> aiMoveHistory = new ArrayList<>();

  public void addAiMove(String move) {
    if (!(move == null || move.isEmpty())) {
      aiMoveHistory.add(move);
    }
  }

  public Colour getLastGuessedColourForAi() {
    if (aiMoveHistory.isEmpty()) {
      return null; // No moves made yet
    }
    String lastMove = aiMoveHistory.get(aiMoveHistory.size() - 1);
    lastMove = lastMove.split(" ")[1];
    Colour lastGuessedColour = Colour.fromInput(lastMove);

    if (lastGuessedColour == null) {
      return null; // Invalid colour input
    }
    return lastGuessedColour;
  }
}
