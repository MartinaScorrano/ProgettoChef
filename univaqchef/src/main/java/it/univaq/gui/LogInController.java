package it.univaq.gui;
import java.io.IOException;

import it.univaq.business.LoggerService;
import it.univaq.business.UserProfileRepository;
import it.univaq.exceptions.ElementNotFoundException;
import it.univaq.exceptions.LoadErrorException;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
/**
 * Classe LogInController utilizzata per la pagina iniziale del sistema.
 * Viene utilizzata dall'utente per iniziare la creazione e la personalizzazione
 * del profilo.
 */
public class LogInController implements AlertInterface{
    @FXML private TextField textName;
    @FXML private TextField textSurname;

private final UserProfileRepository repo=new UserProfileRepository();

@FXML
private void verifyAccess(){
    String name=textName.getText().trim();
    String surname=textSurname.getText().trim();

if(name.isEmpty()||surname.isEmpty()){
    showAlarm("Errore","Attenzione: i campi 'nome' e 'cognome' sono obbligatori.Non puoi lasciarli vuoti",Alert.AlertType.WARNING);
    return;
}
try {
    UserProfile profile=repo.load(name,surname);
    if(profile!=null){
        if(profile.getName().equalsIgnoreCase(name) && profile.getSurname().equalsIgnoreCase(surname)){
            ViewDispatcher.getInstance().loggedIn(profile);  
        }
        else{
            showAlarm("Errore","Il nome o il cognome non corrispondono ad un profilo presente. Registrati per continuare.",Alert.AlertType.ERROR);
        }
    }
    else{
            showAlarm("Attenzione","Nessun profilo presente. Registrati per continuare.",Alert.AlertType.ERROR);
        }
} catch ( IOException|LoadErrorException e) {
    LoggerService.getInstance().error("Errore nella lettura del profilo");
    showAlarm("Errore","Impossibile caricare il profilo",Alert.AlertType.ERROR);
}
catch(ElementNotFoundException e){
    showAlarm("Profilo non trovato","Non esiste ancora un profilo con queste caratteristiche.Registrati per crearlo!",Alert.AlertType.INFORMATION);
}

}

@FXML
private void registration(){
    ViewDispatcher.getInstance().showRegistrationView();
}

    
}
