package it.univaq.business;
import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.time.LocalDate;

import it.univaq.model.Allergy;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Meal;
import it.univaq.model.UserProfile;
import it.univaq.model.WeeklyPlan;
import it.univaq.exceptions.InvalidInputException;
/**
 * Classe WeeklyPlan utilizzata per la gestione di tutti i servizi legati 
 * al piano settimanale
 */
public class WeeklyPlanService {
    private final RecipeRepository recipeRepo; /* Bisogna avere un oggetto recipeRepo
    per utilizzare il metodo getAllRecipe() di RecipeRepository */

    
    /**
     * Costruttore del servizio.
     * Riceve la repository delle ricette.
     */
    public WeeklyPlanService(RecipeRepository recipeRepo) {
        if (recipeRepo == null) {
            throw new IllegalArgumentException("Repository non valida");
        }
           this.recipeRepo = recipeRepo;
    }

    /**
     * Assegna una ricetta a un pasto
     * di un determinato giorno.
     *
     * @return true se l'assegnazione riesce,
     *         false se la ricetta non esiste
     *         nella repository.
     */
    public boolean assignRecipeToPlan(WeeklyPlan piano, BaseRecipe recipe, Meal meal, DayOfWeek day) throws InvalidInputException {

        if (piano == null || recipe == null || meal == null || day == null) {

            throw new IllegalArgumentException("Piano,ricetta,pasto e giorno non possono essere vuoti");
        }

        if (!recipeRepo.getAllRecipe().contains(recipe)) {
            return false;
        }
        piano.addRecipe(day, meal, recipe);
        return true;
    }

    /**
     * Rimuove una ricetta dal piano settimanale.
     */
    public boolean removeRecipeFromWeeklyPlan(WeeklyPlan piano, BaseRecipe recipe, Meal meal, DayOfWeek day) throws InvalidInputException{
        if (piano == null || recipe == null || meal == null || day == null) {
            throw new InvalidInputException("Piano,ricetta,pasto e giorno non possono essere vuoti");
        }
        return piano.removeRecipe(day, meal, recipe);
    }

     /**
     * Restituisce il numero di ricette
     * assegnate a un determinato pasto.
     */
    public int countRecipesPerMeal(WeeklyPlan piano, Meal meal, DayOfWeek day)throws InvalidInputException {

        if (piano == null || meal == null || day == null) {
            throw new InvalidInputException("Piano,ricetta,pasto e giorno non possono essere vuoti");
        }

        return piano.getRecipes(day, meal).size();
    }

    /**
     * Metodo del calcolo complessivo delle calorie per pasto
     */

    public double getCaloriesPerMeal(WeeklyPlan piano, Meal meal, DayOfWeek day) throws IllegalArgumentException {

        if (piano == null || meal == null || day == null) throw new IllegalArgumentException("Parametri non validi");
        List<BaseRecipe> risultato = piano.getRecipes(day, meal);
        double totale = risultato.stream()
        .mapToDouble(r -> r.getCalories())
        .sum();

        return totale;
    }

    /**
     * Metodo del calcolo complessivo di ogni pasto per il giorno specificato
     */

    public double getCaloriesPerDay(WeeklyPlan piano, DayOfWeek day) throws IllegalArgumentException {
         if (piano == null || day == null) throw new IllegalArgumentException("Parametri non validi");
        double totale = Arrays.stream(Meal.values())
        .mapToDouble(m -> getCaloriesPerMeal(piano, m, day))
        .sum();

        return totale;
    }

    /**
     * Metodo per la duplicazione di un piano settimanale
     */

    public WeeklyPlan duplicateWeeklyPlan(WeeklyPlan piano, LocalDate newStartDate)throws InvalidInputException {
        WeeklyPlan pianoDuplicato = new WeeklyPlan(newStartDate);
        for (DayOfWeek day : DayOfWeek.values()) {
            for (Meal meal : Meal.values()) {
                for (BaseRecipe recipe: piano.getRecipes(day, meal)) {
                    pianoDuplicato.addRecipe(day, meal, recipe);
                }
            }
        }
        return pianoDuplicato;
    }
    /**
     * Metodo per verificare se in un piano settimanale sono state aggiunte erroneamente ricette che contengono
     * allergeni che l'utente aveva specificato nel suo piano. Lancia un avvertimento ma permette comunque un inserimento.
     * @param plan il piano settimanale
     * @param user il profilo utente specificato
     */
    public void isPlanSafe(WeeklyPlan plan,UserProfile user){
        for(Map.Entry<DayOfWeek,Map<Meal,List<BaseRecipe>>> entry:plan.getPlan().entrySet()){
            for(Map.Entry<Meal,List<BaseRecipe>> meal:entry.getValue().entrySet()){
                for(BaseRecipe recipe:meal.getValue()){
                    for(Allergy a:recipe.getAllergens()){
                        if(user.getAllergies().contains(a)){
                            System.out.println("ATTENZIONE: sembra che nel tuo piano ci sia una ricetta che contiene degli allergeni pericolosi in base al tuo piano. Controlla la ricetta: "+
                            recipe.getTitle()+ " del pasto: "+meal.getKey()+ " del giorno: "+ entry.getKey());
                        }
                        
                    }
                }

            }
        }
    }


}
