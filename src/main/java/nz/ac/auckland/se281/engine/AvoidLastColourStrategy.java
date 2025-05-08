package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class AvoidLastColourStrategy implements Strategy {
  private AiMoveHistory aiMoveHistory;

  public AvoidLastColourStrategy(AiMoveHistory aiMoveHistory) {
    this.aiMoveHistory = aiMoveHistory;
  }

  @Override
  public Colour chooseColour() {
    // Avoid the last chosen colour by the AI
    Colour lastChosenColour = aiMoveHistory.getLastGuessedColourForAi();
    Colour newColour = Colour.getRandomColourForAi();

    // Ensure the new colour is different from the last chosen colour
    while (newColour == lastChosenColour) {
      newColour = Colour.getRandomColourForAi();
    }
    return newColour;
  }

  @Override
  public Colour guessColour() {
    return Colour.getRandomColourForAi();
  }
}
