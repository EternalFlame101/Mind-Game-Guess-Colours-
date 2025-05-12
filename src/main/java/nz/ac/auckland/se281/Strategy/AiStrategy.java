package nz.ac.auckland.se281.Strategy;

import nz.ac.auckland.se281.model.Colour;

public interface AiStrategy {
  Colour chooseColour();

  Colour guessColour();
}
