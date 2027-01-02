package it.univaq.business;

import java.util.ArrayList;
import java.util.List;

import it.univaq.exceptions.DuplicatedElementException;
import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.model.Allergy;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Difficulty;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientCategory;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.Measurement;
import it.univaq.model.PlateCategory;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;

/**
 * Classe RecipeService utilizzata al fine di modellare tutti i servizi
 * associati alle ricette
 */
public class RecipeService {
    private final RecipeRepository recipeRepo;
    private final int MAX_PEOPLE = 15;
    private static final double lowCalRecipe = 255.5;

    /**
     * Metodo costruttore della classe RecipeService
     * 
     * @param recipeRepo la repository che contiene una lista di tutte le ricette
     *                   create e presenti
     * @return una nuova istanza di RecipeService
     */
    public RecipeService(RecipeRepository recipeRepo) {
        this.recipeRepo = recipeRepo;

    }

    /**
     * Metodo getter per restituire l'intera lista delle ricette
     * 
     * @return l'intera lista delle ricette
     */
    public List<BaseRecipe> getAll() {
        return recipeRepo.getAllRecipe();
    }

    /**
     * Metodo per l'eliminazione di una ricetta dal ricettario
     * 
     * @param ricetta la ricetta da eliminare
     */
    public void delete(BaseRecipe recipe) throws ElementNotFoundException, InvalidInputException {
        recipeRepo.deleteRecipe(recipe);

    }

    /**
     * Metodo per l'aggiunta di una nuova ricetta se non già presente
     * 
     * @param ricetta la ricetta da aggiungere
     */
    public void add(BaseRecipe ricetta) throws DuplicatedElementException, InvalidInputException {
        recipeRepo.addRecipe(ricetta);
    }

    /**
     * Metodo che restituisce la lista degli ingredienti con le quantità modificate
     * 
     * @param recipe la ricetta da modificare
     * @param user   il profilo utente da cui specificare il numero di persone
     * @return la nuova lista di ingredienti modificata
     * @throws InvalidInputException per input invalido
     */
    public List<IngredientRecipe> changeNumberOfPortionsDefault(BaseRecipe recipe, UserProfile user)
            throws InvalidInputException {
        return changeNumberOfPortions(recipe, user.getNumberOfPeople());
    }

    /**
     * Metodo per restituire una lista modificata degli ingredienti
     * 
     * @param recipe la ricetta da modificare
     * @param number il numero in input da modificare
     * @return la nuova lista degli ingredienti modificata
     * @throws InvalidInputException
     */
    public List<IngredientRecipe> changeNumberOfPortions(BaseRecipe recipe, int number) throws InvalidInputException {
        if (number > MAX_PEOPLE) {
            throw new InvalidInputException(
                    "Purtoppo non gestiamo ristoranti!Hai superato il limite di porzioni consentito!");
        }
        if (number < 0) {
            throw new InvalidInputException("Non possono essere accettati numeri negativi");
        }
        List<IngredientRecipe> newList = new ArrayList<>();
        for (IngredientRecipe ingredient : recipe.getListIngredients()) {
            if (ingredient.getIngredient().getMeasure().equals(Measurement.CLOVE)
                    || ingredient.getIngredient().getMeasure().equals(Measurement.PIECE)) {
                double x = ingredient.getQuantity() / recipe.getNumberPortions();
                double newQuantity = x * number;
                newQuantity = Math.ceil(newQuantity);
                newList.add(new IngredientRecipe(ingredient.getIngredient(), newQuantity));
            } else {
                double y = ingredient.getQuantity() / recipe.getNumberPortions();
                double z = y * number;
                newList.add(new IngredientRecipe(ingredient.getIngredient(), z));

            }
        }
        return newList;
    }

    /**
     * Metodo per il filtraggio delle ricette per categoria.
     * 
     * @param category per la ricerca della categoria della ricetta.
     */
    public List<BaseRecipe> filterForCategory(PlateCategory category) {
        return recipeRepo.filterRecipe(Filter.filterByCategory(category));
    }

    /**
     * Metodo per il filtraggio per difficoltà della ricetta.
     * 
     * @param difficoltà (enum) per il filtraggio per difficoltà.
     */

    public List<BaseRecipe> filterForDifficulty(Difficulty difficulty) {
        return recipeRepo.filterRecipe(Filter.filterByDifficulty(difficulty));
    }

    /**
     * Metodo per il filtraggio per singolo ingrediente.
     * 
     * @param ingredient per la ricerca della ricetta contenente quell'ingrediente
     *                   dall'archivio.
     */

    public List<BaseRecipe> filterForIngredient(List<Ingredient> ingredient) {
        return recipeRepo.filterRecipe(Filter.filterByIngredient(ingredient));
    }

    /**
     * Metodo per il filtraggio delle ricette che non contengono uno specifico
     * allergene.
     * 
     * @param allergen per la ricerca di tutte le ricette che non lo contengono,
     *                 dall'archivio.
     */

    public List<BaseRecipe> filterForNoAllergy(List<Allergy> allergen) {
        return recipeRepo.filterRecipe(Filter.filterForNoAllergies(allergen));
    }

