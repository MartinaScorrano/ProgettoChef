package it.univaq.business;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import it.univaq.model.WeeklyPlan;

/**
 * Classe WeeklyPlanRepository utilizzata per salvare tutti i piani settimanali
 * creati
 */
public class WeeklyPlanRepository extends DataModelSalvabile<WeeklyPlan> {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean salva(WeeklyPlan weeklyPlan) {
        if (weeklyPlan == null) {
            LoggerService.getInstance().error("Errore:impossibile salvare un piano settimanale inesistente");
            return false;
        }
        LoggerService.getInstance()
                .info("Salvataggio in corso del piano settimanale " + weeklyPlan.getStartDate());
        String nomeFile = weeklyPlan.getStartDate().toString().toLowerCase().replaceAll("\\s+", "_") + ".json";
        File fileOutput = new File(nomeFile);
        try {
            // Scrittura dell'oggetto Java su file JSON tramite Jackson
            objectMapper.writeValue(fileOutput, weeklyPlan);
            LoggerService.getInstance()
                    .info("Piano settimanale salvato con successo nel file: " + fileOutput.getName());
            return true;

        } catch (IOException e) {
            LoggerService.getInstance().error("Errore durante il salvataggio su file: " + e.getMessage());
            return false;
        }
    }
}
