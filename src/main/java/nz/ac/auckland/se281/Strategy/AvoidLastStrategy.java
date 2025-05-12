package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy implements AiStrategy {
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
    System.out.println("Last chosen colour: " + lastGuessedColour);
    Colour newGuessedColour = Colour.getRandomColourExcluding(lastGuessedColour);

    return newGuessedColour;
  }
}
