package it.univaq.gui;

import it.univaq.model.Allergy;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;

public class Step2Controller implements DataInitializable<UserProfile>{
    @FXML private ListView<TypeDiet> listDiet;
    @FXML private ListView<Allergy> listAllergy;
    private UserProfile user;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    listDiet.getItems().setAll(TypeDiet.values());
    listAllergy.getItems().setAll(Allergy.values());
    listDiet.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    listAllergy.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    //se cambiamo pagina e torniamo indietro dovrà mantenere le scelte già fatte,quindi:
    for(TypeDiet diet:user.getTypeDiet()){
        listDiet.getSelectionModel().select(diet);
    }
    for(Allergy allergy:user.getAllergies()){
        listAllergy.getSelectionModel().select(allergy);
    }


}
@FXML 
private void step2(){
    user.getTypeDiet().clear(); //altrimenti quando torna indietro e riseleziona le stesse diete vengono copiate più volte
    user.getTypeDiet().addAll(listDiet.getSelectionModel().getSelectedItems());
    user.getAllergies().clear();
    user.getAllergies().addAll(listAllergy.getSelectionModel().getSelectedItems());
    ViewDispatcher.getInstance().renderView("step3",user);
}
@FXML 
private void goBack(){
    user.getTypeDiet().clear(); //altrimenti quando torna indietro e riseleziona le stesse diete vengono copiate più volte
    user.getTypeDiet().addAll(listDiet.getSelectionModel().getSelectedItems());
    user.getAllergies().clear();
    user.getAllergies().addAll(listAllergy.getSelectionModel().getSelectedItems());
    ViewDispatcher.getInstance().renderView("step1", user);
}

    
}
