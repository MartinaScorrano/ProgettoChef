package it.univaq.exceptions;

/**
 * Da controllare se vogliamo farla estendere da Exception o RuntimeException
 * InvalidRecipeException
 */
public class InvalidRecipeException extends InvalidInputException {
    public InvalidRecipeException(String message) {
        super(message);
    }
}
