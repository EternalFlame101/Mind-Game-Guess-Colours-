package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements AiStrategy {
  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    return Colour.getRandomColourForAi();
  }
}
