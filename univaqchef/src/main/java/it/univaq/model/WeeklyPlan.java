package it.univaq.model;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe WeeklyPlan utilizzata per la creazione di piani settimanali
 */
public class WeeklyPlan {
    private final LocalDate startDate;
    private final Map<DayOfWeek, Map<Meal, List<BaseRecipe>>> plan;
    private Set<Allergy> allergies;
    private static final int MAX_RECIPE = 4;

    public WeeklyPlan(LocalDate startDate) throws InvalidInputException {
        if (startDate == null) {
            throw new InvalidInputException("La data di inzio del piano non può essere nulla", "startDate");
        }
        if (startDate.getDayOfWeek() != DayOfWeek.MONDAY) {
            throw new InvalidInputException("Il piano deve inziare dal lunedì", "startDate");
        }
        if (startDate.isBefore(LocalDate.now())) {
            throw new InvalidInputException("Il piano non può iniziare da una data passata", "startDate");
        }
        this.startDate = startDate;
        this.plan = new EnumMap<>(DayOfWeek.class);

        solEmptyPlan();
    }

    private void solEmptyPlan() throws InvalidInputException {
        for (DayOfWeek day : DayOfWeek.values()) {
            Map<Meal, List<BaseRecipe>> mealMap = new EnumMap<>(Meal.class);
            for (Meal meal : Meal.values()) {
                mealMap.put(meal, new ArrayList<>());
            }
            this.plan.put(day, mealMap);
        }
    }

    /**
     * annotazione necessaria per permettere a JSON di convertire
     * LocalDate in String
     * 
     * @return data di inizio
     */
    @JsonSerialize(using = ToStringSerializer.class)
    public LocalDate getStartDate() {
        return startDate;
    }

    public void addRecipe(DayOfWeek day, Meal meal, BaseRecipe recipe) throws InvalidInputException {
        if (day == null || meal == null || recipe == null) {
            return;
        }
        if (this.getRecipes(day, meal).size() >= MAX_RECIPE) {
            throw new InvalidInputException("Il massimo consentito è di 4 ricette!");
        }
        this.plan.get(day).get(meal).add(recipe);
    }

    public boolean removeRecipe(DayOfWeek day, Meal meal, BaseRecipe recipe) {
        if (day == null || meal == null || recipe == null) {
            return false;
        }
        return this.plan.get(day).get(meal).remove(recipe);
    }

    public List<BaseRecipe> getRecipes(DayOfWeek day, Meal meal) {
        if (day == null || meal == null) {
            return new ArrayList<>();
        }
        return this.plan.get(day).get(meal);
    }

    public Map<DayOfWeek, Map<Meal, List<BaseRecipe>>> getPlan() {
        return this.plan;
    }

    // /**
    // * annotazione necessaria per permettere a JSON di convertire
    // * LocalDate in String
    // *
    // * @return data
    // */
    // @JsonSerialize(using = ToStringSerializer.class)
    // public LocalDate getDate() {
    // return startDate;
    // }

    public double calculateCaloriesPerMeal(DayOfWeek day, Meal meal, int numberOfPeople) {
        double total = 0;

        for (BaseRecipe recipe : getRecipes(day, meal)) {
            total += recipe.getCalories() / numberOfPeople;
        }

        return total;
    }

    public double calculateCaloriesPerDay(DayOfWeek day, int numberOfPeople) {
        double total = 0;

        for (Meal meal : Meal.values()) {
            total += calculateCaloriesPerMeal(day, meal, numberOfPeople);
        }

        return total;
    }

}
