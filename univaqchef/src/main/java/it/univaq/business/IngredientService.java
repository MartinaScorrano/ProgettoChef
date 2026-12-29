package it.univaq.business;
import it.univaq.business.IngredientRepository;

import java.util.List;
import java.util.Set;
import it.univaq.exceptions.*;

import it.univaq.model.Ingredient;
import it.univaq.model.IngredientCategory;
import it.univaq.model.Allergy;


/**
 * Classe IngredientService utilizzata per implementare i servizi legati agli
 * ingredienti
 */
public class IngredientService {
    private final IngredientRepository ingredientRepo;

    /**
     * Metodo cotruttore della classe IngredientService
     * 
     * @param ingredientRepo la repository che contiene la lista degli ingredienti
     *                       creati
     * @return una nuova istanza di IngredientService
     */
    public IngredientService(IngredientRepository ingredientRepo) {
        this.ingredientRepo = ingredientRepo;
    }

    /**
     * Metodo getter per restituire la lista degli ingredienti nella repository
     * 
     * @return la lista degli ingredienti
     */
    public List<Ingredient> getAll() {
        return ingredientRepo.getAllIngredient();
    }

    /**
     * Metodo per l'eliminazione di un ingrediente dall lista degli ingredienti
     * 
     * @param ingrediente l'ingrediente da eliminare
     */
    public void delete(Ingredient ingredient) throws ElementNotFoundException,InvalidInputException {
        ingredientRepo.deleteIngredient(ingredient);

    }

    /**
     * Metodo per l'aggiunta di un ingrediente all'archivio
     * 
     * @param ingrediente l'ingrediente da aggiungere
     */
    public void addIngredient(Ingredient ingredient)throws DuplicatedElementException,InvalidInputException {
        ingredientRepo.addIngredient(ingredient);
    }

    /**
     * Metodo per il filtraggio per nome dell'ingrediente dall'archivio
     * 
     * @param name il nome da cercare
     */

    public List<Ingredient> filterByNome(String name) {
    return ingredientRepo.filterIngredient(Filter.filterIngredientByName(name));
    }

    /**
     * Metodo per il filtraggio per categoria degli ingredienti dall'archivio
     * 
     * @param category la categoria da cercare
     */

    public List<Ingredient> filterByCategory(IngredientCategory category) {
        return ingredientRepo.filterIngredient(Filter.filterIngredientByCategory(category));
    }

    /**
     * Metodo per il filtraggio per allergeni degli ingredienti dall'archivio
     * 
     * @param allergies l'insieme di allergeni che gli ingredienti possono contenere
     */

    public List<Ingredient> filterByAllergies(Set<Allergy> allergies) {
        return ingredientRepo.filterIngredient(Filter.filterIngredientByAllergen(allergies));
    }


}
