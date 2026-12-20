package it.univaq.gui;

import java.util.ArrayList;

import it.univaq.business.UserProfileRepository;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class Step1Controller implements DataInitializable<UserProfile>,AlertInterface{
   @FXML private TextField textName;
   @FXML private TextField textSurname;
   @FXML private Button buttonGo;
private final UserProfileRepository repo=UserProfileRepository.getInstance();
private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    if(user!=null){
        textName.setText(user.getName());
        textSurname.setText(user.getSurname());
    }
}
@FXML
private void step1(){
    String name=textName.getText().trim();
    String surname=textSurname.getText().trim();
    if(repo.exists(name,surname)){
        showAlarm("Esiste già un profilo con questo nome e cognome","Attenzione",Alert.AlertType.WARNING);
        return;
    }
    try {
        if(user==null){
            user=new UserProfile(name,surname,new ArrayList<>(),new ArrayList<>(),1,new ArrayList<>());
        }
        else{
            user.setName(name);
            user.setSurname(surname);
        }
        
    } catch (InvalidInputException e) {
        showAlarm(e.getMessage(),"Dati non validi",Alert.AlertType.WARNING);
    }


}

@FXML
private void goForward(){
    ViewDispatcher.getInstance().renderView("step2",user);
}
}
