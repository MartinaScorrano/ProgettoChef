package it.univaq.gui;
import it.univaq.business.IngredientRepository;
import it.univaq.business.UserProfileRepository;
import it.univaq.exceptions.InvalidInputException;
import it.univaq.exceptions.SaveErrorException;
import it.univaq.model.Ingredient;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;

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
    spinnerNumberOfPeople.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, MAX_PEOPLE, user.getNumberOfPeople()));
    listSweetTreats.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    for(Ingredient ingredient:repoIngredient.getAllIngredient()){
        listSweetTreats.getItems().add(ingredient.getName());
        if(user.getSweetTreats().contains(ingredient)){
            listSweetTreats.getSelectionModel().select(ingredient.getName());
        }

}
}
@FXML
private void step3(){
    try {
        user.setNumberOfPeople(spinnerNumberOfPeople.getValue());
        //per evitare di copiare ingredienti quando si torna indietro sulla pagina
        user.getSweetTreats().clear();
        //per aggiungere solo gli ingredienti selezionati dall'utente
        for(Ingredient i:repoIngredient.getAllIngredient()){
            if(listSweetTreats.getSelectionModel().getSelectedItems().contains(i.getName())){
                user.getSweetTreats().add(i);
            }
        }
        repo.save(user);
        ViewDispatcher.getInstance().loggedIn(user);
        } catch (InvalidInputException e) {
            showAlarm(e.getMessage(), "Dati non validi",Alert.AlertType.WARNING);
    }catch(SaveErrorException ex){
        showAlarm(ex.getMessage(),"Salvataggio non riuscito",Alert.AlertType.ERROR);
    }

    
}
@FXML
private void goBack(){
    try {
        user.setNumberOfPeople(spinnerNumberOfPeople.getValue());
        //per evitare di copiare ingredienti quando si torna indietro sulla pagina
        user.getSweetTreats().clear();
        //per aggiungere solo gli ingredienti selezionati dall'utente
        for(Ingredient i:repoIngredient.getAllIngredient()){
            if(listSweetTreats.getSelectionModel().getSelectedItems().contains(i.getName())){
                user.getSweetTreats().add(i);
            }
        }
        ViewDispatcher.getInstance().renderView("step2",user);
        } catch (InvalidInputException e) {
            showAlarm(e.getMessage(), "Dati non validi",Alert.AlertType.WARNING);

}
    
}
}
