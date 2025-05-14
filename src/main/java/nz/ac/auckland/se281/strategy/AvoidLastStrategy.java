package nz.ac.auckland.se281.strategy;

import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.storage.PlayerMoveHistory;

public class AvoidLastStrategy extends AiStrategy {
  private PlayerMoveHistory playerMoveHistory;

  public AvoidLastStrategy(PlayerMoveHistory playerMoveHistory) {
    this.playerMoveHistory = playerMoveHistory;
  }

  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    // Avoid the last chosen colour by the AI
    Colour lastGuessedColour = playerMoveHistory.getLastChosenColourForPlayer();
    Colour newGuessedColour = Colour.getRandomColourExcluding(lastGuessedColour);

    return newGuessedColour;
  }
}
