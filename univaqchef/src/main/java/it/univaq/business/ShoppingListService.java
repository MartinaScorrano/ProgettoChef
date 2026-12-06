package it.univaq.business;

import java.time.DayOfWeek;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import it.univaq.model.BaseRecipe;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.ItemToBuy;
import it.univaq.model.Meal;
import it.univaq.model.Measurement;
import it.univaq.model.ShoppingList;
import it.univaq.model.WeeklyPlan;

public class ShoppingListService {
    /**
     * Metodo per generare una lista della spesa giornaliera
     * 
     * @param piano il piano settimanale da cui generare la lista
     * @param day   il giorno della settimana da cui generare la lista
     * @return la lista della spesa giornaliera;
     */
    public ShoppingList generateShoppingListPerDay(WeeklyPlan piano, DayOfWeek day) {
        if (piano == null || day == null) {
            throw new IllegalArgumentException(
                    "Piano o giorno non valido");
        }
        ShoppingList shop = new ShoppingList(piano);
        Map<Meal, List<BaseRecipe>> mappa = new TreeMap<>(piano.getPlan().get(day));
        for (List<BaseRecipe> listaRicette : mappa.values()) {
            for (BaseRecipe b : listaRicette) {
                for (IngredientRecipe ingredientRecipe : b.getListIngredients()) {
                    for (Map.Entry<Double, Measurement> entry : ingredient.quantity.entrySet()) {
                        double quantita = entry.getKey();
                        Measurement misura = entry.getValue();
                        ItemToBuy item = new ItemToBuy(ingredientRecipe.getIngredient(), quantita, misura);
                        shop.getShoppingList().add(item);
                    }
                }
            }
        }
        return ingredientsTogether(shop);
    }

    /**
     * Metodo per la generazione di liste della spesa per l'intera settimana del
     * piano
     * 
     * @param piano il piano settimanale scelto da cui generare la lista
     * @return la lista della spesa per l'intera settimana
     */
    public ShoppingList generateShoppingListPerWeek(WeeklyPlan piano) {
        if (piano == null) {
            throw new IllegalArgumentException(
                    "Piano non valido");
        }
        ShoppingList shop = new ShoppingList(piano);
        for (Map<Meal, List<BaseRecipe>> mappaRicette : piano.getPlan().values()) {
            for (List<BaseRecipe> listaRicette : mappaRicette.values()) {
                for (BaseRecipe b : listaRicette) {
                    for (IngredientRecipe ingredientRecipe : b.getListIngredients()) {
                        for (Map.Entry<Double, Measurement> entry : ingredient.quantity.entrySet()) {
                            double quantita = entry.getKey();
                            Measurement misura = entry.getValue();
                            ItemToBuy item = new ItemToBuy(ingredientRecipe.getIngredient(), quantita, misura);
                            shop.getShoppingList().add(item);
                        }
                    }
                }
            }
        }
        return ingredientsTogether(shop);
    }

    /**
     * Metodo che genera una nuova lista accorpando insieme gli ingredienti
     * necessari
     * 
     * @param lista la lista da modificare
     * @return la nuova lista modificata
     */
    public ShoppingList ingredientsTogether(ShoppingList lista) {
        if (lista == null) {
            throw new IllegalArgumentException(
                    "Lista non valida");
        }
        ShoppingList listaModificata = new ShoppingList(lista.getWeeklyPlan());
        for (ItemToBuy item : lista.getShoppingList()) {
            if (!(listaModificata.getShoppingList().contains(item))) {
                listaModificata.getShoppingList().add(item);
            }
            for (ItemToBuy i : listaModificata.getShoppingList()) {
                if (i.getIngredient().equals(item.getIngredient())) {
                    i.quantityToPurchase += item.quantityToPurchase;
                }
            }
        }
        return listaModificata;
    }

    private ShoppingList generateShoppingList(WeeklyPlan piano, List<BaseRecipe> ricette){
        Map<Ingredient, Double> ingredientiListaDellaSpesa = new HashMap<>();
        for(BaseRecipe ricetta : ricette){
            for(IngredientRecipe voce : ricetta.getListIngredients()){
                ingredientiListaDellaSpesa.put(, null);
            }
        }
        ShoppingList listaDellaSpesa = new ShoppingList(piano);
        for (Map.Entry<Ingredient, Double> entry : ingredientiListaDellaSpesa.entrySet()  ){
            ItemToBuy itemDaAggiungere = new ItemToBuy(entry.getKey(), entry.getValue(), entry.getKey().getMeasure());
            listaDellaSpesa.getShoppingList().add(itemDaAggiungere);
        }
        return listaDellaSpesa;
    }

}
