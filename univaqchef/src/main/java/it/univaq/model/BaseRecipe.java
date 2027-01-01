package it.univaq.model;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import it.univaq.business.LoggerService;
import it.univaq.exceptions.InvalidInputException;

/**
 * La classe BaseRecipe è una classe astratta utilizzata per indicare una
 * ricetta base.
 */
public abstract class BaseRecipe {
    private String title, description;
    private List<IngredientRecipe> list;
    private int timePreparation, timeToBeCooked, numberPortions, valutation;
    private final Difficulty difficulty;
    private PlateCategory category;
    private List<PreparationStep> steps;

    /**
     * Metodo costruttore della classe BaseRecipe
     * 
     * @param title           il titolo della ricetta
     * @param description     una descrizione della ricetta
     * @param list            la lista degli ingredienti necessari alla preparazione
     * @param timePreparation il tempo da impiegare per la preparazione della
     *                        ricetta
     * @param timeToBeCooked  il tempo necessario per la cottura del cibo
     * @param numberPortions  il numero di porzioni da specificare per la ricetta al
     *                        fine di poter modificare la quantità di ingredienti
     *                        necessaria
     * @param valutation      la valutazione della ricetta da 1 a 5 stelle
     * @param difficulty      la difficoltà della ricetta
     * @param category        la categoria di appartenenza del piatto da realizzare
     * @param steps           gli step da seguire per la preparazione della ricetta
     */
    public BaseRecipe(String title, String description, int timePreparation,
            int timeToBeCooked, int numberPortions, int valutation, Difficulty difficulty, PlateCategory category)
            throws InvalidInputException {
        setTitle(title);
        setDescription(description);
        this.list = new ArrayList<>();
        /**
         * Il cosruttore usa i metodi setter con i controlli per assicurarsi
         * che gli input non siano sbagliati sin dal principio
         */
        setTimePreparation(timePreparation);
        setTimeToBeCooked(timeToBeCooked);
        setNumberPortions(numberPortions);
        setValutation(valutation);
        this.difficulty = difficulty;
        this.category = category;
        this.steps = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "La ricetta: " + title + " ha la seguente descrizione: " + description
                + ".Gli ingredienti necessari alla preparazione sono: " + list +
                ". Per la preparazione di questa ricetta saranno necessari " + timePreparation + " minuti e "
                + timeToBeCooked + " minuti per la cottura. Questa ricetta è ottima per " + numberPortions
                + " persone.Ha una valutazione di " + valutation + " stelle su 5. Ha una difficoltà "
                + difficulty + ".Il piatto appartiene alla categoria " + category;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof BaseRecipe))
            return false;
        BaseRecipe ricetta = (BaseRecipe) obj;
        return this.title.equals(ricetta.getTitle()) && this.description.equals(ricetta.getDescription());
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(title, description);
    }

    /**
     * Metodo getter per il titolo
     * 
     * @return il titolo della ricetta
     */
    public String getTitle() {
        return title;
    }

    /**
     * Metodo getter per gli step della preparazione
     * 
     * @return la lista degli step di preparazione
     */
    public List<PreparationStep> getPreparationSteps() {
        return steps;
    }

    /**
     * Metodo getter per la descrizione
     * 
     * @return la descrizione della ricetta
     */
    public String getDescription() {
        return description;
    }

    /**
     * Metodo getter per la lista degli ingredienti
     * 
     * @return la lista degli ingredienti
     */
    public List<IngredientRecipe> getListIngredients() {
        return list;
    }

    /**
     * Metodo getter per il tempo necessario per la preparazione
     * 
     * @return il tempo necessario per la preparazione
     */
    public int getTimePreparation() {
        return timePreparation;
    }

    /**
     * Metodo getter per il tempo necessario alla cottura
     * 
     * @return il tempo necessario alla cottura
     */
    public int getTimeToBeCooked() {
        return timeToBeCooked;
    }

    /**
     * Metodo getter per il numero di porzioni
     * 
     * @return il numero di porzioni della ricetta
     */
    public int getNumberPortions() {
        return numberPortions;
    }

    /**
     * Metodo getter per la valutazione della ricetta
     * 
     * @return la valutazione della ricetta
     */
    public int getValutation() {
        return valutation;
    }

    /**
     * Metodo getter per la difficoltà della ricetta
     * 
     * @return la difficoltà della ricetta
     */
    public Difficulty getDifficulty() {
        return difficulty;
    }

    /**
     * Metodo getter per la categoria della ricetta
     * 
     * @return la categoria della ricetta
     */
    public PlateCategory getCategory() {
        return category;
    }

    /**
     * Metodo che restituisce il conteggio totale della calorie per la ricetta
     * scelta stampandolo a schermo
     */
    // Si è scelto di implementare anche questo metodo per evitare di inserire
    // il log nel metodo getCalories() e quindi di stampare a schermo ogni volta
    // che si filtra per calorie
    // La stampa avviene solo se espressamente voluta e richiesta
    public void getTotalCaloriesPrint() {
        double count = this.getCalories();
        LoggerService.getInstance().info("Questa ricetta contiene un totale di " +
                count + " kcal");
    }

    /**
     * Metodo che restituisce le calorie totali in ogni ricetta
     * 
     * Fa un ciclo su gli ingrdienti ddi ogni ricetta (for (IngredientRecipe
     * ingredient : list))
     * Dopo di che per ogni ingrediente ne prende la quantità (che è un Double),
     * la moltiplica per le calorie dello specifico ingrediente e le somma un count
     * alla fine restituisce count
     * 
     * @return
     */
    public double getCalories() {
        double count = 0;
        for (IngredientRecipe ingredient : list) {
            // for (Double quantity : ingredient.getQuantity().keySet()) {
            // count += quantity * ingredient.getCalories();
            // }
            count += ingredient.getIngredient().getCalories() * ingredient.getQuantity();
        }
        return count;
    }

    /**
     * Metodo per restituire l'insieme di allergeni legate alla ricetta
     * 
     * @return l'insieme degli allergeni di tutti gli ingredienti
     */
    public Set<Allergy> getAllergens() {
        return list.stream()
                .flatMap(item -> item.getIngredient().getAllergies().stream())
                .collect(Collectors.toCollection(
                        () -> EnumSet.noneOf(Allergy.class)));
    }

    /**
     * Metodo setter per il titolo della ricetta
     * 
     * @param title per il titolo della ricetta
     * @throws InvalidInputException se l'input immesso è vuoto
     */
    public void setTitle(String title) throws InvalidInputException {
        if (title == null || title.isBlank()) {
            throw new InvalidInputException("La ricetta deve contenere il relativo titolo", "title");
        }
        this.title = title;
    }

    /**
     * Metodo setter per la descrizione della ricetta
     * 
     * @param description la descrizione della ricetta
     */
    public void setDescription(String description) {
        if (description == null) {
            this.description = "";

        } else {
            this.description = description;
        }
    }

    /**
     * Metodo setter per il tempo necessario alla preparazione della ricetta.
     * 
     * @param timePreparation il tempo necessario alla preparazione
     * @throws InvalidInputException se il temmpo è <=0
     */
    public void setTimePreparation(int timePreparation) throws InvalidInputException {
        if (timePreparation <= 0) {
            throw new InvalidInputException("Il tempo di preparazione non puo essere uguale a zero o minore di 0",
                    "timePreparation");
        }
        this.timePreparation = timePreparation;
    }

    /**
     * Metodo setter per il tempo necessario alla cottura del cibo.
     * 
     * @param timeToBeCooked il tempo necessario alla cottura
     * @throws InvalidInputException se il tempo di cottura è <=0
     */
    public void setTimeToBeCooked(int timeToBeCooked) throws InvalidInputException {
        /**
         * solo < 0 perchè ci sono delle preparazioni che non hanno tempo
         * di cottura quindi zero è accettato
         */
        if (timeToBeCooked <= 0) {
            throw new InvalidInputException("Il tempo di cottura non puo eseere uguale a zero o minore di 0",
                    "timeToBeCooked");
        }
        this.timeToBeCooked = timeToBeCooked;
    }

    /**
     * Metodo che cambia il numero di porzioni e si assicura che il numero in input
     * sia positivo
     * 
     * @param numberPortions
     * @throws InvalidInputException se il numero è <=0
     */
    public void setNumberPortions(int numberPortions) throws InvalidInputException {
        if (numberPortions < 0) {
            throw new InvalidInputException("Il numero di porzioni deve essere maggiore di 0", "numberPortions");
        }
        this.numberPortions = numberPortions;
    }

    /**
     * Metodo che cambia la valutazione e si assicura che l'input sia compreso tra 1
     * e 5
     * 
     * @param valutation
     * @throws InvalidInputException se il numero non è compreso tra 1 e 5
     */
    public void setValutation(int valutation) throws InvalidInputException {
        if (valutation < 1 || valutation > 5) {
            throw new InvalidInputException("La valutazione deve essere compresa tra 1 e 5 (inclusi)", "valutation");
        }
        this.valutation = valutation;
    }

    /**
     * Metodo per l'aggiunta di un ingrediente alla lista di una ricetta
     * 
     * @param ingredient l'ingrediente da aggiungere
     * @param quantity   la quantità relativa all'ingrediente
     * @return true se è possibli aggiungere l'ingrediente,false altrimenti
     * @throws InvalidInputException per l'input non valido
     */
    public boolean addIngredient(Ingredient ingredient, double quantity) throws InvalidInputException {
        if (ingredient == null) {
            return false;
        }
        if (containsIngredient(ingredient)) {
            return false;
        }
        IngredientRecipe newIngredient = new IngredientRecipe(ingredient, quantity);
        list.add(newIngredient);
        return true;
    }

    /**
     * Metodo che permette la rimozione di un ingrediente dalla lista relativa alla
     * ricetta
     * 
     * @param ingredient l'ingrediente da rimuovere
     * @return true se l'ingrediente viene rimosso correttamente,false altrimenti
     */

    public boolean removeIngredient(Ingredient ingredient) {
        if (ingredient == null)
            return false;
        return list.removeIf(item -> item.getIngredient().equals(ingredient));

    }

    public boolean containsIngredient(Ingredient ingredient) {
        if (ingredient == null) {
            return false;
        }

        for (IngredientRecipe item : list) {
            if (item.getIngredient().getName().equalsIgnoreCase(ingredient.getName())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Metodo che aggiunge un passo di preparazione
     * 
     * @param step lo step da aggiungere
     */
    public void addStep(PreparationStep step) {
        if (step == null) {
            throw new IllegalArgumentException("Lo step di preparazione non può essere nullo.");
        }
        this.steps.add(step);
    }

    /**
     * Metodo che aggiunge un'intera lista di step di preparazione
     * 
     * @param newSteps il nuovo step da aggiungere
     */
    public void addListSteps(List<PreparationStep> newSteps) {
        if (newSteps == null) {
            throw new IllegalArgumentException("La lista di step non può essere vuota");
        }
        for (PreparationStep step : newSteps) {
            addStep(step);
        }
    }

    /**
     * Metodo che rimuove uno step di preparazione
     * 
     * @param step lo step da rimuovere
     * @return true se è stato rimosso correttamente,false altrimenti
     */
    public boolean removeStep(PreparationStep step) {
        if (step == null) {
            return false;
        }
        return this.steps.remove(step);
    }

    public int countMissingIngredients(List<Ingredient> ingredientAvailable) {
        int missing = 0;
        for (IngredientRecipe ingredient : list) {
            if (!(ingredientAvailable.contains(ingredient.getIngredient()))) {
                missing++;
            }
        }
        return missing;
    }
}
