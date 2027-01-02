package it.univaq.gui;
import java.io.IOException;

import it.univaq.business.LoggerService;
import it.univaq.model.UserProfile;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import it.univaq.model.WeeklyPlan;

/**
 * Classe ViewDispatcher che si occupa di gestire la navigazione nel sistema
 * e il cambio delle schermate(viste) sui file FXML.
 * ViewDispatcher
 */
public class ViewDispatcher implements AlertInterface{
    private static final String RESOURCE_BASE = "/";
	private static final String FXML_SUFFIX = ".fxml";

	private static ViewDispatcher instance = new ViewDispatcher();

	private Stage stage;
	private BorderPane layout;
	private UserProfile user;
	private WeeklyPlan currentPlan;

	private ViewDispatcher() {
	}
	public static ViewDispatcher getInstance() {
		return instance;
	}
	/**
	 * Metodo per avviare l'applicazione fornendo l'interfaccia di benvenuto
	 * @param stage lo stage fornito da JavaFx
	 * @throws ViewException
	 */
	public void welcomeView(Stage stage) throws ViewException {
		this.stage=stage;
		Parent welcomeView=loadView("welcome").getView();
		Scene scene=new Scene(welcomeView);
		stage.setScene(scene);
		stage.show();

	}
	
	public void showRegistrationView(){
		try {
			Parent registrationView=loadView("registration").getView();
			Scene scene=new Scene(registrationView);
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}

	}
	public void showAccessView(){
		try {
			Parent accessView=loadView("logIn").getView();
			Scene scene=new Scene(accessView);
			stage.setScene(scene);
		} catch (ViewException e) {
			renderError(e);
		}
	}



	public void loggedIn(UserProfile user) {
		this.user=user;
		currentPlan=null;
		try {
			View<UserProfile> layoutView=loadView("layoutPrincipale");

			Object controller = layoutView.getController();

			 if (controller instanceof DataInitializable<?>) {
            ((DataInitializable<UserProfile>) controller).initializeData(user);
        	} else {
            throw new IllegalStateException(
                "Il controller di layoutPrincipale non implementa DataInitializable"
            );
        }
		
			layout=(BorderPane) layoutView.getView();
			renderView("welcomeLPO",user);
			Scene scene=new Scene(layout);
			stage.setScene(scene);
			stage.show();

		} catch (ViewException e) {
			renderError(e);
		}
	}

	public void logout() {
			layout = null;
			user = null;
            currentPlan = null;
		renderView("welcome", null);
	}

	public <T> void renderView(String viewName, T data) {
		try {
			View<T> view = loadView(viewName);
			Object controller = view.getController();
			
			if (controller instanceof DataInitializable<?>) {
				((DataInitializable<T>) controller).initializeData(data);
			}

			if(layout==null){
				stage.setScene(new Scene(view.getView()));
			} else {
			layout.setCenter(view.getView());
			}
			} catch (ViewException e) {
			renderError(e);
			}
	}


	public void renderError(Exception e) {
		LoggerService.getInstance().error("Errore nel cambio di schermata",e);
		Alert alert=new Alert(Alert.AlertType.ERROR);
		alert.setHeaderText("Errore");
		alert.setContentText("Impossibile completare l'operazione");
		alert.showAndWait();

	}


	private <T> View<T> loadView(String viewName) throws ViewException {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(RESOURCE_BASE + viewName + FXML_SUFFIX));
			Parent parent = (Parent) loader.load();
			return new View<>(parent, loader.getController());

		} catch (IOException |IllegalStateException ex) {
			throw new ViewException(ex);
		}
	}
public UserProfile getUser(){
	return user;
}
public WeeklyPlan getCurrentPlan() {
    return currentPlan;
}

public void setCurrentPlan(WeeklyPlan currentPlan) {
    this.currentPlan = currentPlan;
}
public Stage getStage() {
    return stage;
}
}
    
