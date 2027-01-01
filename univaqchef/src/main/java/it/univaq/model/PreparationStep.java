package it.univaq.model;

import it.univaq.exceptions.InvalidInputException;

/**
 * Classe PreparationStep utilizzata per la creazione degli step di
 * preparazione legati alle ricette
 */
public class PreparationStep {
    private int orderNumber;
    private String description;
    private int time;

    /**
     * Metodo costruttore della classe PreparationSteo
     * 
     * @param orderNumber il numero d'ordine associato allo step
     * @param description la descrizione dei passi da seguire in quello step
     * @param time        il tempo necessario al completamento della task nello step
     */
    public PreparationStep(int orderNumber, String description, int time) throws InvalidInputException {
        setOrderNumber(orderNumber);
        setDescription(description);
        setTime(time);
    }

    @Override
    public String toString() {
        return "Allo step numero " + orderNumber + "svolgere la seguente azione: " +
                description + ". Il tempo necessario al completamento di questo step è di " + time + " minuti.";

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof PreparationStep))
            return false;
        PreparationStep p = (PreparationStep) obj;
        return this.description.equals(p.getDescription()) && this.orderNumber == p.getOrderNumber();

    }

    /**
     * Metodo getter per la descrizione dello step
     * 
     * @return la descrizione dello step
     */
    public String getDescription() {
        return description;
    }

    /**
     * Metodo getter per il numero di ordine
     * 
     * @return il numero dello step
     */
    public int getOrderNumber() {
        return orderNumber;
    }

    /**
     * Metodo getter per il tempo impiegato
     * 
     * @return il tempo da impiegare per effettuare l'azione nello step
     */
    public int getTime() {
        return time;
    }

    /**
     * Metodo setter per la descrizione nello step
     * 
     * @param description la descrizione dello step
     * @throws InvalidInputException se il valore passato è vuoto
     */
    public void setDescription(String description) throws InvalidInputException {
        if (description == null || description.isBlank()) {
            throw new InvalidInputException("La descrizione dello step non può essere vuota", "description");
        }
        this.description = description;
    }

    /**
     * Metodo setter per il numero d'ordine dello step
     * 
     * @param order il numero d'ordine dello step
     * @throws InvalidInputException se il valore dell'ordine è <=o
     */
    public void setOrderNumber(int order) throws InvalidInputException {
        if (order <= 0) {
            throw new InvalidInputException("Il numero dell'ordine deve essere maggiore di 0", "orderNumber");

        }
        this.orderNumber = order;
    }

    /**
     * Metodo setter per il tempo impiegato per lo step
     * 
     * @param time il tempo da impiegare per la realizzazione dello step
     * @throws InvalidInputException se il valore del tempo è <=0
     */
    public void setTime(int time) throws InvalidInputException {
        if (time <= 0) {
            throw new InvalidInputException("Il tempo dello step non può essere negativo", "time");
        }
        this.time = time;
    }
}
