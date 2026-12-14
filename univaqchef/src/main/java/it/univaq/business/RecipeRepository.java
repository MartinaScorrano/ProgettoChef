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
import it.univaq.model.BaseRecipe;

/**
 * Classe RecipeRepository utilizzata per salvare tutte le ricette create
 */
public class RecipeRepository extends DataModelSalvabile<List<BaseRecipe>> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final List<BaseRecipe> cookBook = new ArrayList<>();
    private static final RecipeRepository instance=new RecipeRepository();

    public static RecipeRepository getInstance(){
        return instance;
    }

    @Override
    public void save(List<BaseRecipe> cookBook) throws SaveErrorException{
        if(cookBook==null){
            throw new SaveErrorException("Nessun ricettario da salvare");
        }
        if (cookBook.isEmpty()) {
            LoggerService.getInstance()
                    .error("Errore:impossibile salvare una lista vuota di ricette");
        }
        LoggerService.getInstance().info("Salvataggio in corso di " + cookBook.size() + " ricette...");
        File fileOutput = new File("ricettario.json");

        try {
            // Jackson converte l'intera List<Recipe> in un file JSON
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(fileOutput, cookBook);
            LoggerService.getInstance().info("Ricettario salvato con successo nel file: " + fileOutput.getName());

        } catch (IOException e) {
            LoggerService.getInstance().error("Errore durante il salvataggio su file: " + e.getMessage());
            throw new SaveErrorException("Impossibile salvare il ricettario: "+e.getMessage());
        }

    }

    /**
     * Metodo per il filtraggio delle ricette in base a specifici criteri
     * 
     * @param criterio il criterio da rispettare per il filtraggio
     * @return la lista delle ricette filtrata
     */
    public List<BaseRecipe> filterRecipe(FilterCriterion<BaseRecipe> criterion) {
        return cookBook.stream().filter(r -> criterion.filter(r)).collect(Collectors.toList());
    }

    /**
     * Metodo getter per l'intera lista delle ricette
     * 
     * @return l'intera lista delle ricette
     */
    public List<BaseRecipe> getAllRecipe() {
        return cookBook;
    }

    /**
     * Metodo per eliminare una ricetta dalla repository
     * 
     * @param ricettaDaEliminare la ricetta da eliminare dall'archivio
     * @return true se la ricetta è stata trovata ed eliminata con successo,false
     *         altrimenti
     * @throws ElementNotFoundException se la ricetta da eliminare non era presente
     *                                  nell'archivio
     */
    public void deleteRecipe(BaseRecipe recipeToDelete) throws ElementNotFoundException,InvalidInputException{
        if(recipeToDelete==null){
            throw new InvalidInputException("La ricetta da eliminare non può essere vuoto","recipe");
        }
        if(!(cookBook.remove(recipeToDelete))){
            throw new ElementNotFoundException("La ricetta: "+ recipeToDelete.getTitle()+" non è stata trovata");
        }
    }

    /**
     * Metodo per l'aggiunta di ricette nell'archivio
     * 
     * @param ricettaDaAggiungere la ricetta da aggiungere all'archivio
     * @return true se l'aggiunta è andata a buon fine e la ricetta non era
     *         effettivamente già presente,false altrimenti
     */
    public void addRecipe(BaseRecipe recipeToAdd)throws DuplicatedElementException,InvalidInputException {
        if(recipeToAdd==null){
            throw new InvalidInputException("Nessuna ricetta specificata da aggiungere");
        }
        if (cookBook.contains(recipeToAdd)) {
            throw new DuplicatedElementException("Esiste già una ricetta: "+recipeToAdd.getTitle()+ " nel ricettario");
        }
        cookBook.add(recipeToAdd);
    }

}
