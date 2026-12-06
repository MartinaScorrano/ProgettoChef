package it.univaq.business;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.ItemToBuy;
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
     * 
     * 
     * 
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
    public ShoppingList generateShoppingListPerDay(WeeklyPlan piano, DayOfWeek day) {
        if (piano == null || day == null) {
            throw new IllegalArgumentException(
                    "Piano o giorno non valido");
        }
        /**
         * Qui viene chiamato il metodo recipesOfTheDay una sola volta per
         * calcolare le ricette del giorno specificato
         */
        List<BaseRecipe> ricette = recipesOfTheDay(piano, day);
        return generateShoppingList(piano, ricette);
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
        List<BaseRecipe> ricette = new ArrayList<>();
        /**
         * Qui viene chiamato per ogni giorno della settimana, quindi 7 volte
         * il metodo recipesOfTheDay per raccogliere tutte le ricette della
         * settimana
         */
        for (DayOfWeek giorno : DayOfWeek.values()) {
            ricette.addAll(recipesOfTheDay(piano, giorno));
        }
        return generateShoppingList(piano, ricette);
    }

    /**
     * Metodo che genera la lista della spesa e la restituisce, serve per i metodi
     * perWeek e perDay in modo da evitare codice duplicato, i due metodi facevano
     * la stessa
     * cosa allora il codice è stato unificato, inoltre il metodo è privato perchè
     * esso serve solo in questa classe, se dovesse servire in altre classi verrà
     * reso pubblico
     * 
     * @param piano
     * @param ricette
     * @return
     */
    private ShoppingList generateShoppingList(WeeklyPlan piano, List<BaseRecipe> ricette) {
        /**
         * Gli ingredienti che comporranno la lista della spesa vengono in una
         * prima istanza raggruppati in una Mappa<Ingredient, Double>
         */
        Map<Ingredient, Double> ingredientiListaDellaSpesa = new HashMap<>();
        /**
         * Si itera sulla ricette passate come argomento al metodo
         */
        for (BaseRecipe ricetta : ricette) {
            /* Per ogni ingrediente della ricetta */
            for (IngredientRecipe voce : ricetta.getListIngredients()) {
                Ingredient ingredient = voce.getIngredient();
                /*
                 * Si recupera con il metodo get la quantità relativa a l'ingrediente preso in
                 * esame
                 */
                Double totale = ingredientiListaDellaSpesa.get(ingredient);
                /**
                 * Si inserisce nella mappa l'ingrediente e la sua quantità se non presente
                 * altrimenti se presente
                 * si somma la quantità che gia c'era con quella in aggiunta
                 */
                ingredientiListaDellaSpesa.put(ingredient,
                        (totale == null ? voce.getQuantity() : totale + voce.getQuantity()));
            }
        }
        /* Si crea la lista della spesa da restituire */
        ShoppingList listaDellaSpesa = new ShoppingList(piano);
        /*
         * Si itera sulle entry della mappa per trasformare ogni coppia chiave-valore in
         * un ItemToBUy e aggiungerlo
         */
        for (Map.Entry<Ingredient, Double> entry : ingredientiListaDellaSpesa.entrySet()) {
            ItemToBuy itemDaAggiungere = new ItemToBuy(entry.getKey(), entry.getValue(), entry.getKey().getMeasure());
            listaDellaSpesa.getShoppingList().add(itemDaAggiungere);
        }
        // return della lista
        return listaDellaSpesa;
    }

}
