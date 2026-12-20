package it.univaq.gui;

import it.univaq.model.Allergy;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

public class Step2Controller implements DataInitializable<UserProfile>{
    @FXML private ListView<TypeDiet> listDiet;
    @FXML private ListView<Allergy> listAllergy;
    private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    listDiet.getItems().setAll(TypeDiet.values());
    listAllergy.getItems().setAll(Allergy.values());


}
@FXML 
private void step2(){
    if(listDiet.isEmpty()){
        user.getTypeDiet().add(listDiet.getValue());

    }
    if(listAllergy.getValue()!=null){
        user.getAllergies().add(listAllergy.getValue());
    }
    ViewDispatcher.getInstance().renderView("step3",user);
}
@FXML 
private void goBack(){
    step2();
    ViewDispatcher.getInstance().renderView("step1", user);
}

    
}
