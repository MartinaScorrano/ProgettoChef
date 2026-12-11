package it.univaq.gui;
import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;


public class WelcomeController {
@FXML
    private void access(){
        ViewDispatcher.getInstance().showAccessView();
}
@FXML 
private void registration(){
    ViewDispatcher.getInstance().showRegistrationView(stage);;
}
}
