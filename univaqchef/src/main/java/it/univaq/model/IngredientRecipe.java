package it.univaq.model;

import java.util.Map;
import java.util.TreeMap;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe IngredientRecipe utilizzata per modellare l'oggetto ingrediente
 * appartenente ad una ricetta
 */
public class IngredientRecipe {
    public Ingredient ingredient;
    public double quantity;

    /**
     * Metodo costruttore della classe IngredientRecipe
     * 
     * @param name      il nome dell'ingrediente
     * @param measure   l'unità di misura dell'ingrediente
     * @param calories  le calorie dell'ingrediente
     * @param category  la categoria dell'ingrediente
     * @param allergies le allergie legate all'ingrediente
     * @param quantity  la quantità di ingrediente con l'unità di misura
     */
    public IngredientRecipe(Ingredient ingredient, double quantity) throws InvalidInputException {
        this.ingredient = ingredient;
        setIngredientRecipeQUantity(quantity);
    }

    /**
     * Getter per l'ingrediente nel contesto di una ricetta
     * 
     * @return
     */
    public Ingredient getIngredientRecipe() {
        return this.ingredient;
    }

    /**
     * Getter per la quantità relativa ad un ingrediente relativo ad una ricetta
     * 
     * @return
     */
    public double getIngredientQuantity() {
        return this.quantity;
    }

    /**
     * Metodo setter che setta la quantità di un ingrediente nel contesto
     * di una ricetta, usato anche nel costruttore
     * 
     * @param quantity
     * @throws InvalidInputException
     */
    public void setIngredientRecipeQUantity(double quantity) throws InvalidInputException {
        if (quantity <= 0) {
            throw new InvalidInputException("Attenzione! Non puoi inserire una quantità nulla o negativa");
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
