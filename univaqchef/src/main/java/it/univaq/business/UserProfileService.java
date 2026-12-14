package it.univaq.business;

import java.io.IOException;
import java.util.ArrayList;

import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.LoadErrorException;
import it.univaq.exceptions.SaveErrorException;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;

/** 
 * Servizio per la gestione del profilo utente.
*/

public class UserProfileService {
    private final UserProfileRepository userRepo;

    public UserProfileService(UserProfileRepository userRepo) {
        if (userRepo == null) {
            throw new IllegalArgumentException("Repository non valida");
        }
        this.userRepo = userRepo;
    }

    public UserProfile createProfile(String name, String surname, int numberOfPeople) throws InvalidInputException{
        if (name == null || name.isBlank() || surname == null || surname.isBlank()) {
            throw new InvalidInputException("Nome e cognome non possono essere vuoti");
        }
        if (numberOfPeople <= 0) {
            throw new InvalidInputException("Il numero di persone deve essere positivo");
        }

         return new UserProfile(name.trim(), surname.trim(), new ArrayList<>(), new ArrayList<>(), numberOfPeople, new ArrayList<>());
    }

    public void editName(UserProfile profile, String name, String surname) throws InvalidInputException,ElementNotFoundException {
        checkProfile(profile);

        if (name == null || name.isBlank() || surname == null || surname.isBlank()) {
            throw new InvalidInputException("Nome e cognome non possono essere vuoti");
        }

        profile.setName(name.trim());
        profile.setSurname(surname.trim());
    }

    public void changeTotalOfPeople(UserProfile profile, int numberOfPeople)throws InvalidInputException,ElementNotFoundException {
        checkProfile(profile);

        if (numberOfPeople <= 0) {
            throw new InvalidInputException("Il numero di persone deve essere positivo.","numberOfPeople");
        }
        profile.setNumberOfPeople(numberOfPeople);
    }

    public boolean addAllergy(UserProfile profile, Allergy allergy) throws InvalidInputException,ElementNotFoundException{
        checkProfile(profile);

        if (allergy == null) {
            throw new InvalidInputException("Allergene non valida","allergy");
        }

        if (profile.getAllergies().contains(allergy)) {
            return false;
        }
        return profile.getAllergies().add(allergy);
    }

     public boolean removeAllergy(UserProfile profile, Allergy allergy)throws ElementNotFoundException {
        checkProfile(profile);
        return profile.getAllergies().remove(allergy);
    }

     public boolean addDiet(UserProfile profile, TypeDiet diet) throws InvalidInputException,ElementNotFoundException{
        checkProfile(profile);
        if (diet == null) {
            throw new InvalidInputException("Dieta non valida","diet");
        }

        if (profile.getTypeDiet().contains(diet)) {
            return false;
        }

        return profile.getTypeDiet().add(diet);
    }

    public boolean removeDiet(UserProfile profile, TypeDiet diet)throws ElementNotFoundException {
        checkProfile(profile);
        return profile.getTypeDiet().remove(diet);
    }

     public boolean addFavoriteIngredient(UserProfile profile, Ingredient ingredient)throws InvalidInputException,ElementNotFoundException {
        checkProfile(profile);

        if (ingredient == null) {
            throw new InvalidInputException("Ingrediente non valido","ingredient");
        }

        if (profile.getSweetTreats().contains(ingredient)) {
            return false;
        }

        return profile.getSweetTreats().add(ingredient);
    }

    public boolean removeFavoriteIngredient(UserProfile profile, Ingredient ingredient)throws ElementNotFoundException {

        checkProfile(profile);
        return profile.getSweetTreats().remove(ingredient);
    }

    public void saveProfile(UserProfile profile) throws ElementNotFoundException,SaveErrorException{
        checkProfile(profile);
        userRepo.save(profile);
    }
    
    /**
    * Carica il profilo utente salvato.
    *
    * @return il profilo oppure null
    *         se non è ancora stato creato
    */
    public UserProfile loadProfile(UserProfile user) throws IOException,LoadErrorException,ElementNotFoundException {
    return userRepo.load(user.getName(),user.getSurname());
    }
    

    private void checkProfile(UserProfile profile) throws ElementNotFoundException {
        if (profile == null) {
            throw new ElementNotFoundException("Profilo utente non valido:questo profilo non esiste");
        }
    }

}
