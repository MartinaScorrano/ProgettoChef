package it.univaq.gui;
import it.univaq.business.UserProfileRepository;
import it.univaq.model.Ingredient;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Spinner;

public class Step3Controller implements DataInitializable<UserProfile>,AlertInterface {
    @FXML private Spinner<Integer> spinnerNumberOfPeople;
    @FXML private ListView<Ingredient> listSweetTreats;
private UserProfile user;
private final UserProfileRepository repo=UserProfileRepository.getInstance();

    
}
