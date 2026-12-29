package it.univaq.gui;
import java.time.DayOfWeek;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.JsonNode;

import it.univaq.business.WeeklyPlanRepository;
import it.univaq.exceptions.LoadErrorException;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.Meal;
import it.univaq.model.TypeDiet;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;


public class ProfileController implements DataInitializable<UserProfile>,AlertInterface{
    @FXML private Label labelName;
    @FXML private Label labelSurname;
    @FXML private ListView<String> listTypeDiet;
    @FXML private ListView<String> listAllergies;
    @FXML private ListView<String> listSweetTreats;
    @FXML private Label labelNumberOfPeople;
    @FXML private Button buttonModifyProfile;
    @FXML private Button buttonUploadPlan;
    @FXML private DatePicker datePastPlan;
    @FXML private GridPane gridPastPlan;
    private static final Meal[] ROWS={Meal.BREAKFAST,Meal.LUNCH,Meal.SNACK,Meal.DINNER};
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
    if(datePastPlan.getValue()==null){
        return;
    }
    //se l'utente dovesse scegliere una data nella settimana del piano passato, dobbiamo riottenere la data
    //del lunedì,quindi:
    LocalDate mondayOfThePastWeek=datePastPlan.getValue().with(DayOfWeek.MONDAY);
    for(Node node:gridPastPlan.getChildren()){
        if(node instanceof VBox cell){
            cell.getChildren().clear();

        }
    }
    try{
        JsonNode plan = WeeklyPlanRepository.getInstance().load(mondayOfThePastWeek);
        for(Node n:gridPastPlan.getChildren()){
        if(n instanceof VBox cell){
            DayOfWeek day=DayOfWeek.of(GridPane.getColumnIndex(cell));
            Meal meal=Meal.values()[GridPane.getRowIndex(cell)-1];
            for(JsonNode recipe:plan.path(day.name()).path(meal.name())){
                Label label=new Label(recipe.path("title").asText());
                label.setWrapText(true);//andiamo a capo per titoli lunghi se no non si capisce molto
                cell.getChildren().add(label);

            }
        }
    }
    }
    catch(LoadErrorException e){
        showAlarm(e.getMessage(),"Caricamento non riuscito",Alert.AlertType.ERROR);
    }

    
}
@FXML
private void createShoppingListDaily(){
    
}
}
