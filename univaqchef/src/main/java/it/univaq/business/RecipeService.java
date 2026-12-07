package it.univaq.business;

import java.util.ArrayList;
import java.util.List;

import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.model.BaseRecipe;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.Measurement;
import it.univaq.model.UserProfile;

/**
 * Classe RecipeService utilizzata al fine di modellare tutti i servizi
 * associati alle ricette
 */
public class RecipeService {
    private final RecipeRepository recipeRepo;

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
    public void delete(BaseRecipe ricetta) {
        try {
            recipeRepo.deleteRecipe(ricetta);
        } catch (ElementNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Metodo per l'aggiunta di una nuova ricetta se non già presente
     * 
     * @param ricetta la ricetta da aggiungere
     */
    public void add(BaseRecipe ricetta) {
        recipeRepo.addRecipe(ricetta);
    }
public List<IngredientRecipe> changeNumberOfPortionsDefault(BaseRecipe recipe,UserProfile user) throws InvalidInputException{
    List<IngredientRecipe> newList=new ArrayList<>();
    int count=Math.abs(recipe.getNumberPortions()-user.getNumberOfPeople());
    newList.addAll(recipe.getListIngredients());
    for(IngredientRecipe ingredient:newList){
        if(ingredient.getIngredient().getMeasure().equals(Measurement.CLOVE) || ingredient.getIngredient().getMeasure().equals(Measurement.PIECE)){
            double x=ingredient.getQuantity()+count;
            ingredient.setQuantity(x);
        }
       else{double y=ingredient.getQuantity()/recipe.getNumberPortions();
       double z=y*user.getNumberOfPeople();
       ingredient.setQuantity(z);

    }

    }
    return newList;
}



public void changeNuberOfPortions(){
    
}
}
