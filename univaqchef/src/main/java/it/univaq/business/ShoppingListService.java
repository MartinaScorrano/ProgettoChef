package it.univaq.business;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.stream.Collectors;

import it.univaq.model.BaseRecipe;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.ItemToBuy;
import it.univaq.model.ShoppingList;
import it.univaq.model.WeeklyPlan;
import it.univaq.model.IngredientCategory;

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
     * @param days  la lista dei giorni da cui viene generata la lista
     * @return la lista della spesa giornaliera;
     */
    public ShoppingList generateShoppingListPerDays(WeeklyPlan plan, Set<DayOfWeek> days) {
        if (plan == null || days == null) {
            throw new IllegalArgumentException(
                    "Piano o giorno non valido");
        }

        if (days == null || days.isEmpty() || days.size() > 6) throw new IllegalArgumentException("lista di giorni non valida");

        /**
         * Qui viene chiamato il metodo recipesOfTheDay una volta per giorno selezionato,
         * per calcolare le ricette del giorno specificato
         */
        List<BaseRecipe> ricetteTotali = new ArrayList<>();
        for (DayOfWeek day : days) {
        List<BaseRecipe> ricette = recipesOfTheDay(plan, day);
        ricetteTotali.addAll(ricette);
        }

        return generateShoppingList(plan, ricetteTotali);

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
        List<BaseRecipe> recipes = new ArrayList<>();
        /**
         * Qui viene chiamato per ogni giorno della settimana, quindi 7 volte
         * il metodo recipesOfTheDay per raccogliere tutte le ricette della
         * settimana
         */
        for (DayOfWeek day : DayOfWeek.values()) {
            recipes.addAll(recipesOfTheDay(plan, day));
        }
        return generateShoppingList(plan, recipes);
}

private ShoppingList generateShoppingList(WeeklyPlan plan, List<BaseRecipe> recipes) {
    Map<Ingredient, Double> ingredientsOfTheList = new HashMap<>();
        for (BaseRecipe recipe : recipes) {
            /* Per ogni ingrediente della ricetta */
            for (IngredientRecipe i : recipe.getListIngredients()) {
                Ingredient ingredient = i.getIngredient();
                /*
                 * Si recupera con il metodo get la quantità relativa a l'ingrediente preso in
                 * esame
                 */
                Double total = ingredientsOfTheList.get(ingredient);
                /**
                 * Si inserisce nella mappa l'ingrediente e la sua quantità se non presente
                 * altrimenti se presente
                 * si somma la quantità che gia c'era con quella in aggiunta
                 */
                ingredientsOfTheList.put(ingredient,(total == null ? i.getQuantity() : total + i.getQuantity()));
            }
        }
        /* Si crea la lista della spesa da restituire */
        ShoppingList list = new ShoppingList(plan);
        /*
         * Si itera sulle entry della mappa per trasformare ogni coppia chiave-valore in
         * un ItemToBUy e aggiungerlo
         */
        for (Map.Entry<Ingredient, Double> entry : ingredientsOfTheList.entrySet()) {
            ItemToBuy item = new ItemToBuy(entry.getKey(), entry.getValue(), entry.getKey().getMeasure());
            list.getShoppingList().add(item);
        }
        // return della lista
        return list;
    }

    /**
     * Metodo per il raggruppamento degli ingredienti da comprare per categoria
     */

    public Map<IngredientCategory, List<ItemToBuy>> groupByCategory(ShoppingList lista) {
        List<ItemToBuy> items = lista.getShoppingList();
        Map<IngredientCategory, List<ItemToBuy>> gruppo = items.stream()
        .collect(Collectors.groupingBy(i -> i.getIngredient().getCategory()));

        return gruppo;
    }



}

