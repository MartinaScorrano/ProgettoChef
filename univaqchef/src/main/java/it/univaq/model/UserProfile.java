package it.univaq.model;

import java.util.List;
import it.univaq.exceptions.InvalidInputException;

/**
 * Classe UserProfile utilizzata per la creazione del profilo utente
 * 
 */
public class UserProfile {
    public String name, surname;
    public List<Allergy> allergies;
    public List<TypeDiet> typeDiet;
    public int numberOfPeople;
    public List<Ingredient> sweetTreats;
    private static final int MAX_PEOPLE = 15;

    /**
     * Metodo costruttore della classe UserProfile
     * 
     * @param name           il nome dell'utente
     * @param surname        il cognome dell'utente
     * @param allergies      la lista delle eventuali allergie dell'utente
     * @param typeDiet       lista degli eventuali tipi di dieta seguiti dall'utente
     * @param numberOfPeople il numero di persone che compongono il nucleo familiare
     *                       dell'utente(in modo da avere le quantià settate già per
     *                       il numbero di persone predefinito)
     * @param sweetTreats    la lista degli ingredienti particolarmente amati
     *                       dall'utente
     * @throws InvalidInputExcdeption se almeno uno dei valori nel costruttore è non
     *                                valido
     */
    public UserProfile(String name, String surname, List<Allergy> allergies, List<TypeDiet> typeDiet,
            int numberOfPeople, List<Ingredient> sweetTreats) throws InvalidInputException {
        setName(name);
        setSurname(surname);
        this.allergies = allergies;
        this.typeDiet = typeDiet;
        setNumberOfPeople(numberOfPeople);
        this.sweetTreats = sweetTreats;
    }

    @Override
    public String toString() {
        return "Il profilo di " + name + surname +
                " ha le seguenti allergie: " + allergies
                + ",ha scelto il seguente tipo di dieta: " + typeDiet
                + " coccolandosi di tanto in tanto con i seguenti ingredienti preferiti: " +
                sweetTreats
                + " adattando le proprie ricette per il seguente numero di persone: " + numberOfPeople;

    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof UserProfile))
            return false;
        UserProfile user = (UserProfile) obj;
        return this.name.equals(user.getName()) && this.surname.equals(user.getSurname());
    }

    /**
     * Metodo getter per il nome dell'utente
     * 
     * @return il nome dell'utente
     */
    public String getName() {
        return name;
    }

    /**
     * Metodo getter per il cognome dell'utente
     * 
     * @return il cognome dell'utente
     */
    public String getSurname() {
        return surname;
    }

    /**
     * Metodo getter per le allergie
     * 
     * @return la lista delle allergie dell'utente
     */
    public List<Allergy> getAllergies() {
        return allergies;
    }

    /**
     * Metodo getter per i tipi di dieta seguite dall'utente
     * 
     * @return il tipo di diete seguite dall'utente
     */
    public List<TypeDiet> getTypeDiet() {
        return typeDiet;
    }

    /**
     * Metodo getter per gli sweet treats dell'utente
     * 
     * @return la lista degli sweet treats
     */
    public List<Ingredient> getSweetTreats() {
        return sweetTreats;
    }

    /**
     * Metodo getter per il numero di persone
     * 
     * @return il numero di persone del nucleo familiare dell'utente
     */
    public int getNumberOfPeople() {
        return numberOfPeople;
    }

    /**
     * Metodo setter per il nome dell'utente
     * 
     * @param name il nome dell'utente
     * @throws InvalidInputException se il nome è vuoto
     */
    public void setName(String name) throws InvalidInputException {
        if (name == null || name.isBlank()) {
            throw new InvalidInputException("Il nome non può essere vuoto", "name");
        }
        this.name = name;
    }

    /**
     * Metoo setter per il cognome dell'utente
     * 
     * @param surname il cognome dell'utente
     * @throws InvalidInputException se il cognome è vuoto
     */
    public void setSurname(String surname) throws InvalidInputException {
        if (surname == null || surname.isBlank()) {
            throw new InvalidInputException("Il cognome non può essere vuoto", "surname");
        }
        this.surname = surname;

    }

    /**
     * Metodo setter per il numero di persone
     * 
     * @param number il numero di persone che compongono il nucleo familiare
     *               dell'utente
     * @throws InvalidInputException se il numero è <=0 oppure supera il valore
     *                               massimo settato
     */
    public void setNumberOfPeople(int number) throws InvalidInputException {
        if (number <= 0) {
            throw new InvalidInputException("Il numero di persone deve essere positivo", "numberOfPeople");
        }
        if (number > MAX_PEOPLE) {
            throw new InvalidInputException(
                    "Mi dispiace ma il ricettario non è progettato per sfamare così tanti invitati! Vi conviene andare al ristorante!",
                    "numberOfPeople");
        }
        this.numberOfPeople = number;
    }

}
