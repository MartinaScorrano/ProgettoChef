package it.univaq.model;

/**
 * Classe ItemoToBuy utilizzata per modellare l'elemento da acquistare
 * per una ricetta e in generale modella ciò che occorre comprare
 * all'interno di una ShoppingList
 */
public class ItemToBuy {
    public Ingredient ingredient;
    public double quantityToPurchase;
    public Measurement measure;
    public boolean purchased;

    /**
     * Metodo costruttore della classe ItemToBuy
     * 
     * @param ingredient         l'ingrediente da acquistare
     * @param quantityToPurchase la quantità da acquistare
     */
    public ItemToBuy(Ingredient ingredient, double quantityToPurchase, Measurement measure) {
        this.ingredient = ingredient;
        this.quantityToPurchase = quantityToPurchase;
        this.purchased = false;
        this.measure = measure;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof ItemToBuy))
            return false;
        ItemToBuy item = (ItemToBuy) obj;
        return this.ingredient.equals(item.getIngredient());
    }

    @Override
    public String toString() {
        return "C'è bisogno di acquistare " + quantityToPurchase +
                measure + "di " + ingredient
                + ". L'acquisto al momento risulta " + purchased;
    }

    /**
     * Metodo getter per l'ingrediente
     * 
     * @return l'ingrediente da acquistare
     */
    public Ingredient getIngredient() {
        return ingredient;
    }

    /**
     * Metodo getter per la quantità da acquistare
     * 
     * @return la quantità da acquistare
     */
    public double getQuantityToPurchase() {
        return quantityToPurchase;
    }

    /**
     * Metodo getter per lo stato dell'ingrediente(se acquistato o non acquistato)
     * 
     * @return lo stato dell'ingrediente(true se acquistato o false se non
     *         acquistato)
     */
    public boolean isPurchased() {
        return this.purchased;
    }

    /**
     * Metodo setter per impostare lo stato dell'acquisto
     * 
     * @param purchased lo stato dell'ingrediente
     */
    public void setPurchased(boolean purchased) {
        this.purchased = purchased;
    }

}
