package it.univaq.gui;
import javafx.fxml.FXML;


public class WelcomeController {
@FXML
    private void access(){
        ViewDispatcher.getInstance().showAccessView();
}
@FXML 
private void registration(){
    ViewDispatcher.getInstance().showRegistrationView();
}
}
