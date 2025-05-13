package nz.ac.auckland.se281.tempStrategy;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy extends AiStrategy {
  @Override
  public Colour chooseColour() {
    return Colour.getRandomColourForAi();
  }

  @Override
  public Colour guessColour() {
    return Colour.getRandomColourForAi();
  }
}
