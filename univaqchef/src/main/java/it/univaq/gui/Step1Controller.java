package it.univaq.gui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Step1Controller {
    @FXML  TextField textName;
    @FXML TextField textSurname;
     @FXML Button buttonAvanti;
@FXML 
private void step1(){
    String nome=textName.getText().trim();
    String cognome=textSurname.getText().trim();
if(nome.isEmpty()||cognome.isEmpty()){
    showAlert("I campi 'nome' e 'cognome' non possono essere vuoti.Procedi a riempirli.",Alert.AlertType.WARNING);
    return;
}
try {
    Parent vista=FXMLLoader.load(getClass().getResource("/step2login.fxml"));
    buttonAvanti.getScene().setRoot(vista);
} catch (IOException e) {
}


}
private void showAlert(String messaggio,Alert.AlertType tipo) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(messaggio);
        alert.showAndWait();
    }
    
}
