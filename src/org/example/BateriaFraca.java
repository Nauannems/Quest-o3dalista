package org.example;

public class BateriaFraca extends RuntimeException {
  public BateriaFraca(String message) {
    super(message);
  }
}
