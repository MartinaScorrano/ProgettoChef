package it.univaq.business;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.ObjectMapper;

import it.univaq.exceptions.DuplicatedElementException;
import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.SaveErrorException;
import it.univaq.model.Ingredient;

/**
 * Classe IngredientRepository utilizzata per salvare tutti gli ingredienti
 * presenti
 */
public class IngredientRepository extends DataModelSalvabile<List<Ingredient>> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<Ingredient> ingredients = new ArrayList<>();
    private static final IngredientRepository instance=new IngredientRepository();

    public static IngredientRepository getInstance(){
        return instance;

    }

    @Override
    public void save(List<Ingredient> ingredients) throws SaveErrorException{
         if(ingredients==null){
            throw new SaveErrorException("Nessun ingrediente da salvare");
        }if (ingredients.isEmpty()) {
            log("Errore:impossibile salvare una lista vuota di ingredienti");
        }
        log("Salvataggio in corso di " + ingredients.size() + " ingredienti");
        File fileOutput = new File("ingredienti.json");

        try {
            // Jackson converte l'intera List<Recipe> in un file JSON
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(fileOutput, ingredients);
            log("Lista degli ingredienti salvata con successo nel file: " + fileOutput.getName());

        } catch (IOException e) {
            LoggerService.getInstance().error("Errore durante il salvataggio degli ingredienti");
            throw new SaveErrorException("Impossibile salvare gli ingredienti: "+e.getMessage());
          
        }
    }

    /**
     * Metodo getter per l'intera lista degli ingredienti
     * 
     * @return la lista degli ingredienti creati
     */
    public List<Ingredient> getAllIngredient() {
        return ingredients;
    }

    /**
     * Metodo per il filtraggio della repo di Ingredient
     * 
     * @param criterio il criterio di filtraggio
     * @return la lista degli ingredienti che hanno superato il criterio del
     *         FilterCriterion
     */
    public List<Ingredient> filterIngredient(FilterCriterion<Ingredient> criterion) {
        return ingredients.stream().filter(i -> criterion.filter(i)).collect(Collectors.toList());
    }

    /**
     * Metodo per eliminare un ingrediente dalla relativa lista
     * 
     * @param ingredienteDaEliminare l'ingrediente da eliminare dall'archivio
     * @return true se l'elemento è stato trovato e l'eliminazione è andata a buon
     *         fine,false altrimenti
     * @throws ElementNotFoundException se l'ingrediente da eliminare non è presente
     *                                  nell'archivio
     */
    public void deleteIngredient(Ingredient ingredientToDelete) throws ElementNotFoundException,InvalidInputException {
        if(ingredientToDelete==null){
            throw new InvalidInputException("L'elemento da eliminare non può essere vuoto","ingredient");
        }
        if(!(ingredients.remove(ingredientToDelete))){
            throw new ElementNotFoundException("L'ingrediente: "+ingredientToDelete.getName()+" non è stato trovato");
        }
    }
        

    /**
     * Metodo per l'aggiunta di un ingrediente se non già presente nell'archivio
     * 
     * @param ingredienteDaAggiungere l'ingrediente da aggiungere dall'archivio
     * @return true se l'elemento da aggiungere non era già presente e l'aggiunta è
     *         andata a buon fine,false altrimenti
     */
    public void addIngredient(Ingredient ingredientToAdd) throws DuplicatedElementException,InvalidInputException{
        if(ingredientToAdd==null){
            throw new InvalidInputException("Nessun ingrediente da aggiungere");
        }
        if(ingredients.contains(ingredientToAdd)){
            throw new DuplicatedElementException("L'ingrediente: "+ingredientToAdd.getName()+ "è già presente");
        }
        ingredients.add(ingredientToAdd);
    }
}
        

