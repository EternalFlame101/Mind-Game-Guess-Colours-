package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsedColourStrategy implements AiStrategy, AiDifficulty {
  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    return Colour.getRandomColourForAi();
  }
}
