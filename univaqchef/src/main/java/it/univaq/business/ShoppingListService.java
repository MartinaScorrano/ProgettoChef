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
     * @param plan il piano specificato 
     * @param day il giorno di cui si vogliono conoscere le ricette
     * @return
     */
    private List<BaseRecipe> recipesOfTheDay(WeeklyPlan plan, DayOfWeek day) {
        List<BaseRecipe> recipe = new ArrayList<>();
        for (List<BaseRecipe> recipeOfTheMeal : plan.getPlan().get(day).values()) {
            recipe.addAll(recipeOfTheMeal);
        }
        return recipe;
    }

    /**
     * Metodo per generare una lista della spesa giornaliera o pr un certo numero di giorni
     * specificati dall'utente(max 6 giorni)
     * 
     * @param plan il piano settimanale da cui generare la lista
     * @param day   la lista dei giorni da cui viene generata la lista
     * @return la lista della spesa giornaliera;
     */
    public ShoppingList generateShoppingListPerDays(WeeklyPlan plan, List<DayOfWeek> days) {
        if (plan == null || days == null) {
            throw new IllegalArgumentException(
                    "Piano o giorno non valido");
        }
        ShoppingList shop=new ShoppingList(plan);
        if(days.size()>6){
            generateShoppingListPerWeek(plan);
        }
        else{
            List<BaseRecipe> recipes=new ArrayList<>();
        for(DayOfWeek day:days){
            recipes.addAll(recipesOfTheDay(plan,day));
        }
        for(BaseRecipe recipe:recipes){
        for(IngredientRecipe ingredient:recipe.getListIngredients()){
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
 * @param plan il piano settimanale scelto da cui generare la lista 
 * @return la lista della spesa per l'intera settimana
 */
public ShoppingList generateShoppingListPerWeek(WeeklyPlan plan){
     if (plan == null) {
            throw new IllegalArgumentException(
                    "Piano non valido");
        }
    ShoppingList shop = new ShoppingList(plan);
    Set<DayOfWeek> daysInAWeek=plan.getPlan().keySet();
    List<BaseRecipe> recipes=new ArrayList<>();
    for(DayOfWeek day:daysInAWeek){
        recipes.addAll(recipesOfTheDay(plan,day));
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
 * @param list la lista da modificare
 * @return la nuova lista modificata
 */
public ShoppingList ingredientsTogether(ShoppingList list){
    if (list == null) {
            throw new IllegalArgumentException(
                "Lista non valida");
    } 
    
    ShoppingList listModified=new ShoppingList(list.getWeeklyPlan());
    for(ItemToBuy item:list.getShoppingList()){
        if(!(listModified.getShoppingList().contains(item))){
            listModified.getShoppingList().add(item);
        }
        for(ItemToBuy i:listModified.getShoppingList()){
            if(i.getIngredient().equals(item.getIngredient())){
                i.quantityToPurchase+=item.quantityToPurchase;
            }

        }
        
    }
    return listModified;
   
        }


    }

