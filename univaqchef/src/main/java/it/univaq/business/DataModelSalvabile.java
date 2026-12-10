package it.univaq.business;
import it.univaq.exceptions.SaveErrorException;

/**
 * Classe astratta DataModelSalvabile per utilizzata per rappresentare la logica
 * di salvataggio generica per un tipo T
 * 
 * @param <T> il tipo generico da salvare
 */
public abstract class DataModelSalvabile<T> implements Salvabile<T> {
    /**
     * Metodo utilizzato per avvisi durante il salvataggio dei dati
     * 
     * @param message il messaggio stampato sulla console per il salvataggio
     */

    /* Implementare Log4j per stampare qualsiasi cosa nel programma */
    protected void log(String message) {
        LoggerService.getInstance().info(message);
    }

    @Override
    public abstract void save(T entity) throws SaveErrorException;

}