    /**
     * Metodo per il filtraggio per intervallo di calorie delle ricette.
     * 
     * @param minCalories,maxCalories l'intervallo di ricerca della ricetta
     *                                dall'archivio.
     */

    public List<BaseRecipe> filterForCalories(double minCalories, double maxCalories) throws InvalidInputException {
        return recipeRepo.filterRecipe(Filter.filterByRangeCalories(minCalories, maxCalories));

    }

    /**
     * Metodo per il filtraggio delle ricette per un tempo massimo di preparazione.
     * 
     * @param maxTemp per non eccedere il tempo massimo di preparazione.
     */

    public List<BaseRecipe> filterForTemp(int maxTemp) throws InvalidInputException {
        return recipeRepo.filterRecipe(Filter.filterByTimeMax(maxTemp));
    }

    public List<BaseRecipe> filterForIngredient(Ingredient ingredient) {
        return recipeRepo.filterRecipe(Filter.filterByIngredient(ingredient));
    }

    public List<BaseRecipe> filterForRealizableRecipes(List<Ingredient> available) {
        return recipeRepo.filterRecipe(Filter.filterRealizable(available));
    }

    public List<BaseRecipe> getAlmostRealizableRecipes(List<Ingredient> available, int maxMissing) {
        return recipeRepo.filterRecipe(Filter.filterAlmostRealizable(available, maxMissing));
    }

    /**
     * Metodo privato ausiliario per controllare se la dieta dell'utente è
     * compatibile con il suggerimento fornito.
     * 
     * @param recipe per la ricetta da suggerire
     * @param diet   le diete dell'utente
     */

    private boolean isCompatible(BaseRecipe recipe, TypeDiet diet) {
        switch (diet) {
            case OMNIVORE:
                return true;
            case GLUTEN_FREE:
                return !recipe.getAllergens().contains(Allergy.GLUTEN);
            case NO_NICKEL:
                return !recipe.getAllergens().contains(Allergy.NICKEL);
            case VEGAN:
                if (recipe.getAllergens().contains(Allergy.DAIRY) || recipe.getAllergens().contains(Allergy.EGGS)) {
                    return false;
                }
                return recipe.getListIngredients().stream()
                        .noneMatch(r -> r.getIngredient().getCategory() == IngredientCategory.MEAT ||
                                r.getIngredient().getCategory() == IngredientCategory.SEAFOOD ||
                                r.getIngredient().getCategory() == IngredientCategory.DAIRY ||
                                r.getIngredient().getCategory() == IngredientCategory.EGGS);
            case VEGETARIAN:
                return recipe.getListIngredients().stream()
                        .noneMatch(r -> r.getIngredient().getCategory() == IngredientCategory.MEAT ||
                                r.getIngredient().getCategory() == IngredientCategory.SEAFOOD);
            case LACTOSE_FREE:
                return !recipe.getAllergens().contains(Allergy.DAIRY);
            case LOW_CALORIES:
                return recipe.getCalories() <= lowCalRecipe;
            default:
                return false;
        }
    }

    /**
     * Metodo per il suggerimento di una ricetta secondo le allergie dell'utente
     * 
     * @param profile il profilo dell'utente da cui specificare le allergie
     */

    public List<BaseRecipe> suggest(UserProfile profile) {
        FilterCriterion<BaseRecipe> criterio = r -> {
            boolean contiene1 = profile.getAllergies().stream()
                    .noneMatch(a -> r.getAllergens().contains(a));

            boolean contiene2 = profile.getTypeDiet().stream()
                    .allMatch(d -> isCompatible(r, d));

            return contiene1 && contiene2;
        };

        return recipeRepo.filterRecipe(criterio);

    }

    /**
     * Metodo che suggerisce quali ricette si possono realizzare con gli ingredienti
     * già disponibili
     * 
     * @param ingredientiDisponbili la lista di ingredienti che abbiamo già.
     */

    public List<BaseRecipe> ricetteRealizzabili(List<Ingredient> ingredientiDisponibili) {
        FilterCriterion<BaseRecipe> criterio = r -> {
            boolean presenti = r.getListIngredients().stream()
                    .allMatch(i -> ingredientiDisponibili.contains(i.getIngredient()));

            return presenti;
        };

        return recipeRepo.filterRecipe(criterio);
    }

    /**
     * Metodo che controlla le ricette a cui manchino degli ingredienti tra quelli
     * già disponibili.
     * 
     * @param ingredientiDisponibili la lista di ingredienti che abbiamo già.
     * @param maxMancanti            il massimo numero di ingredienti mancanti per
     *                               ricetta.
     */

    public List<BaseRecipe> ricetteConIngredientiMancanti(List<Ingredient> ingredientiDisponibili, int maxMancanti) {
        FilterCriterion<BaseRecipe> criterio = r -> {
            long massimo = r.getListIngredients().stream()
                    .filter(i -> !ingredientiDisponibili.contains(i.getIngredient()))
                    .count();

            return massimo <= maxMancanti;
        };

        return recipeRepo.filterRecipe(criterio);
    }

}
