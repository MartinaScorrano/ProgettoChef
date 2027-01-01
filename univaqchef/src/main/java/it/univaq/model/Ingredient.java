package it.univaq.model;

import java.util.Set;
import java.util.TreeSet;

import it.univaq.exceptions.InvalidInputException;

/**
 * La classe Ingredient viene utilizzata per la creazione di ingredienti
 * necessari nelle liste della spesa e nelle ricette
 */
public class Ingredient {
    private String name;
    private final Measurement measure;
    private double calories;
    private IngredientCategory category;
    private Set<Allergy> allergies;

    /**
     * Metodo costruttore della classe Ingredient
     * 
     * @param name      il nome dell'ingrediente
     * @param measure   il tipo di unità di misura dell'ingrediente
     * @param calories  le calorie associate all'ingrediente
     * @param category  la categoria associata all'ingrediente
     * @param allergies un set di allergie legate all'ingrediente
     */
    public Ingredient(String name, Measurement measure, double calories, IngredientCategory category)
            throws InvalidInputException {
        if (measure == null)
            throw new InvalidInputException("Unità di misura non valida!");
        this.measure = measure;
        setName(name);
        setCalories(calories);
        setCategory(category);
        this.allergies = new TreeSet<>();
    }

    /**
     * Metodo getter per il nome dell'ingrediente
     * 
     * @return il nome dell'ingrediente
     */
    public String getName() {
        return name;
    }

    /**
     * (non-Javadoc)
     * Non sarebbe meglio scriverlo in maniera esplicita,tipo in questo modo:
     * public boolean equals(Object o){
     * if(this==o) return true;
     * if(!(o instanceof Ingredient)) return false;
     * Ingredient i=(Ingredient) o;
     * return this.getName().equals(i.getName())&&
     * this.getCategory().equals(i.getCategory());
     * }
     * 
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        return o instanceof Ingredient i
                && name != null
                && name.equalsIgnoreCase(i.name);
    }

    @Override
    public int hashCode() {
        return name != null ? name.toLowerCase().hashCode() : 0;
    }

    @Override
    public String toString() {
        return "L'ingrediente " + name + " solitamente espresso in " + measure
                + " contiene un totale di " +
                calories +
                " kcal. Appartiene alla categoria " + category +
                " e contiene le seguenti allergie: " + allergies;
    }

    /**
     * Metodo getter per le calorie di un ingrediente
     * 
     * @return le calorie di un ingrediente
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Metodo getter per l' unità di misura dell'ingrediente
     * 
     * @return l'unità di misura dell'ingrediente
     */
    public Measurement getMeasure() {
        return measure;
    }

    /**
     * Metodo getter per la categoria dell'ingrediente
     * 
     * @return la categoria dell'ingrediente
     */
    public IngredientCategory getCategory() {
        return category;
    }

    /**
     * Metodo getter per le allergie legate all'ingrediente
     * 
     * @return le allergie legate all'ingrediente
     */
    public Set<Allergy> getAllergies() {
        return Set.copyOf(allergies);
    }

    /**
     * Metodo setter per il nome dell'ingrediente
     * 
     * @param name il nome dell'ingrediente
     */
    public void setName(String name) throws InvalidInputException {
        if (name == null || name.isBlank())
            throw new InvalidInputException("Inserimento del nome non valido!", "name");
        this.name = name;
    }

    /**
     * Metodo setter per l'inserimento di calorie
     * 
     * @param calories le calorie associate all'ingrediente
     * @throws InvalidInputException se le calorie sono <0
     */
    public void setCalories(double calories) throws InvalidInputException {
        if (calories < 0 || !Double.isFinite(calories)) {
            throw new InvalidInputException("Non è un numero valido di calorie!", "calories");
        }
        this.calories = calories;
    }

    /**
     * Metodo setter per la categoria dell'ingrediente
     * 
     * @param category la categoria dell'ingrediente
     * @throws InvalidInputException se la categoria è vuota
     */

    public void setCategory(IngredientCategory category) throws InvalidInputException {
        if (category == null)
            throw new InvalidInputException("Categoria non valida!", "category");
        this.category = category;
    }

    /**
     * Metodo setter degli allergeni
     * 
     * @param allergies le allergie legate all'ingrediente
     * @throws InvalidInputException se le allergie in input sono non valide
     */

    public void setAllergies(Set<Allergy> allergies) throws InvalidInputException {
        if (allergies == null || allergies.stream().anyMatch(a -> a == null))
            throw new InvalidInputException("Insieme non valido!");
        this.allergies = new TreeSet<>(allergies);
    }

    // creato un nuovo metodo per Populate visto che ho reso diversi attributi
    // privati e inaccessibli a populate per il compile

    public void addAllergy(Allergy newAllergen) throws InvalidInputException {
        if (newAllergen == null) {
            throw new InvalidInputException("Non è un allergene valido!", "allergy");
        }
        allergies.add(newAllergen);
    }

}
