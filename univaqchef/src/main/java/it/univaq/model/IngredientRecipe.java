package it.univaq.model;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe IngredientRecipe utilizzata per modellare l'oggetto ingrediente
 * appartenente ad una ricetta
 */
public class IngredientRecipe {
    private final Ingredient ingredient;
    private double quantity;

    /**
     * Costruttore che istanzia un ingrediente nel contesto di una ricetta
     * ha un Ingrediente e una quantità
     * 
     * @param ingredient
     * @param quantity
     * @throws InvalidInputException
     */
    public IngredientRecipe(Ingredient ingredient, double quantity) throws InvalidInputException {
        if (ingredient == null) { throw new InvalidInputException("L'ingrediente non può essere vuoto."); }
        this.ingredient = ingredient; 
        setQuantity(quantity);
    }

    /**
     * Getter per l'ingrediente nel contesto di una ricetta
     * 
     * @return
     */
    public Ingredient getIngredient() {
        return this.ingredient;
    }

    /**
     * Getter per la quantità relativa ad un ingrediente relativo ad una ricetta
     * 
     * @return
     */
    public double getQuantity() {
        return this.quantity;
    }

    /**
     * Metodo setter che setta la quantità di un ingrediente nel contesto
     * di una ricetta, usato anche nel costruttore
     * 
     * @param quantity
     * @throws InvalidInputException
     */
    public void setQuantity(double quantity) throws InvalidInputException {
        if (quantity <= 0) {
            throw new InvalidInputException("Attenzione! Non puoi inserire una quantità nulla o negativa","quantity");
        }
        this.quantity = quantity;
    }

    // /**
    // * Metodo getter per la qauntità di un ingrediente
    // *
    // * @return la quantià necessaria di un certo ingrediente
    // */
    // public Map<Double, Measurement> getQuantity() {
    // return quantity;
    // }

}
