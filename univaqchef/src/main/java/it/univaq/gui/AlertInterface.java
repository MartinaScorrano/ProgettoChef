package it.univaq.gui;
import javafx.scene.control.Alert;

/**
 * Intrefaccia utilizzata per definire un metodo di default per la stampa di messaggi 
 * su interfaccia
 * AlertInterface
 */
public interface AlertInterface {
    /**
     * Metodo di default per mostrare messaggi
     * @param messaggio il contenuto del messaggio
     * @param titolo l'header text del messaggio
     * @param tipo il tipo di messaggio
     */
    default void showAlarm(String message,String title,Alert.AlertType type){
         Alert alert=new Alert(type);
          alert.setHeaderText(title);
          alert.setContentText(message);
          alert.showAndWait();
}

    }
    

