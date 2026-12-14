package it.univaq.business;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.LoadErrorException;
import it.univaq.exceptions.SaveErrorException;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientCategory;
import it.univaq.model.Measurement;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;

public class UserProfileRepository extends DataModelSalvabile<UserProfile> {
    private final ObjectMapper objectMapper;
    private static final UserProfileRepository instance=new UserProfileRepository();
    
    public static UserProfileRepository getInstance(){
        return instance;
    }

    public UserProfileRepository() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public void save(UserProfile userProfile) throws SaveErrorException{
        if (userProfile == null) {
            throw new SaveErrorException("Impossibile salvare un profilo utente inesistente");
        }
        LoggerService.getInstance().info("Salvataggio in corso del profilo utente di " + userProfile.getName());
        File fileOutput = profileName(userProfile.getName(),userProfile.getSurname());
        try {
            // Scrittura dell'oggetto Java su file JSON tramite Jackson
            objectMapper.writeValue(fileOutput, userProfile);
            LoggerService.getInstance().info("Profilo utente salvato con successo nel file: " + fileOutput.getName());

        } catch (IOException e) {
            LoggerService.getInstance() .error("Errore durante il salvataggio su file: " + e.getMessage());
            throw new SaveErrorException("Impossibile salvare il profilo utente: "+e.getMessage());
        }
    }

    public UserProfile load(String name,String surname) throws ElementNotFoundException,LoadErrorException,IOException {
        File file = profileName(name,surname);

        if (!file.exists()) {
            throw new ElementNotFoundException("Nessun profilo utente esistente");
        }
        try{

        JsonNode root = objectMapper.readTree(file);

        if (root == null || !root.isObject()) {
            throw new LoadErrorException("File del profilo non valido");
        }

        String nome = root.path("name").asText();
        String cognome = root.path("surname").asText();
        int numberOfPeople = root.path("numberOfPeople").asInt();

        List<Allergy> allergies = new ArrayList<>();

        for (JsonNode node : root.path("allergies")) {
            allergies.add(Allergy.valueOf(node.asText()));
        }

        List<TypeDiet> diets = new ArrayList<>();

        for (JsonNode node : root.path("typeDiet")) {
            diets.add(TypeDiet.valueOf(node.asText()));
        }

        List<Ingredient> favorites = new ArrayList<>();

        for (JsonNode node : root.path("sweetTreats")) {
            Ingredient ingrediente = new Ingredient(node.path("name").asText(),
            Measurement.valueOf(node.path("measure").asText()), node.path("calories").asDouble(),
            IngredientCategory.valueOf(node.path("category").asText()));

            for (JsonNode allergy : node.path("allergies")) {
             ingrediente.addAllergy(Allergy.valueOf(allergy.asText()));
                }
                favorites.add(ingrediente);
            }
            return new UserProfile(name,surname,allergies,diets,numberOfPeople,favorites);
            } catch (InvalidInputException|IOException|IllegalArgumentException e) {
                LoggerService.getInstance().error("Errore durante il caricamento del profilo");
                throw new IOException("Dati ingrediente non validi nel file JSON: " + e.getMessage(), e);
            }
        }
public boolean exists(String name,String surname){
    return profileName(name,surname).exists();
}
private File profileName(String name,String surname){
    return new File((name+"_"+surname+"_profilo.json").toLowerCase());
}
}

       
        

