package it.univaq.gui;

import it.univaq.model.Allergy;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;

public class Step2Controller implements DataInitializable<UserProfile>{
    @FXML private ComboBox<TypeDiet>comboDiet;
    @FXML private ComboBox<Allergy> comboAllergy;
    private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    comboDiet.getItems().setAll(TypeDiet.values());
    comboAllergy.getItems().setAll(Allergy.values());


}
@FXML 
private void step2(){
    if(comboDiet.getValue()!=null){
        user.getTypeDiet().add(comboDiet.getValue());

    }
    if(comboAllergy.getValue()!=null){
        user.getAllergies().add(comboAllergy.getValue());
    }
    ViewDispatcher.getInstance().renderView("step3",user);
}
@FXML 
private void goBack(){
    step2();
    ViewDispatcher.getInstance().renderView("step1", user);
}

    
}
