package it.univaq.gui;
import java.time.DayOfWeek;

import it.univaq.business.RecipeRepository;
import it.univaq.model.BaseRecipe;
import it.univaq.model.Meal;
import it.univaq.model.PlateCategory;
import it.univaq.model.UserProfile;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
public class PlanController implements DataInitializable<UserProfile>{
    @FXML private ListView<String> listAppetizers;
    @FXML private ListView<String> listFirstCourse;
    @FXML private ListView<String> listSecondCourse;
    @FXML private ListView<String> listDessert;
    @FXML private ListView<String> listSideDish;
    @FXML private ListView<String> listDrink;
    @FXML private ListView<String> listSnack;
    @FXML private GridPane grid;
    private UserProfile user;
    private RecipeRepository repo=RecipeRepository.getInstance();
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
    
}
private void setUpCell(VBox box,DayOfWeek day,Meal meal){
    

}
    
}
