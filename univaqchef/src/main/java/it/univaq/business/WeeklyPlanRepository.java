package it.univaq.business;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import it.univaq.exceptions.LoadErrorException;
import it.univaq.exceptions.SaveErrorException;
import it.univaq.model.WeeklyPlan;

/**
 * Classe WeeklyPlanRepository utilizzata per salvare tutti i piani settimanali
 * creati
 */
public class WeeklyPlanRepository extends DataModelSalvabile<WeeklyPlan> {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private static final WeeklyPlanRepository instance = new WeeklyPlanRepository();

    public static WeeklyPlanRepository getInstance() {
        return instance;
    }

    @Override
    public void save(WeeklyPlan weeklyPlan) throws SaveErrorException {
        if (weeklyPlan == null) {
            throw new SaveErrorException("Nessun piano settimanale da salvare");
        }
        LoggerService.getInstance().info("Salvataggio in corso del piano settimanale " + weeklyPlan.getStartDate());
        String nameFile = weeklyPlan.getStartDate().toString().toLowerCase().replaceAll("\\s+", "_") + ".json";
        File fileOutput = new File(nameFile);
        try {
            // Scrittura dell'oggetto Java su file JSON tramite Jackson
            objectMapper.writeValue(fileOutput, weeklyPlan);
            LoggerService.getInstance()
                    .info("Piano settimanale salvato con successo nel file: " + fileOutput.getName());

        } catch (IOException e) {
            LoggerService.getInstance().error("Errore durante il salvataggio su file: " + e.getMessage());
            throw new SaveErrorException("Impossibile salvare il piano: " + e.getMessage());
        }
    }

    public JsonNode load(LocalDate date) throws LoadErrorException {
        File file = new File(date + ".json");
        if (!file.exists()) {
            throw new LoadErrorException("Non esiste un piano per questa settimana: " + date);

        }
        try {
            return objectMapper.readTree(file).path("plan"); // restituisce solo la parte del piano perchè il resto non
                                                             // ci serve
        } catch (IOException e) {
            throw new LoadErrorException("Impossibile leggere il piano", e);
        }
    }
}
