package it.univaq.gui;
import java.io.IOException;

import it.univaq.business.UserProfileRepository;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
/**
 * Classe LogInController utilizzata per la pagina iniziale del sistema.
 * Viene utilizzata dall'utente per iniziare la creazione e la personalizzazione
 * del profilo.
 */
public class LogInController implements AlertInterface{
    @FXML TextField textName;
    @FXML TextField textSurname;

private final UserProfileRepository repo=new UserProfileRepository();
@FXML
private void verifyAccess(){
    String name=textName.getText().trim();
    String surname=textSurname.getText().trim();

if(nome.isEmpty()||cognome.isEmpty()){
    showAlarm("Errore","Attenzione: i campi 'nome' e 'cognome' sono obbligatori.Non puoi lasciarli vuoti",Alert.AlertType.WARNING);
    return;
}
try {
    UserProfile profilo=repo.carica();
    if(profilo!=null){
        if(profilo.getName().equalsIgnoreCase(nome) && profilo.getSurname().equalsIgnoreCase(cognome)){
            uploadWelcome();
        }
        else{
            showAlarm("Errore","Il nome o il cognome non corrispondono ad un profilo presente. Registrati per continuare.",Alert.AlertType.ERROR);
        }
    }
    else{
            showAlarm("Attenzione","Nessun profilo presente. Registrati per continuare.",Alert.AlertType.ERROR);
        }
} catch ( IOException e) {
    showAlarm("Errore","Impossibile leggere il file del progilo:"+e.getMessage(),Alert.AlertType.ERROR);
}

}

private void uploadWelcome(){
    try {
        Parent vista=FXMLLoader.load(getClass().getResource("/welcomeLPO.fxml"));
        textName.getScene().setRoot(vista);
        
    } catch (IOException e) {
    }
}

    
}
