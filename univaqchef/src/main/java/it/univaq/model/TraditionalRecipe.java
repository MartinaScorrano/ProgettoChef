package it.univaq.model;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe TraditionaRecipe che individua una ricetta tipica di una determinata
 * tradizione per permettere all'utente non solo di cucinare ma di apprendere
 * anche
 * delle nozioni storiche e chicche culturali
 * 
 */
public class TraditionalRecipe extends BaseRecipe {
    public Region originRegion;
    public String historyNotes, suggestedWine;

    /**
     * Metodo costruttore della classe TraditionalRecipe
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
     * @param originRegion    la regione d'origine della ricetta
     * @param historyNotes    alcune note storiche legate alla ricetta
     * @param suggestedWine   il vino suggerito come accompagnamento alla ricetta
     * @throws InvalidInputException se almeno uno dei valori passati al costruttore non è valido
     */
    public TraditionalRecipe(String title, String description, int timePreparation,
            int timeToBeCooked, int numberPortions, int valutation, Difficulty difficulty, PlateCategory category,
            Region originRegion, String historyNotes, String suggestedWine) throws InvalidInputException {
        super(title, description, timePreparation, timeToBeCooked, numberPortions, valutation, difficulty,
                category);
        this.originRegion = originRegion;
        this.historyNotes = historyNotes;
        this.suggestedWine = suggestedWine;

    }

    /**
     * Metodo getter per la regione d'origine
     * 
     * @return la regione d'origine
     */
    public Region getOriginRegion() {
        return originRegion;
    }

    /**
     * Metodo getter per le nozioni storiche
     * 
     * @return le nozioni storiche
     */
    public String getHistoryNotes() {
        return historyNotes;
    }

    /**
     * Metodo getter per il vino di accompagnamento suggerito
     * 
     * @return il vino suggerito
     */
    public String getSuggestedWine() {
        return suggestedWine;
    }

    /**
     * Metodo setter per la regione d'origine
     * 
     * @param region la regione d'origine del piatto
     */
    public void setOriginRegion(Region region) {
        this.originRegion = region;
    }

    /**
     * Metodo setter per le nozioni storiche
     * 
     * @param notions le nozioni storiche sul piatto tradizionale
     */
    public void setHistoryNotes(String notions) {
        this.historyNotes = notions;
    }

    /**
     * Metodo setter per il vino suggerito
     * 
     * @param wine il vino di accompagnamento suggerito
     */
    public void setSuggestedWine(String wine) {
        this.suggestedWine = wine;
    }

}
