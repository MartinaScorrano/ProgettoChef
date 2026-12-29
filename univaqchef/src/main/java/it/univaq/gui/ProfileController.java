package it.univaq.gui;
import java.io.File;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.JsonNode;

import it.univaq.business.WeeklyPlanRepository;
import it.univaq.exceptions.LoadErrorException;
import it.univaq.model.Allergy;
import it.univaq.model.Ingredient;
import it.univaq.model.Meal;
import it.univaq.model.TypeDiet;
import java.util.HashSet;
import it.univaq.model.ItemToBuy;
import it.univaq.model.WeeklyPlan;
import it.univaq.business.ShoppingListService;
import it.univaq.model.ShoppingList;
import it.univaq.model.UserProfile;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.scene.control.CheckBox;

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
    @FXML private ListView<DayOfWeek> listDays;
    @FXML private VBox checkWeeklyList;
    @FXML private VBox checkDailyList;
    @FXML private GridPane gridPastPlan;
    private static final Meal[] ROWS={Meal.BREAKFAST,Meal.LUNCH,Meal.SNACK,Meal.DINNER};
private UserProfile user;
private JsonNode loadedPlan;
private final ShoppingListService service=new ShoppingListService();
private ShoppingList weeklyList;
private ShoppingList dailyList;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    labelName.setText(user.getName());
    labelSurname.setText(user.getSurname());
    listAllergies.getItems().clear();
    listSweetTreats.getItems().clear();
    listTypeDiet.getItems().clear();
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
    listDays.getItems().addAll(DayOfWeek.values());
listDays.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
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
    loadedPlan=null;
    try{
        loadedPlan = WeeklyPlanRepository.getInstance().load(mondayOfThePastWeek);
        for(Node n:gridPastPlan.getChildren()){
        if(n instanceof VBox cell){
            DayOfWeek day=DayOfWeek.of(GridPane.getColumnIndex(cell));
            Meal meal=Meal.values()[GridPane.getRowIndex(cell)-1];
            for(JsonNode recipe:loadedPlan.path(day.name()).path(meal.name())){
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
    WeeklyPlan plan=ViewDispatcher.getInstance().getCurrentPlan();
    if(plan==null){
        showAlarm("Non c'è ancora un piano settimanale ufficiale","Attenzione",Alert.AlertType.WARNING);
        return;
    }
    List<DayOfWeek> selectedDays=listDays.getSelectionModel().getSelectedItems();
    if(selectedDays.isEmpty()){
        showAlarm("Specificare almeno un giorno della settimana","Errore",Alert.AlertType.WARNING);
        return;
    }
    dailyList=service.generateShoppingListPerDays(plan,new HashSet<>(selectedDays));
    checkDailyList.getChildren().clear();
for(ItemToBuy item:dailyList.getShoppingList()){
    CheckBox box=new CheckBox(item.getIngredient().getName()+" - "+item.getQuantityToPurchase()+""+item.getIngredient().getMeasure());
    box.setSelected(item.isPurchased());
        box.setOnAction(e ->item.setPurchased(box.isSelected()));
        checkDailyList.getChildren().add(box);
}

}
@FXML
private void createShoppingListWeekly(){
    WeeklyPlan plan=ViewDispatcher.getInstance().getCurrentPlan();
    if(plan==null){
        showAlarm("Non c'è ancora un piano settimanale ufficiale","Attenzione",Alert.AlertType.WARNING);
        return;
    }
    weeklyList=service.generateShoppingListPerWeek(plan);
    checkWeeklyList.getChildren().clear();
    for(ItemToBuy item:weeklyList.getShoppingList()){
        CheckBox box=new CheckBox(item.getIngredient().getName()+" - "+item.getQuantityToPurchase()+""+item.getIngredient().getMeasure());
        box.setSelected(item.isPurchased());
        box.setOnAction(e ->item.setPurchased(box.isSelected()));
        checkWeeklyList.getChildren().add(box);
    }

}
@FXML
private void exportWeeklyList(){
    if(weeklyList==null){
        showAlarm("Non hai alcuna lista da esportare","Errore",Alert.AlertType.WARNING);
        return;
    }
    FileChooser chooser=new FileChooser();
    chooser.setTitle("Esporta lista settimanale");
    chooser.setInitialFileName("lista_settimanale_" +weeklyList.getWeeklyPlan().getStartDate() + ".txt");
    chooser.getExtensionFilters().add( new FileChooser.ExtensionFilter("File di testo", "*.txt"));
File file = chooser.showSaveDialog(ViewDispatcher.getInstance().getStage());

    if (file == null) return;

    try {
        weeklyList.export(file.getAbsolutePath());
        showAlarm("Lista esportata correttamente", "Esportazione completata", Alert.AlertType.INFORMATION);
    } catch (IOException e) {
        showAlarm("Errore durante l'esportazione: " + e.getMessage(),"Errore", Alert.AlertType.ERROR);
    }
}
@FXML
private void exportDailyList(){
    if (dailyList == null) {
        showAlarm("Non hai alcuna lista da esportare","Errore", Alert.AlertType.WARNING);
        return;
    }

    FileChooser chooser = new FileChooser();
    chooser.setTitle("Esporta lista giornaliera");
    chooser.setInitialFileName("lista_settimanale_" +weeklyList.getWeeklyPlan().getStartDate() + ".txt");
    chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("File di testo", "*.txt"));

    File file = chooser.showSaveDialog(ViewDispatcher.getInstance().getStage());

    if (file == null) return;

    try {
        dailyList.export(file.getAbsolutePath());
        showAlarm("Lista esportata correttamente","Esportazione completata", Alert.AlertType.INFORMATION);
    } catch (IOException e) { showAlarm("Errore durante l'esportazione: " + e.getMessage(), "Errore", Alert.AlertType.ERROR);
    }
}

}

