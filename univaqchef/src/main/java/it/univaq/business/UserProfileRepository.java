package it.univaq.business;

import java.util.ArrayList;
import java.util.List;

import it.univaq.exceptions.*;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.IngredientCategory;
import it.univaq.model.Measurement;
import it.univaq.model.TypeDiet;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

import it.univaq.model.UserProfile;

public class UserProfileRepository extends DataModelSalvabile<UserProfile> {
    private final ObjectMapper objectMapper;

    public UserProfileRepository() {
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public void save(UserProfile userProfile) throws SaveErrorException{
        if (userProfile == null) {
            throw new SaveErrorException("Impossibile salvare un profilo utente inesistente");
        }
        LoggerService.getInstance().info("Salvataggio in corso del profilo utente di " + userProfile.getName());
        File fileOutput = new File("profilo_utente.json");
        try {
            // Scrittura dell'oggetto Java su file JSON tramite Jackson
            objectMapper.writeValue(fileOutput, userProfile);
            LoggerService.getInstance().info("Profilo utente salvato con successo nel file: " + fileOutput.getName());

        } catch (IOException e) {
            LoggerService.getInstance() .error("Errore durante il salvataggio su file: " + e.getMessage());
            throw new SaveErrorException("Impossibile salvare il profilo utente: "+e.getMessage());
        }
    }

    public UserProfile load() throws ElementNotFoundException,LoadErrorException {
        File file = new File("profilo_utente.json");

        if (!file.exists()) {
            throw new ElementNotFoundException("Nessun profilo utente esistente");
        }
        try{

        JsonNode root = objectMapper.readTree(file);

        if (root == null || !root.isObject()) {
            throw new LoadErrorException("File del profilo non valido");
        }

        String name = root.path("name").asText();
        String surname = root.path("surname").asText();
        int numberOfPeople = root.path("numberOfPeople").asInt();

        List<Allergy> allergies = new ArrayList<>();

        for (JsonNode node : root.path("allergies")) {
            allergies.add(
                    Allergy.valueOf(node.asText()));
        }

        List<TypeDiet> diets = new ArrayList<>();

        for (JsonNode node : root.path("typeDiet")) {
            diets.add(TypeDiet.valueOf(node.asText()));
        }

        List<Ingredient> favorites = new ArrayList<>();

        for (JsonNode node : root.path("sweetTreats")) {
            /**
             * Questo blocco try catch è stato inserito per gestire l'eccezione
             * InvalidInputException
             * la quale parte dalla classe Ingredient in questo modo:
             * 
             * setCalories -> public Ingredient (perchè nel costruttore per istanziare il
             * campo calorie si usa il metodo setter che effettua il controllo) -> chiamata
             * in questo metodo
             */
            try {
                Ingredient ingrediente = new Ingredient(node.path("name").asText(),
                        Measurement.valueOf(node.path("measure").asText()), node.path("calories").asDouble(),
                        IngredientCategory.valueOf(node.path("category").asText()));

                for (JsonNode allergy : node.path("allergies")) {
                    ingrediente.addAllergy(Allergy.valueOf(allergy.asText()));
                }
                favorites.add(ingrediente);
            } catch (InvalidInputException e) {
                throw new IOException("Dati ingrediente non validi nel file JSON: " + e.getMessage(), e);
            }
        }

        // Ricostruisce il profilo utente
        return new UserProfile(
                name,
                surname,
                allergies,
                diets,
                numberOfPeople,
                favorites);
        }}}

