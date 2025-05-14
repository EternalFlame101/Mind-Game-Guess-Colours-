package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.storage.PlayerMoveHistory;

public class LeastUsedStrategy extends AiStrategy {
  private PlayerMoveHistory playerMoveHistory;

  public LeastUsedStrategy(PlayerMoveHistory playerMoveHistory) {
    this.playerMoveHistory = playerMoveHistory;
  }

  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    // Get the least used colour from the player's history
    Colour leastUsedColour = playerMoveHistory.getPlayerLeastChosenColour();
    return leastUsedColour;
  }
}
