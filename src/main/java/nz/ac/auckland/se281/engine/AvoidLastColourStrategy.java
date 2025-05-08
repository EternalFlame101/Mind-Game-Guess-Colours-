package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLastColourStrategy implements Strategy {
  private AiMoveHistory aiMoveHistory;

  public AvoidLastColourStrategy(AiMoveHistory aiMoveHistory) {
    this.aiMoveHistory = aiMoveHistory;
  }

  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    // Avoid the last chosen colour by the AI
    Colour lastGuessedColour = aiMoveHistory.getLastGuessedColourForAi();
    System.out.println("Last chosen colour: " + lastGuessedColour);
    Colour newGuessedColour = Colour.getRandomColourExcluding(lastGuessedColour);

    return newGuessedColour;
  }
}
