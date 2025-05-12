package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.model.Colour;

public abstract class AiStrategy {
  public abstract Colour chooseColour();

  public abstract Colour guessColour();
}
