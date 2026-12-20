package it.univaq.gui;
import java.util.stream.Collectors;

import it.univaq.business.IngredientRepository;
import it.univaq.business.UserProfileRepository;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.SaveErrorException;
import javafx.scene.control.Alert;

public class Step3Controller implements DataInitializable<UserProfile>,AlertInterface {
    @FXML private Spinner<Integer> spinnerNumberOfPeople;
    @FXML private ListView<String> listSweetTreats;
    private static final int MAX_PEOPLE=15;
private UserProfile user;
private final UserProfileRepository repo=UserProfileRepository.getInstance();
private final IngredientRepository repoIngredient=IngredientRepository.getInstance();
@Override
public void initializeData(UserProfile user){
    this.user=user;
    spinnerNumberOfPeople.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, MAX_PEOPLE));
    listSweetTreats.getItems().setAll(repoIngredient.getAllIngredient().stream().map(i->i.getName()).collect(Collectors.toList()));
    listSweetTreats.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

}
@FXML
private void save(){
    try {
        repo.save(user);
        ViewDispatcher.getInstance().loggedIn(user);
    } catch (InvalidInputException e) {
        showAlarm(e.getMessage(),"Dati non validi",Alert.AlertType.WARNING);
    }
    catch(SaveErrorException ex){
        


    }
}
    
}
