package it.univaq.gui;
import it.univaq.business.RecipeRepository;
import it.univaq.business.RecipeService;
import it.univaq.exceptions.*;
import it.univaq.model.BaseRecipe;
import it.univaq.model.IngredientRecipe;
import it.univaq.model.PlateCategory;
import it.univaq.model.PreparationStep;
import it.univaq.model.TraditionalRecipe;
import it.univaq.model.UserProfile;
import it.univaq.model.WeeklyPlan;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import it.univaq.model.Meal;
import java.util.List;

import java.time.DayOfWeek;

import it.univaq.business.WeeklyPlanRepository;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextArea;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
public class PlanController implements DataInitializable<UserProfile>,AlertInterface{
    @FXML private ListView<String> listAppetizers;
    @FXML private ListView<String> listFirstCourse;
    @FXML private ListView<String> listSecondCourse;
    @FXML private ListView<String> listDessert;
    @FXML private ListView<String> listSideDish;
    @FXML private ListView<String> listDrink;
    @FXML private ListView<String> listSnack;
    @FXML private GridPane grid;
    @FXML private TextArea textIngredient;
    @FXML private TextArea textStep;
    @FXML private Label textTitle;
    @FXML private Label curiosity,wine;
    @FXML private DatePicker dateOfPlan;
    @FXML private Spinner<Integer> numberOfPortions;
    @FXML private Label mondaylabel;
    @FXML private Label tuesdayLabel;
    @FXML private Label wednesdayLabel;
    @FXML private Label thursdayLabel;
    @FXML private Label fridayLabel;
    @FXML private Label saturdayLabel;
    @FXML private Label sundayLabel;
    @FXML private Label mondayBreakfastLabel;
    @FXML private Label mondayLunchLabel;

    private UserProfile user;
    private RecipeRepository repo=RecipeRepository.getInstance();
    private BaseRecipe selectedRecipe;
    private RecipeService service=new RecipeService(repo);
    private WeeklyPlan plan;
@Override
public void initializeData(UserProfile user){
    this.user=user;
    //si riempie la lista degli antipasti
    for(BaseRecipe recipe:repo.getAllRecipe()){
        if(recipe.getCategory().equals(PlateCategory.APPETIZER)){
            listAppetizers.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.FIRST_COURSE)){
            listFirstCourse.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.SECOND_COURSE)){
            listSecondCourse.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.SIDE_DISH)){
            listSideDish.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.DESSERT)){
            listDessert.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.DRINK)){
            listDrink.getItems().add(recipe.getTitle());
        }
        if(recipe.getCategory().equals(PlateCategory.SNACK)){
            listSnack.getItems().add(recipe.getTitle());
        }
    }
    numberOfPortions.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1,15,user.getNumberOfPeople()));
    plan = ViewDispatcher.getInstance().getCurrentPlan();
if (plan != null) {
    for (Node node : grid.getChildren()) {
        if (node instanceof VBox cell) {
            DayOfWeek day = DayOfWeek.of(GridPane.getColumnIndex(cell));
            Meal meal = Meal.values()[GridPane.getRowIndex(cell) - 1];
            for (BaseRecipe r : plan.getRecipes(day, meal)) {
                cell.getChildren().add(new Label(r.getTitle()));
    
}
        }
    }
}
}
@FXML
private void createPlan(){
   try{
plan=new WeeklyPlan(dateOfPlan.getValue());
ViewDispatcher.getInstance().setCurrentPlan(plan);
    showAlarm("Data impostata correttamente","Complimenti",Alert.AlertType.INFORMATION);
   }catch(InvalidInputException e){
    showAlarm(e.getMessage(),"Data non valida",Alert.AlertType.ERROR);
   }
}
@FXML
private void showRecipeDetails(MouseEvent event){
    Label recipeLabel=(Label)event.getSource();
    BaseRecipe recipe = (BaseRecipe) recipeLabel.getUserData();
    if(recipe==null) return;
        textTitle.setText(recipe.getTitle() + ": " + recipe.getDescription());

        textIngredient.clear();
        try{
        List<IngredientRecipe> ingredients=service.changeNumberOfPortions(recipe,numberOfPortions.getValue());
        for(IngredientRecipe i:ingredients){
            textIngredient.appendText(i.getIngredient().getName() + " " + i.getQuantity() + " " + i.getIngredient().getMeasure() + "\n");
        }
        }catch(InvalidInputException e){
        showAlarm(e.getMessage(),"Numero non valido",Alert.AlertType.ERROR);
        return;
    }

        textStep.clear();
        for (PreparationStep s : recipe.getPreparationSteps()) {
            textStep.appendText(s.getOrderNumber() +")"+ s.getDescription() + "\n");
        }

        if (recipe instanceof TraditionalRecipe t) {
            curiosity.setText(t.getHistoryNotes());
            wine.setText(t.getSuggestedWine());
        } else {
            curiosity.setText("-");
            wine.setText("-");
        }
    }
@FXML
private void savePlan(){
    if(plan==null){
        showAlarm("Scegli la data del tuo piano","Attento",Alert.AlertType.WARNING);
        return;
    }
    try {
        for(DayOfWeek day:DayOfWeek.values()){
            for(Meal meal:Meal.values()){
                if(plan.getRecipes(day, meal).isEmpty()){
                    throw new IncompletePlanException("Attenione:ogni pasto deve avere almeno una ricetta, se no che te magni?");
                }

            }

        }
        WeeklyPlanRepository.getInstance().save(plan);
        showAlarm("Piano salvato con successo","Complimenti",Alert.AlertType.INFORMATION);
    } catch (IncompletePlanException|SaveErrorException e) {
        showAlarm(e.getMessage(),"Salvataggio non riuscito",Alert.AlertType.ERROR);
    }
}

@FXML
private void selectRecipe(MouseEvent m){
    ListView<?> list = (ListView<?>) m.getSource();

    Object title = list.getSelectionModel().getSelectedItem();

    if (title == null) {
        return;
    }
for (BaseRecipe recipe : repo.getAllRecipe()) {
        if (recipe.getTitle().equals(title)) {
            selectedRecipe = recipe;
            return;
        }
    }

}
@FXML
private void insertRecipeInPlan(MouseEvent e){
    if(plan==null){
        showAlarm("Devi prima creare il piano scegliendo una data","Errore",Alert.AlertType.WARNING);
        return;
    }
    if(selectedRecipe==null){
        showAlarm("Devi prima scegliere una ricetta","Attenzione",Alert.AlertType.WARNING);
        return;
    }
    //vedo quale cella è stata scelta
    VBox cell=(VBox) e.getSource();
    int column=grid.getColumnIndex(cell);
    int row=grid.getRowIndex(cell);
    //vediamo a quale giorno e pasto corrisponde la cella
    DayOfWeek day=DayOfWeek.of(column);
    Meal meal=Meal.values()[row-1];
    try{
        for(BaseRecipe recipe:plan.getRecipes(day,meal)){
            if(recipe.getTitle().equals(selectedRecipe.getTitle())){
                throw new DuplicatedElementException("Questa ricetta è già presente per questo giorno e questo pasto");
            }
        }
        plan.addRecipe(day, meal, selectedRecipe);
        Label recipeLabel=new Label(selectedRecipe.getTitle());
        recipeLabel.setOnMouseClicked(this::showRecipeDetails);
        cell.getChildren().add(recipeLabel);
    }catch(DuplicatedElementException |InvalidInputException ex){
        showAlarm(ex.getMessage(),"Inserimento non riuscito",Alert.AlertType.ERROR);
    }

}
}



