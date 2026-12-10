package it.univaq.model;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe concreta Recipe utilizzata per la creazione di oggetti di tipo Ricetta
 */
public class Recipe extends BaseRecipe {
    /**
     * Metodo costruttore della classe Recipe
     * 
     * @param title           il titolo della ricetta
     * @param description     la descrizione della ricetta
     * @param list            la lista degli ingredienti necessari
     * @param timePreparation il tempo per la preparazione della ricetta
     * @param timeToBeCooked  il tempo di cottura
     * @param numberPortions  il numero di porzioni
     * @param valutation      la valutazione della ricetta
     * @param difficulty      la difficoltà della ricetta
     * @param category        la categoria di piatto associato alla ricetta
     * @param steps           gli step di preparazione della ricetta
     * @throws InvalidInputException se almeno uno dei valori passati al costruttore non è valido
     */
    public Recipe(String title, String description, int timePreparation, int timeToBeCooked, int numberPortions,
            int valutation,
            Difficulty difficulty, PlateCategory category) throws InvalidInputException {
        super(title, description, timePreparation, timeToBeCooked, numberPortions, valutation, difficulty, category);
    }

}
