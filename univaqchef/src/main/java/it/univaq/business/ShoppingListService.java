package it.univaq.business;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import it.univaq.model.BaseRecipe;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.ItemToBuy;
import it.univaq.model.Measurement;
import it.univaq.model.ShoppingList;
import it.univaq.model.WeeklyPlan;

public class ShoppingListService {

    /**
     * ---------- COMMENTO REMINDER PER I TIPI ----------
     * piano.getPlan() -> Map<DayOfWeek, Map<Meal, List<BaseRecipe>>
     * piano.getPlan().get(day) -> Map<Meal, List<BaseRecipe>> (un DayOfWeek)
     * piano.getPlan().get(day).values() -> le LISTE delle ricette, per ogni pasto
     * una lista (Collection<List<BaseRecipe>>)
     */

    /**
     * Metodo ausiliario privato della classe per recuperare le ricette di un giorno
     * sia il metodo generateShoppingListPerDay che generateShoppingListPerWeek
     * hanno bisogno
     * di sapere le ricette presenti in un giorno della settimana quindi il codice è
     * stato unificato
     * @param piano
     * @param day
     * @return
     */
    private List<BaseRecipe> recipesOfTheDay(WeeklyPlan piano, DayOfWeek day) {
        List<BaseRecipe> ricette = new ArrayList<>();
        for (List<BaseRecipe> ricetteDelPasto : piano.getPlan().get(day).values()) {
            ricette.addAll(ricetteDelPasto);
        }
        return ricette;
    }

    /**
     * Metodo per generare una lista della spesa giornaliera
     * 
     * @param piano il piano settimanale da cui generare la lista
     * @param day   il giorno della settimana da cui generare la lista
     * @return la lista della spesa giornaliera;
     */
    public ShoppingList generateShoppingListPerDays(WeeklyPlan piano, List<DayOfWeek> days) {
        if (piano == null || days == null) {
            throw new IllegalArgumentException(
                    "Piano o giorno non valido");
        }
        ShoppingList shop=new ShoppingList(piano);
        if(days.size()>6){
            generateShoppingListPerWeek(piano);
        }
        else{
            List<BaseRecipe> ricette=new ArrayList<>();
        for(DayOfWeek day:days){
            ricette.addAll(recipesOfTheDay(piano,day));
        }
        for(BaseRecipe ricetta:ricette){
        for(IngredientRecipe ingredient:ricetta.getListIngredients()){
            Ingredient i=ingredient.getIngredient();
            double quantity=ingredient.getQuantity();
            Measurement m=ingredient.getIngredient().getMeasure();
            shop.addItemToBuy(new ItemToBuy(i,quantity,m));
                }
            }
        }
        return ingredientsTogether(shop);

        }

/**
 * Metodo per la generazione di liste della spesa per l'intera settimana del piano
 * @param piano il piano settimanale scelto da cui generare la lista 
 * @return la lista della spesa per l'intera settimana
 */
public ShoppingList generateShoppingListPerWeek(WeeklyPlan piano){
     if (piano == null) {
            throw new IllegalArgumentException(
                    "Piano non valido");
        }
    ShoppingList shop = new ShoppingList(piano);
    Set<DayOfWeek> daysInAWeek=piano.getPlan().keySet();
    List<BaseRecipe> recipes=new ArrayList<>();
    for(DayOfWeek day:daysInAWeek){
        recipes.addAll(recipesOfTheDay(piano,day));
}
for(BaseRecipe recipe:recipes){
        for(IngredientRecipe ingredient:recipe.getListIngredients()){
            Ingredient i=ingredient.getIngredient();
            double quantity=ingredient.getQuantity();
            Measurement m=ingredient.getIngredient().getMeasure();
            shop.addItemToBuy(new ItemToBuy(i,quantity,m));
                }
            }
            return ingredientsTogether(shop);
}
    
/**
 * Metodo che genera una nuova lista accorpando insieme gli ingredienti necessari
 * @param lista la lista da modificare
 * @return la nuova lista modificata
 */
public ShoppingList ingredientsTogether(ShoppingList lista){
    if (lista == null) {
            throw new IllegalArgumentException(
                "Lista non valida");
    } 
    
    ShoppingList listaModificata=new ShoppingList(lista.getWeeklyPlan());
    for(ItemToBuy item:lista.getShoppingList()){
        if(!(listaModificata.getShoppingList().contains(item))){
            listaModificata.getShoppingList().add(item);
        }
        for(ItemToBuy i:listaModificata.getShoppingList()){
            if(i.getIngredient().equals(item.getIngredient())){
                i.quantityToPurchase+=item.quantityToPurchase;
            }

        }
        
    }
    return listaModificata;
   
        }


    }

