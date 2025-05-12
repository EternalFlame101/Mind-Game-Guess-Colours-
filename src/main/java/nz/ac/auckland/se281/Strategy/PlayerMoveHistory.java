package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.model.Colour;
import java.util.ArrayList;
import java.util.List;

public class PlayerMoveHistory {
  private List<String> playerMoveHistory = new ArrayList<>();

  public void addPlayerMove(String move) {
    playerMoveHistory.add(move);
  }

  public Colour getLastChosenColourForPlayer() {
    if (playerMoveHistory.isEmpty()) {
      return null; // No moves made yet
    }
    String lastPlayerMove = playerMoveHistory.get(playerMoveHistory.size() - 1);
    lastPlayerMove = lastPlayerMove.split(" ")[0];
    Colour lastChosenPlayerColour = Colour.fromInput(lastPlayerMove);

    if (lastChosenPlayerColour == null) {
      return null; // Invalid colour input
    }
    return lastChosenPlayerColour;
  }
}
