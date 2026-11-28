package it.univaq.gui;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;


public class WelcomeController {
    @FXML private Button buttonAccedi;
    @FXML private Button buttonRegistrati;
@FXML
    private void accedi(){
        try {
            Parent vista=FXMLLoader.load(getClass().getResource("/logIn.fxml"));
            buttonAccedi.getScene().setRoot(vista);
            
        } catch (IOException e) {

        }
}
@FXML 
private void registrati(){
    try {
        Parent vista=FXMLLoader.load(getClass().getResource("/registrati.fxml"));
        buttonRegistrati.getScene().setRoot(vista);
    } catch (IOException e) {
    }
}
}
