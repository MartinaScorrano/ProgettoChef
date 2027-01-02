package it.univaq.gui;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
/**
 * Metodo per cambiare schermata nel layout non appena l'utente interagisce con uno
 * dei bottoni sulla barra del menù
 * LayoutController
 */
public class LayoutController implements DataInitializable<UserProfile>{
    private UserProfile user;
    
@Override
public void initializeData(UserProfile user) {
        this.user = user;
    }
@FXML
private void openCookBook(){
    ViewDispatcher.getInstance().renderView("ricettario",user);
}
@FXML
private void openProfile(){
    System.out.println("CLICK SU APRI PROFILO");
    ViewDispatcher.getInstance().renderView("profilo",user);
}
@FXML
private void openYourPlans(){
    ViewDispatcher.getInstance().renderView("iTuoiPiani",user);
}
    
}
