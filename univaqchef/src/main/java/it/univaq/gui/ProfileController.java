package it.univaq.gui;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;


public class ProfileController implements DataInitializable<UserProfile>{
    @FXML private Label labelName;
    @FXML private Label labelSurname;
    @FXML private ListView<String> listTypeDiet;
    @FXML private ListView<String> listAllergies;
    @FXML private ListView<String> listSweetTreats;
    @FXML private Label labelNumberOfPeople;
    @FXML private Button buttonModifyProfile;
    @FXML private Button buttonUploadPlan;
private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    labelName.setText(user.getName());
    labelSurname.setText(user.getSurname());
    if(user.getTypeDiet().isEmpty()){
        listTypeDiet.getItems().add("Nessun elemento");
    }
    for(TypeDiet t:user.getTypeDiet()){
        listTypeDiet.getItems().add(t.toString());
    }
    if(user.getAllergies().isEmpty()){
        listAllergies.getItems().add("Nessun elemento");
    }
    for(Allergy a :user.getAllergies()){
        listAllergies.getItems().add(a.toString());
    }
    if(user.getSweetTreats().isEmpty()){
        listSweetTreats.getItems().add("Nessun elemento");
    }
    for(Ingredient i:user.getSweetTreats()){
        listSweetTreats.getItems().add(i.getName());
    }
    labelNumberOfPeople.setText(String.valueOf(user.getNumberOfPeople()));
}
@FXML
private void modifyProfile(){
    UserProfile user=ViewDispatcher.getInstance().getUser();
    ViewDispatcher.getInstance().renderView("registration",user);
}
@FXML
private void uploadPlan(){
    
}
}
