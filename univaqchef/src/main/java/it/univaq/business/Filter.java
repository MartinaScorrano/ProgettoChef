package it.univaq.business;
import java.util.List;

import it.univaq.model.Allergy;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Difficulty;
import it.univaq.model.Ingredient;
import it.univaq.model.PlateCategory;
/**
 * Classe Filter che contiene tutti i filtri applicabili all'interno del programma.
 */
public final class Filter {
    private Filter(){}
    /**
     * Metodo per filtrare in base alla categoria del piatto
     * @param categoria la categoria del piatto
     * @return il criterio per il filtraggio sulla categoria del piatto
     */
    public static FilterCriterion<BaseRecipe> filterByCategory(PlateCategory category){
        return r->r.getCategory()==(category);

    }
    /**
     * Metodo per filtrare in base alla difficoltà della ricetta
     * @param d la difficoltà della ricetta
     * @return il criterio per il filtraggio sulla difficoltà della ricetta
     */
    public static FilterCriterion<BaseRecipe> filterByDifficulty(Difficulty d){
        return r->r.getDifficulty()==(d);
    }
    /**
     * Metodo per il filtraggio in base ad un tempo di preparazione massimo
     * @param time il tempo di preparazione massimo
     * @return il criterio per il filtraggio sul tempo di preparazione massimo
     */
    public static FilterCriterion<BaseRecipe> filterByTimeMax(int time){
        return r->r.getTimePreparation()<=time;
    }
    /**
     * Metodo per il filtraggio in base ad ingredienti contenuti
     * @param i la lista di ingredienti da verificare
     * @return il criterio per il filtraggio su ingredienti contenuti
     */
    public static FilterCriterion<BaseRecipe> filterByIngredient(List<Ingredient> list){
         return r->{
            int missing=0;
            for(Ingredient i:list){
                if(!(r.containsIngredient(i))){
                    missing++;
                 }
            }
            return missing<=2 && missing<list.size();
        };

    }
    /**
     * Metodo per il filtraggio in base alle allergie assenti
     * @param a la lista di allergie assenti
     * @return il criterio per il filtraggio sulle allergie assenti
     */
    public static FilterCriterion<BaseRecipe> filterForNoAllergies(List<Allergy> listAllergies){
        return r->{
            for(Allergy a:listAllergies){
                if(r.getAllergens().contains(a)){
                    return false;
                }
            }
            return true;
        };

    }
    /**
     * Metodo per il filtraggio in base ad un range calorico
     * @param min il minimo numero di calorie
     * @param max il massimo numero di calorie
     * @return il criterio per il filtraggio sul range calorico
     */
    public static FilterCriterion<BaseRecipe> filterByRangeCalories(double min,double max){
        return r->r.getCalories()>=min && r.getCalories()<=max;
    }
    
}
