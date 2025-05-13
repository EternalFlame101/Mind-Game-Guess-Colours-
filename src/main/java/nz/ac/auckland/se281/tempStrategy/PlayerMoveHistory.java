package nz.ac.auckland.se281.tempStrategy;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class PlayerMoveHistory {
  private List<String> playerMoveHistory;

  public PlayerMoveHistory() {
    this.playerMoveHistory = new ArrayList<>();
  }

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

  public Colour getPlayerLeastChosenColour() {
    int countRed = 0;
    int countGreen = 0;
    int countBlue = 0;
    int countYellow = 0;

    for (String move : playerMoveHistory) {
      Colour colour = Colour.fromInput(move.split(" ")[0]);
      if (colour == Colour.RED) {
        countRed++;
      } else if (colour == Colour.GREEN) {
        countGreen++;
      } else if (colour == Colour.BLUE) {
        countBlue++;
      } else if (colour == Colour.YELLOW) {
        countYellow++;
      }
    }

    System.out.println("Red: " + countRed);
    System.out.println("Green: " + countGreen);
    System.out.println("Blue: " + countBlue);
    System.out.println("Yellow: " + countYellow);

    // Find the least chosen colour
    // If all colours are equally chosen, return the highest priority colour
    // (Red > Green > Blue > Yellow)
    // return the Colour based on the above logic

    if (countRed <= countGreen && countRed <= countBlue && countRed <= countYellow) {
      return Colour.RED;
    } else if (countGreen <= countRed && countGreen <= countBlue && countGreen <= countYellow) {
      return Colour.GREEN;
    } else if (countBlue <= countRed && countBlue <= countGreen && countBlue <= countYellow) {
      return Colour.BLUE;
    } else {
      return Colour.YELLOW;
    }
  }
}
