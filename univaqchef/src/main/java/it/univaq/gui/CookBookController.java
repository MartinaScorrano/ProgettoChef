package it.univaq.gui;
import java.util.List;

import it.univaq.business.FilterCriterion;
import it.univaq.business.IngredientRepository;
import it.univaq.model.Allergy;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Difficulty;
import it.univaq.model.Ingredient;
import it.univaq.model.PlateCategory;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Slider;

public class CookBookController implements DataInitializable<UserProfile>,AlertInterface{
    @FXML private ListView<PlateCategory> listCategory;
    @FXML private ListView<Difficulty> listDifficulty;
    @FXML private Slider sliderTime;
    @FXML private ListView<Allergy> listAllergy;
    @FXML private ListView<String> listIngredient;
    @FXML private Slider sliderCaloryMax;
    @FXML private Slider sliderCaloryMin;
    private UserProfile user;
    private IngredientRepository ingredientRepo=IngredientRepository.getInstance();
@Override
public void initializeData(UserProfile user){
    this.user=user;
    listCategory.getItems().setAll(PlateCategory.values());
    listDifficulty.getItems().setAll(Difficulty.values());
    listAllergy.getItems().setAll(Allergy.values());
    for(Ingredient i:ingredientRepo.getAllIngredient()){
        listIngredient.getItems().add(i.getName());
    }
    listCategory.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    listDifficulty.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    listAllergy.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    listIngredient.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
    sliderTime.setMin(0);
    sliderTime.setMax(300);
    sliderTime.setValue(0);
    sliderTime.setMajorTickUnit(60);   // tacca grande ogni 60 minuti
sliderTime.setMinorTickCount(11);  // 11 piccole in mezzo: passo di 5
sliderTime.setSnapToTicks(true);
sliderTime.setBlockIncrement(5);
sliderCaloryMin.setMin(0);
sliderCaloryMin.setMax(15);
sliderCaloryMin.setValue(0);
 sliderCaloryMin.setMajorTickUnit(10);   // tacca grande ogni 10 kcal
sliderCaloryMin.setMinorTickCount(11);  // 11 piccole in mezzo: passo di 5
sliderCaloryMin.setSnapToTicks(true);
sliderCaloryMin.setBlockIncrement(5);
sliderCaloryMax.setMin(100);
sliderCaloryMax.setMax(400);
sliderCaloryMax.setValue(100);
sliderCaloryMax.setMajorTickUnit(50);   // tacca grande ogni 50 kcal
sliderCaloryMax.setMinorTickCount(11);  // 11 piccole in mezzo: passo di 5
sliderCaloryMax.setSnapToTicks(true);
sliderCaloryMax.setBlockIncrement(10);

    

}
@FXML
private void applyFilters(){
    //filtro che accetta tutte le ricette
    FilterCriterion<BaseRecipe> criterion=r->true;
    List<PlateCategory> category=listCategory.getSelectionModel().getSelectedItems();
    if(!(category.isEmpty())){
        criterion=criterion.andWithFilters(r->category.contains(r.getCategory()));
    }
}
    
}
