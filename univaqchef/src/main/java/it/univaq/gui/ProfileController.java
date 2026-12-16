package it.univaq.gui;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;


public class ProfileController implements DataInitializable<UserProfile>{
    @FXML private Label nameLabel;
    @FXML private Label surnameLabel;
    @FXML private FlowPane dietPane;
    @FXML private FlowPane allergyPane;
    @FXML private FlowPane sweetTreatsPane;
    @FXML private Label numerOfPeopleLabel;
    @FXML private Button modifyProfile;
    @FXML private Button uploadPlan;
private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    nameLabel.setText(user.getName());
    surnameLabel.setText(user.getSurname());
    numerOfPeopleLabel.setText(String.valueOf(user.getNumberOfPeople()));
    for(Allergy a:user.getAllergies()){
        allergyPane.getChildren().add(new Label(a.toString()));
    }
    for(TypeDiet d:user.getTypeDiet()){
        dietPane.getChildren().add(new Label(d.toString()));
    }
    for(Ingredient i:user.getSweetTreats()){
        sweetTreatsPane.getChildren().add(new Label(i.getName()));
    }
    

}
@FXML
private void modifyProfile(){

} 
@FXML 
private void uploadPlan(){

}
}
